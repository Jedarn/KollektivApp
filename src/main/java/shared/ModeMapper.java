package shared;


 class ModeMapper {
    private ModeMapper() {}

    public static Mode fromApi(String raw) {
        if (raw == null) return Mode.OTHER;
        String s = raw.trim().toLowerCase();

        // oversetter ulike typer navn/inputs til samme mode
        return switch (s) {
            case "bus" -> Mode.BUS;
            case "train", "rail" -> Mode.TRAIN;
            case "tram" -> Mode.TRAM;
            case "metro", "subway" -> Mode.METRO;
            case "ferry", "boat" -> Mode.FERRY;
            case "walk", "foot" -> Mode.WALK;
            default -> Mode.OTHER;
        }; // ukjent type, så fall tilbake
    }
}