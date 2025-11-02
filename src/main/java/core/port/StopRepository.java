package core.port;


import core.domain.Stop;

import java.util.List;
import java.util.Optional;

public interface StopRepository {
    
    Optional<Stop> findById(String id);

    List<Stop> findAll();

}
