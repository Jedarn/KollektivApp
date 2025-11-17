INSERT INTO stops (id, name, location) VALUES
  ('STOP:OSLO-S',  'Oslo S',  'Oslo sentrum'),
  ('STOP:NYDALEN', 'Nydalen', 'Oslo'),
  ('STOP:CAMPUS',  'Campus',  'Høyskole');

INSERT INTO departures (stop_id, mode, trip_id, line, destination, departure_time, delay_minutes) VALUES
  ('STOP:OSLO-S',  'BUS',   'T-31-001', '31', 'Nydalen',     CURRENT_TIMESTAMP + 3 MINUTE,  0),
  ('STOP:OSLO-S',  'BUS',   'T-31-002', '31', 'Nydalen',     CURRENT_TIMESTAMP + 13 MINUTE, 0),
  ('STOP:OSLO-S',  'TRAIN', 'T-R10-01', 'R10','Lillestrøm',  CURRENT_TIMESTAMP + 5 MINUTE,  1),

  ('STOP:NYDALEN', 'TRAM',  'T-11-001', '11', 'Majorstuen',  CURRENT_TIMESTAMP + 2 MINUTE,  0),
  ('STOP:NYDALEN', 'BUS',   'T-23-001', '23', 'Simensbråten',CURRENT_TIMESTAMP + 7 MINUTE,  0),

  ('STOP:CAMPUS',  'BUS',   'T-10-001', '10', 'Oslo S',      CURRENT_TIMESTAMP + 4 MINUTE,  0);
