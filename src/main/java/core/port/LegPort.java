package core.port;

import core.domain.Leg;

// Interface for å implementere inn en DB komponent for Leg klasser spesifikt
public interface LegPort {
    Leg getLegFromDB(); // Henter all informasjonen om en leg
    void reserveSeat(String departureId, int seatsToOccupy); // "Reserver" X antall seter i DB
}
