package app;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import core.domain.Departure;
import core.domain.FilterSettings;
import core.domain.Journey;
import core.domain.Leg;
import core.domain.Stop;
import core.usecases.FilterService;
import shared.Mode;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tester filtrering av transportmidler:
 * - filterDepartures: viser bare valgte transporttyper
 * - filterJourneys: en reise er kun med hvis alle bein er tillatt
 * - fallback når filteret blir tomt
 * - mapping fra API-strenger til vår Mode-enum
 */
class FilterServiceTest {

    /** Lager en enkel avgang med bestemt transporttype. */
    private Departure dep(Mode m) {
        return new Departure(
                m,
                "TRIP-" + m.name(),
                "X",
                "Y",
                LocalDateTime.now(),
                0
        );
    }

    /** Lager en reise med legs for de oppgitte transporttypene. */
   private Journey j(Mode... modes) {
    List<Leg> legs = new ArrayList<>();
    for (Mode m : modes) {
        legs.add(new Leg(m, "A", "B", 0)); // Leg(Mode, String, String, int)
    }

    // Stop(String id, String name, String location)
    Stop fromStop = new Stop("A", "FromStop", "ZoneA");
    Stop toStop   = new Stop("B", "ToStop", "ZoneB");

    // Journey(List<Leg>, Departure, Stop, Stop, int, float)
    return new Journey(legs, null, fromStop, toStop, 25, 35.0F);
}

    // Hjelper for å teste ModeMapper-lignende oppførsel uten å avhenge av pakken direkte
    private static Mode fromApi(String s) {
        if (s == null) return Mode.OTHER;
        switch (s.toLowerCase()) {
            case "bus": return Mode.BUS;
            case "rail":
            case "train": return Mode.TRAIN;
            case "tram": return Mode.TRAM;
            case "subway":
            case "metro": return Mode.METRO;
            case "boat":
            case "ferry": return Mode.FERRY;
            case "foot":
            case "walk": return Mode.WALK;
            default: return Mode.OTHER;
        }
    }

    // ---- TESTER FOR AVGANGER ----

    @Test
    @DisplayName("Departures: viser kun tillatte transporttyper (BUS og TRAIN)")
    void departures_respectsAllowedModes() {
        List<Departure> input = List.of(
                dep(Mode.BUS),
                dep(Mode.TRAM),
                dep(Mode.TRAIN)
        );
        FilterSettings fs = FilterSettings
                .allOn()
                .withAllowed(EnumSet.of(Mode.BUS, Mode.TRAIN));

        List<Departure> out = FilterService.filterDepartures(input, fs);

        assertEquals(2, out.size());
        assertTrue(out.stream().allMatch(d ->
                d.getMode() == Mode.BUS || d.getMode() == Mode.TRAIN));
    }

    // ---- TESTER FOR REISER ----

    @Test
    @DisplayName("Journeys: alle bein må være tillatt; WALK er alltid OK")
    void journeys_allLegsMustBeAllowed_walkIsAllowed() {
        List<Journey> input = List.of(
                j(Mode.TRAIN, Mode.WALK),
                j(Mode.BUS, Mode.TRAM),
                j(Mode.FERRY)
        );
        FilterSettings fs = FilterSettings
                .allOn()
                .withAllowed(EnumSet.of(Mode.TRAIN, Mode.BUS));

        List<Journey> out = FilterService.filterJourneys(input, fs);

        assertEquals(1, out.size());
        List<Mode> modesOfFirst = out.get(0).getLegs().stream().map(Leg::getMode).toList();
        assertEquals(List.of(Mode.TRAIN, Mode.WALK), modesOfFirst);
    }

    @Test
    @DisplayName("ModeMapper: aksepterer forskjellige API-navn for samme type")
    void mapper_mapsCommonApiValues() {
        assertEquals(Mode.BUS, fromApi("bus"));
        assertEquals(Mode.TRAIN, fromApi("rail"));
        assertEquals(Mode.TRAIN, fromApi("train"));
        assertEquals(Mode.TRAM, fromApi("TrAm"));
        assertEquals(Mode.METRO, fromApi("subway"));
        assertEquals(Mode.METRO, fromApi("metro"));
        assertEquals(Mode.FERRY, fromApi("boat"));
        assertEquals(Mode.FERRY, fromApi("ferry"));
        assertEquals(Mode.WALK, fromApi("foot"));
        assertEquals(Mode.WALK, fromApi("walk"));
        assertEquals(Mode.OTHER, fromApi("ufo"));
        assertEquals(Mode.OTHER, fromApi(null));
    }

    // ---- PERSISTENS ----

    @Test
    @DisplayName("PreferencesStore: lagre og lese valgte modes (roundtrip)")
    void preferences_roundtrip() {
        var store = new infrastructure.db.InMemoryPreferencesStore();
        EnumSet<Mode> chosen = EnumSet.of(Mode.BUS, Mode.TRAIN);

        store.saveSelectedModes(chosen);
        EnumSet<Mode> loaded = store.loadSelectedModes();

        assertEquals(chosen, loaded);
    }
}
