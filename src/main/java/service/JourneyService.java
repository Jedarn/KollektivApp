// etter at man har søkt ruter:

package service;

import java.util.List;
import domain.Journey;
import filter.FilterSettings;
import filter.FilterService;

public class JourneyService {
    public List<Journey> getFilteredJourneys(List<Journey> all, FilterSettings fs) {
        return FilterService.filterJourneys(all, fs);
    }
}