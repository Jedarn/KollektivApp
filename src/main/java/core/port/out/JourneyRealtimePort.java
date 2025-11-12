package core.port.out;

import core.domain.Journey;
import core.dto.JourneyRequest;

import java.util.List;

/*Porter mot sanntids-API som leverer reisealternativer.
 */
public interface JourneyRealtimePort {
    List<Journey> fetchJourneys(JourneyRequest request);
}
