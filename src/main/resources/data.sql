MERGE INTO stops (id, name, location) KEY(id) VALUES
  ('STOP:OSLO-S',  'Oslo S',  'Oslo sentrum'),
  ('STOP:NYDALEN', 'Nydalen', 'Oslo'),
  ('STOP:CAMPUS',  'Campus',  'Høyskole'),
  ('STOP:BUSS',    'Bussterminalen', 'Oslo sentrum');

MERGE INTO departures (stop_id, mode, trip_id, line, destination, departure_time, delay_minutes) KEY(trip_id) VALUES
  ('STOP:OSLO-S',  'BUS',   'TRIP:31-OSL', '31', 'Nydalen',     DATEADD(MINUTE, 3,  CURRENT_TIMESTAMP), 0),
  ('STOP:OSLO-S',  'BUS',   'TRIP:31-OSL-2', '31', 'Nydalen',   DATEADD(MINUTE, 13, CURRENT_TIMESTAMP), 0),
  ('STOP:OSLO-S',  'TRAIN', 'TRIP:R10-OSL', 'R10','Lillestrøm', DATEADD(MINUTE, 5,  CURRENT_TIMESTAMP), 1),
  ('STOP:NYDALEN', 'TRAM',  'TRIP:T11-NYD', '11', 'Majorstuen', DATEADD(MINUTE, 2,  CURRENT_TIMESTAMP), 0),
  ('STOP:NYDALEN', 'BUS',   'TRIP:23-NYD',  '23', 'Simensbråten',DATEADD(MINUTE,7, CURRENT_TIMESTAMP), 0),
  ('STOP:CAMPUS',  'BUS',   'TRIP:10-CAMP', '10', 'Oslo S',     DATEADD(MINUTE, 4,  CURRENT_TIMESTAMP), 0);
