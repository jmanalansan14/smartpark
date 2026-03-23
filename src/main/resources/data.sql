-- ============================
-- DEFAULT ADMIN USER
-- ============================
INSERT INTO user_account (username, password)
VALUES ('admin', '$2a$12$2Vm/GFwu.9WTG/BGsyf08uBhYVCWcd8efs14qxm/vbRDm0YQhawZ.');

-- ============================
-- PARKING LOTS (10)
-- ============================
INSERT INTO parking_lot (lot_id, version, location, capacity, occupied_spaces, cost_per_minute)
VALUES
    ('LOT-TAGAPO', 0, 'Tagapo, Santa Rosa', 20, 0, 2.5),
    ('LOT-BALIBAGO', 0, 'Balibago, Santa Rosa', 15, 0, 3.0),
    ('LOT-MALITLIT', 0, 'Malitlit, Santa Rosa', 25, 0, 2.0),
    ('LOT-DONJOSE', 0, 'Don Jose, Santa Rosa', 30, 0, 3.5),
    ('LOT-POOC', 0, 'Pooc, Santa Rosa', 18, 0, 2.2),
    ('LOT-SANTO-DOMINGO', 0, 'Santo Domingo, Santa Rosa', 22, 0, 2.8),
    ('LOT-DILA', 0, 'Dila, Bay Laguna', 12, 0, 1.8),
    ('LOT-MASIIT', 0, 'Masiit, Calauan', 16, 0, 2.3),
    ('LOT-PANSOL', 0, 'Pansol, Calamba', 40, 0, 4.0),
    ('LOT-CANLUBANG', 0, 'Canlubang, Calamba', 50, 0, 5.0);

-- ============================
-- VEHICLES (10)
-- ============================
INSERT INTO vehicle (license_plate, type, owner_name)
VALUES
    ('NCR-1234', 'CAR', 'Juan Dela Cruz'),
    ('CAL-5678', 'MOTORCYCLE', 'Maria Santos'),
    ('LAG-9988', 'CAR', 'Pedro Ramirez'),
    ('BAT-4455', 'CAR', 'Josefina Dizon'),
    ('QUE-7788', 'MOTORCYCLE', 'Mark Anthony Reyes'),
    ('RIZ-1122', 'CAR', 'Ana Patricia Lopez'),
    ('LAG-3344', 'CAR', 'Roberto Manalo'),
    ('NCR-5566', 'MOTORCYCLE', 'Carmela Bautista'),
    ('CAV-9090', 'CAR', 'Jericho Mendoza'),
    ('LAG-2020', 'CAR', 'Katrina Villanueva');

-- ============================
-- PARKING SESSIONS (10)
-- Mix of active + completed
-- ============================
-- INSERT INTO parking_session (id, version, vehicle_id, lot_id, check_in_time, check_out_time, total_cost, is_vehicle_parked, is_vehicle_overstayed)
-- VALUES
--     (1, 0, 'LAG-1234', 'LOT-TAGAPO',NOW() - INTERVAL '45' MINUTE, NULL, NULL, TRUE, FALSE),
--     (2, 0, 'LAG-5678', 'LOT-BALIBAGO',NOW() - INTERVAL '2' HOUR, NOW() - INTERVAL '1' HOUR, 180.0, FALSE, FALSE),
--     (3, 0, 'LAG-9988', 'LOT-MALITLIT',NOW() - INTERVAL '30' MINUTE, NULL, NULL, TRUE, FALSE),
--     (4, 0, 'LAG-4455', 'LOT-DONJOSE',NOW() - INTERVAL '3' HOUR, NOW() - INTERVAL '2' HOUR, 210.0, FALSE, FALSE),
--     (5, 0, 'LAG-7788', 'LOT-POOC',NOW() - INTERVAL '10' MINUTE, NULL, NULL, TRUE, FALSE),
--     (6, 0, 'LAG-1122', 'LOT-SANTO-DOMINGO', NOW() - INTERVAL '5' HOUR, NOW() - INTERVAL '4' HOUR, 300.0, FALSE, FALSE),
--     (7, 0, 'LAG-3344', 'LOT-DILA',NOW() - INTERVAL '20' MINUTE, NULL, NULL, TRUE, FALSE),
--     (8, 0, 'LAG-5566', 'LOT-MASIIT',NOW() - INTERVAL '1' HOUR, NOW() - INTERVAL '30' MINUTE, 75.0, FALSE, FALSE),
--     (9, 0, 'LAG-9090', 'LOT-PANSOL',NOW() - INTERVAL '90' MINUTE, NULL, NULL, TRUE, TRUE),
--     (10, 0, 'LAG-2020', 'LOT-CANLUBANG',NOW() - INTERVAL '3' MINUTE, NULL, NULL, TRUE, FALSE);