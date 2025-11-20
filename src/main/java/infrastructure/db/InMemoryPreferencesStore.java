package infrastructure.db;

import java.util.EnumSet;

import core.domain.FilterSettings;
import core.port.PreferencesStore;
import shared.Mode;

// Lagrer i minnet. Kan byttes til db senere.
public class InMemoryPreferencesStore implements PreferencesStore {
    private EnumSet<Mode> cached = FilterSettings.allOn().getAllowedModes();

    @Override
    public EnumSet<Mode> loadSelectedModes() {
        return EnumSet.copyOf(cached);
    }

    @Override
    public void saveSelectedModes(EnumSet<Mode> modes) {
        cached = (modes == null || modes.isEmpty())
                ? FilterSettings.allOn().getAllowedModes()
                : EnumSet.copyOf(modes);
    }
}
