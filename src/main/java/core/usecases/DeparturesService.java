

// etter at man har hentet alle avganger:

package core.usecases;

import java.util.List;

import core.domain.Departure;
import core.domain.FilterSettings;

public class DeparturesService {
    public List<Departure> getFilteredDepartures(List<Departure> all, FilterSettings fs) {
        return FilterService.filterDepartures(all, fs);
    }
}