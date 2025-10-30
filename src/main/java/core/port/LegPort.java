package core.port;

import core.domain.Leg;

// Interface for å implementere inn en DB komponent for Leg klasser spesifikt
public interface LegPort {
    Leg getLegFromDB(); // Henter all informasjonen om en leg
    void reserveSeat(/* her burde noe sendes med, men jeg vet ikke hva*/); // Skal i databasen, legge til 1 til antall okkuperte seter ELLER fjerne 1 fra antall ledige seter på et kjøretøy
}
