package user;

import domain.JourneyRequest;

import java.time.LocalDateTime;
import java.util.UUID;

public class RecentSearch {
    private String recentSearchId;
    private UUID userId;
    private JourneyRequest search; // Burde være en ID men ok
    private LocalDateTime createdAt;

    public RecentSearch(String recentSearchId, UUID userId, JourneyRequest search, LocalDateTime createdAt) {
        this.recentSearchId = recentSearchId;
        this.userId = userId;
        this.search = search;
        this.createdAt = createdAt;
    }

    public RecentSearch(JourneyRequest search, UUID userId, LocalDateTime createdAt) {
        this.userId = userId;
        this.search = search;
        this.createdAt = createdAt;
    }


    // Getters
    public String getRecentSearchId() {
        return recentSearchId;
    }

    public UUID getUserId() {
        return userId;
    }

    public JourneyRequest getSearch() {
        return search;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
