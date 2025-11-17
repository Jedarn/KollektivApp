package core.port;

import core.domain.Departure;

import java.util.List;


public interface DepartureRepository {

    /**
     * Hent alle avganger for et stopp.
     * @param stopId id-en til stoppet (som i core.domain.Stop)
     * @return liste med avganger, sortert på tid
     */
    List<Departure> findByStopId(String stopId);
}

