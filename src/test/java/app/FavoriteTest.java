package app;

import org.junit.jupiter.api.Test;

import core.domain.Favorite;

import static org.junit.jupiter.api.Assertions.*;

public class FavoriteTest {
    @Test
    void constructorAndSetters() {
        Favorite f = new Favorite("Route A");
        assertEquals("Route A", f.getName());

        f.setName("New Name");
        assertEquals("New Name", f.getName());
    }
}
