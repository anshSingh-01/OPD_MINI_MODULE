INSERT INTO doctor (name, specialization) VALUES
('Dr. Asha Mehta', 'General Medicine'),
('Dr. Vikram Rao', 'Pediatrics'),
('Dr. Neha Iyer', 'Dermatology')
ON CONFLICT (name) DO NOTHING;
