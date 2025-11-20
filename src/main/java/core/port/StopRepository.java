package core.port;


import core.domain.Stop;

import java.util.List;
import java.util.Optional;

/**
 Port for tilgang til stoppesteder.
 Implementeres i adapter-laget.

 Brukes av domenelogikken når systemet trenger å hente ut stopp basert på ID
 eller hente alle stopp ved søk og autoutfylling.
 */
public interface StopRepository {
    
    Optional<Stop> findById(String id);

    List<Stop> findAll();

}
