package core.port;

import core.domain.Departure;

import java.time.LocalDateTime;
import java.util.List;

public interface DepartureRepository {

    /**
     * Hent kommende avganger for et gitt stopp fra og med 'from'.
     * Adapteren kan gjerne returnere sortert på faktisk avgangstid.
     *
     * @param stopId id til stoppet
     * @param from   tidligste tid (typisk now)
     * @param limit  maks antall rader (0/negativt kan tolkes som "ingen grense")
     */
    List<Departure> findUpcomingByStop(String stopId, LocalDateTime from, int limit);
}