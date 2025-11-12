package core.port.out;

import core.domain.JourneySnapshot;
import core.dto.JourneyRequest;

import java.util.List;

public interface JourneyRepository {
    void replaceSnapshots(JourneyRequest request, List<JourneySnapshot> snapshots);

    List<JourneySnapshot> findSnapshots(JourneyRequest request);
}
