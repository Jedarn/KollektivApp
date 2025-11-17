package core.domain;

/**
 En enkel favorittmarkering, brukt for lagrede stopp eller ruter.
 */

public class Favorite {
    private String name;

    public Favorite() {}

    public Favorite(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
