package core.port;

import java.util.EnumSet;

import shared.Mode;
// lagrer hva brukeren har valgt (tilpasses/endres senere til ekte lagring).
public interface PreferencesStore {
    EnumSet<Mode> loadSelectedModes();
    void saveSelectedModes(EnumSet<Mode> modes);

}