

// etter at man har hentet alle avganger:

package service;

import java.util.List;
import domain.Departure;
import filter.FilterSettings;
import filter.FilterService;

public class DeparturesService {
    public List<Departure> getFilteredDepartures(List<Departure> all, FilterSettings fs) {
        return FilterService.filterDepartures(all, fs);
    }
}