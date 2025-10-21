package user;

import java.util.UUID;

public class User {
    private UUID userId; // Set by DB
    private String username;
    private String email;
    private boolean isStudent=false;
    private String locale="nb_NO";
    private String role;

    public User(String username, String email, boolean isStudent, String locale, String role) {
        this.username = username;
        this.email = email;
        this.isStudent = isStudent;
        this.locale = locale;
        this.role = role;
    }

    public User(UUID userId, String username, String email, boolean isStudent, String locale, String role) {
        this.userId = userId;
        this.username = username;
        this.email = email;
        this.isStudent = isStudent;
        this.locale = locale;
        this.role = role;
    }


    // Getters
        public UUID getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public boolean isStudent() {
        return isStudent;
    }

    public String getLocale() {
        return locale;
    }

    public String getRole() {
        return role;
    }
}
