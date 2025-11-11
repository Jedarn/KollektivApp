INSERT INTO stops (id, name, location) VALUES
  ('STOP:OSLO-S',  'Oslo S',        'Oslo sentrum'),
  ('STOP:NYDALEN', 'Nydalen',       'Oslo'),
  ('STOP:CAMPUS',  'Campus',        'Høyskole');

INSERT INTO departures (stop_id, mode, line, destination, departure_time, platform) VALUES
  ('STOP:OSLO-S',  'BUS',   '31', 'Nydalen',     CURRENT_TIMESTAMP + 3 MINUTE, 0),
  ('STOP:OSLO-S',  'TRAIN', 'R10','Lillestrøm',  CURRENT_TIMESTAMP + 5 MINUTE, 1),
  ('STOP:NYDALEN', 'TRAM',  '11', 'Majorstuen',  CURRENT_TIMESTAMP + 2 MINUTE, 0),
  ('STOP:CAMPUS',  'BUS',   '10', 'Oslo S',      CURRENT_TIMESTAMP + 4 MINUTE, 0);
