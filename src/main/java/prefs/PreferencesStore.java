package prefs;

import shared.Mode;

import java.util.EnumSet;

// lagrer hva brukeren har valgt (tilpasses/endres senere til ekte lagring).
public interface PreferencesStore {
    EnumSet<Mode> loadSelectedModes();
    void saveSelectedModes(EnumSet<Mode> modes);

}