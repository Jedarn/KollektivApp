package user;

import domain.JourneyRequest;

import java.util.UUID;

public class FavoriteSearch {
    private String favoriteSearchId;
    private UUID userId;
    private JourneyRequest search; // Burde være en ID men ok

    public FavoriteSearch(String favoriteSearchId, UUID userId, JourneyRequest search) {
        this.favoriteSearchId = favoriteSearchId;
        this.userId = userId;
        this.search = search;
    }

    public FavoriteSearch(JourneyRequest search, UUID userId) {
        this.userId = userId;
        this.search = search;
    }


    // Getters
    public String getFavoriteSearchId() {
        return favoriteSearchId;
    }

    public UUID getUserId() {
        return userId;
    }

    public JourneyRequest getSearch() {
        return search;
    }
}
