package core.port.out;

import core.domain.JourneySnapshot;
import core.dto.JourneyRequest;

import java.util.List;

/**
 Port for lagring og henting av JourneySnapshot.
 Implementeres av adapter-laget.
 
 Brukes av domenelogikken for å hente mellomlagrede reiseberegninger,
 eller oppdatere dem når nye sanntidsdata er tilgjengelig.
 */

public interface JourneyRepository {
    void replaceSnapshots(JourneyRequest request, List<JourneySnapshot> snapshots);

    List<JourneySnapshot> findSnapshots(JourneyRequest request);
}
