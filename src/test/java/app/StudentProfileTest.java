package app;

import org.junit.jupiter.api.Test;

import core.domain.Studentprofile;

import static org.junit.jupiter.api.Assertions.*;


public class StudentProfileTest {
    @Test
    void constructorAndGetters() {
        Studentprofile s = new Studentprofile("OsloMet", "ST123", true);

        assertEquals("OsloMet", s.getInstitution());
        assertEquals("ST123", s.getStudentId());
        assertTrue(s.isHasDiscount());
}
}
