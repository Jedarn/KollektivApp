MERGE INTO stops (id, name, location) KEY(id) VALUES ('STOP:CAMPUS', 'Campus', 'Oslo University');
MERGE INTO stops (id, name, location) KEY(id) VALUES ('STOP:NYDALEN', 'Nydalen', 'Oslo');
MERGE INTO stops (id, name, location) KEY(id) VALUES ('STOP:OSLO-S', 'Oslo S', 'Oslo sentrum');
MERGE INTO stops (id, name, location) KEY(id) VALUES ('STOP:BUSS', 'Bussterminalen', 'Oslo sentrum');

MERGE INTO departures (stop_id, mode, trip_id, line, destination, departure_time, delay_minutes)
    KEY(trip_id)
    VALUES ('STOP:OSLO-S', 'BUS', 'TRIP:31-OSL', '31', 'Jernbanetorget', TIMESTAMPADD(MINUTE, 5, CURRENT_TIMESTAMP), 0);

MERGE INTO departures (stop_id, mode, trip_id, line, destination, departure_time, delay_minutes)
    KEY(trip_id)
    VALUES ('STOP:OSLO-S', 'TRAM', 'TRIP:12-OSL', '12', 'Majorstuen', TIMESTAMPADD(MINUTE, 10, CURRENT_TIMESTAMP), 1);

MERGE INTO departures (stop_id, mode, trip_id, line, destination, departure_time, delay_minutes)
    KEY(trip_id)
    VALUES ('STOP:OSLO-S', 'METRO', 'TRIP:M2-OSL', 'M2', 'Sentrum', TIMESTAMPADD(MINUTE, 15, CURRENT_TIMESTAMP), 0);

MERGE INTO departures (stop_id, mode, trip_id, line, destination, departure_time, delay_minutes)
    KEY(trip_id)
    VALUES ('STOP:CAMPUS', 'BUS', 'TRIP:25-CAMP', '25', 'Majorstuen', TIMESTAMPADD(MINUTE, 7, CURRENT_TIMESTAMP), 0);
