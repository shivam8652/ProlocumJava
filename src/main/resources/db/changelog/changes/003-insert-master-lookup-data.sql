
--liquibase formatted sql

--changeset vishal:003-insert-master-lookup-data

-- Degree Groups
INSERT INTO masters.degree_groups (name)
VALUES
('Doctors'),
('Nurses'),
('Dental'),
('Allied - Physiotherapy'),
('Allied - Laboratory'),
('Allied - OT Technician');

-- Roles
INSERT INTO masters.roles (name, code)
VALUES
('Doctors, nurses & allied', 'PROFESSIONAL'),
('Hospital, recruiter, clinic or diagnostic', 'ORGANIZATION');

-- Doctor Degrees
INSERT INTO masters.degrees
(degree_group_id, name, code, requires_speciality)
SELECT id, 'MBBS', 'MBBS', FALSE
FROM masters.degree_groups WHERE name = 'Doctors';

INSERT INTO masters.degrees
(degree_group_id, name, code, requires_speciality)
SELECT id, 'MD', 'MD', TRUE
FROM masters.degree_groups WHERE name = 'Doctors';

INSERT INTO masters.degrees
(degree_group_id, name, code, requires_speciality)
SELECT id, 'MS', 'MS', TRUE
FROM masters.degree_groups WHERE name = 'Doctors';

INSERT INTO masters.degrees
(degree_group_id, name, code, requires_speciality)
SELECT id, 'MCh', 'MCH', TRUE
FROM masters.degree_groups WHERE name = 'Doctors';

INSERT INTO masters.degrees
(degree_group_id, name, code, requires_speciality)
SELECT id, 'Diploma', 'DIPLOMA', TRUE
FROM masters.degree_groups WHERE name = 'Doctors';

INSERT INTO masters.degrees
(degree_group_id, name, code, requires_speciality)
SELECT id, 'Fellowship', 'FELLOWSHIP', TRUE
FROM masters.degree_groups WHERE name = 'Doctors';

INSERT INTO masters.degrees
(degree_group_id, name, code, requires_speciality)
SELECT id, 'BAMS', 'BAMS', FALSE
FROM masters.degree_groups WHERE name = 'Doctors';

INSERT INTO masters.degrees
(degree_group_id, name, code, requires_speciality)
SELECT id, 'MD Ayurveda', 'MD_AYURVEDA', TRUE
FROM masters.degree_groups WHERE name = 'Doctors';

INSERT INTO masters.degrees
(degree_group_id, name, code, requires_speciality)
SELECT id, 'MS Ayurveda', 'MS_AYURVEDA', TRUE
FROM masters.degree_groups WHERE name = 'Doctors';

INSERT INTO masters.degrees
(degree_group_id, name, code, requires_speciality)
SELECT id, 'BHMS', 'BHMS', FALSE
FROM masters.degree_groups WHERE name = 'Doctors';

INSERT INTO masters.degrees
(degree_group_id, name, code, requires_speciality)
SELECT id, 'BUMS', 'BUMS', FALSE
FROM masters.degree_groups WHERE name = 'Doctors';

-- Nurse Degrees
INSERT INTO masters.degrees
(degree_group_id, name, code, requires_speciality)
SELECT id, 'ANM', 'ANM', FALSE
FROM masters.degree_groups WHERE name = 'Nurses';

INSERT INTO masters.degrees
(degree_group_id, name, code, requires_speciality)
SELECT id, 'GNM', 'GNM', FALSE
FROM masters.degree_groups WHERE name = 'Nurses';

INSERT INTO masters.degrees
(degree_group_id, name, code, requires_speciality)
SELECT id, 'B.Sc Nursing', 'BSC_NURSING', FALSE
FROM masters.degree_groups WHERE name = 'Nurses';

INSERT INTO masters.degrees
(degree_group_id, name, code, requires_speciality)
SELECT id, 'M.Sc Nursing', 'MSC_NURSING', TRUE
FROM masters.degree_groups WHERE name = 'Nurses';

-- Dental Degrees
INSERT INTO masters.degrees
(degree_group_id, name, code, requires_speciality)
SELECT id, 'BDS', 'BDS', FALSE
FROM masters.degree_groups WHERE name = 'Dental';

INSERT INTO masters.degrees
(degree_group_id, name, code, requires_speciality)
SELECT id, 'MDS', 'MDS', TRUE
FROM masters.degree_groups WHERE name = 'Dental';

-- Physiotherapy Degrees
INSERT INTO masters.degrees
(degree_group_id, name, code, requires_speciality)
SELECT id, 'BPT', 'BPT', FALSE
FROM masters.degree_groups WHERE name = 'Allied - Physiotherapy';

INSERT INTO masters.degrees
(degree_group_id, name, code, requires_speciality)
SELECT id, 'MPT', 'MPT', FALSE
FROM masters.degree_groups WHERE name = 'Allied - Physiotherapy';

-- Laboratory Degrees
INSERT INTO masters.degrees
(degree_group_id, name, code, requires_speciality)
SELECT id, 'DMLT', 'DMLT', FALSE
FROM masters.degree_groups WHERE name = 'Allied - Laboratory';

INSERT INTO masters.degrees
(degree_group_id, name, code, requires_speciality)
SELECT id, 'BMLT', 'BMLT', FALSE
FROM masters.degree_groups WHERE name = 'Allied - Laboratory';

-- OT Technician
INSERT INTO masters.degrees
(degree_group_id, name, code, requires_speciality)
SELECT id, 'OT Technician', 'OT_TECHNICIAN', FALSE
FROM masters.degree_groups WHERE name = 'Allied - OT Technician';
