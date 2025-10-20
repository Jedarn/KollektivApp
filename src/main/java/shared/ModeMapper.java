package shared;

<<<<<<< HEAD

 class ModeMapper {
=======
public class ModeMapper {

>>>>>>> b9f85f5d440d4124034ba7d2b56da92253b8906f
    private ModeMapper() {}

    public static Mode fromApi(String raw) {
        if (raw == null) return Mode.OTHER;
        String s = raw.trim().toLowerCase();

<<<<<<< HEAD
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
=======
        // oversetter ulike navn/inputs til samme mode
        switch (s) {
            case "bus":      return Mode.BUS;
            case "train":
            case "rail":     return Mode.TRAIN;
            case "tram":     return Mode.TRAM;
            case "metro":
            case "subway":   return Mode.METRO;
            case "ferry":
            case "boat":     return Mode.FERRY;
            case "walk":
            case "foot":     return Mode.WALK;
            default:         return Mode.OTHER;
        }
>>>>>>> b9f85f5d440d4124034ba7d2b56da92253b8906f
    }
}