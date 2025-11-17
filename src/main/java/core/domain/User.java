package core.domain;


/**
 Domenemodell for en bruker som inneholder grunnleggende info som rolle,
 språkvalg og om brukeren har studentstatus.
 */

import java.util.UUID;

public class User {
    private UUID id;
    private String email;
    private boolean isStudent;
    private String locale;
    private String role;

    public User() {}

    public User(UUID id, String email, boolean isStudent, String locale, String role) {
        this.id = id;
        this.email = email;
        this.isStudent = isStudent;
        this.locale = locale;
        this.role = role;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean isStudent() {
        return isStudent;
    }

    public void setStudent(boolean student) {
        isStudent = student;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
