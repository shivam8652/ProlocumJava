
--liquibase formatted sql

--changeset vishal:005-insert-specialities-and-ot-data


-- 1. PROFESSIONAL SPECIALITIES


INSERT INTO masters.specialities (degree_id, name)
SELECT d.id, s.speciality_name
FROM (
    VALUES
    -- MD
    ('MD', 'General Medicine'),
    ('MD', 'Pediatrics'),
    ('MD', 'Anaesthesiology'),
    ('MD', 'Dermatology, Venereology & Leprosy'),
    ('MD', 'Psychiatry'),
    ('MD', 'Respiratory Medicine (Pulmonary Medicine)'),
    ('MD', 'Radiodiagnosis'),
    ('MD', 'Radiotherapy'),
    ('MD', 'Emergency Medicine'),
    ('MD', 'Nuclear Medicine'),
    ('MD', 'Physical Medicine & Rehabilitation'),
    ('MD', 'Family Medicine'),
    ('MD', 'Geriatrics'),
    ('MD', 'Palliative Medicine'),
    ('MD', 'Sports Medicine'),
    ('MD', 'Pathology'),
    ('MD', 'Microbiology'),
    ('MD', 'Biochemistry'),
    ('MD', 'Pharmacology'),
    ('MD', 'Community Medicine'),
    ('MD', 'Forensic Medicine'),

    -- MS
    ('MS', 'General Surgery'),
    ('MS', 'Orthopaedics'),
    ('MS', 'Obstetrics and Gynaecology'),
    ('MS', 'Ophthalmology'),
    ('MS', 'ENT'),
    ('MS', 'Traumatology and Surgery'),

    -- MCh
    ('MCH', 'Neurosurgery'),
    ('MCH', 'Urology'),
    ('MCH', 'Plastic & Reconstructive Surgery'),
    ('MCH', 'Cardiothoracic & Vascular Surgery'),
    ('MCH', 'Pediatric Surgery'),
    ('MCH', 'Surgical Gastroenterology'),
    ('MCH', 'Surgical Oncology'),
    ('MCH', 'Hepato-Pancreato-Biliary Surgery'),
    ('MCH', 'Vascular Surgery'),
    ('MCH', 'Endocrine Surgery'),
    ('MCH', 'Gynaecological Oncology'),
    ('MCH', 'Hand Surgery'),

    -- Diploma
    ('DIPLOMA', 'Anaesthesiology'),
    ('DIPLOMA', 'Child Health (DCH)'),
    ('DIPLOMA', 'Obstetrics & Gynaecology (DGO)'),
    ('DIPLOMA', 'Orthopaedics (D.Ortho)'),
    ('DIPLOMA', 'Dermatology & Venereology'),
    ('DIPLOMA', 'Otorhinolaryngology'),
    ('DIPLOMA', 'Ophthalmology'),
    ('DIPLOMA', 'Radiodiagnosis'),
    ('DIPLOMA', 'Tuberculosis & Chest Diseases'),
    ('DIPLOMA', 'Family Medicine'),
    ('DIPLOMA', 'Clinical Pathology'),
    ('DIPLOMA', 'Public Health'),
    ('DIPLOMA', 'Psychiatry'),

    -- Fellowship
    ('FELLOWSHIP', 'Critical Care'),
    ('FELLOWSHIP', 'Emergency Medicine'),
    ('FELLOWSHIP', 'Diabetology'),
    ('FELLOWSHIP', 'Cardiology'),
    ('FELLOWSHIP', 'Gastroenterology'),
    ('FELLOWSHIP', 'Nephrology'),
    ('FELLOWSHIP', 'Infectious Diseases'),
    ('FELLOWSHIP', 'Ultrasound'),
    ('FELLOWSHIP', 'Pain Medicine'),
    ('FELLOWSHIP', 'Aesthetic Medicine'),
    ('FELLOWSHIP', 'Sports Medicine'),
    ('FELLOWSHIP', 'Geriatrics'),
    ('FELLOWSHIP', 'Palliative Care'),
    ('FELLOWSHIP', 'Clinical Research'),

    -- MD Ayurveda
    ('MD_AYURVEDA', 'Kayachikitsa'),
    ('MD_AYURVEDA', 'Panchakarma'),
    ('MD_AYURVEDA', 'Dravyaguna'),
    ('MD_AYURVEDA', 'Rasashastra & Bhaishajya Kalpana'),
    ('MD_AYURVEDA', 'Kaumarabhritya'),
    ('MD_AYURVEDA', 'Prasuti Tantra & Stri Roga'),
    ('MD_AYURVEDA', 'Swasthavritta'),
    ('MD_AYURVEDA', 'Agad Tantra'),
    ('MD_AYURVEDA', 'Roga Nidan'),
    ('MD_AYURVEDA', 'Samhita & Siddhanta'),
    ('MD_AYURVEDA', 'Kriya Sharir'),
    ('MD_AYURVEDA', 'Rachana Sharir'),

    -- MS Ayurveda
    ('MS_AYURVEDA', 'Shalya Tantra'),
    ('MS_AYURVEDA', 'Shalakya Tantra'),

    -- M.Sc Nursing
    ('MSC_NURSING', 'Critical Care Nursing'),
    ('MSC_NURSING', 'Oncology Nursing'),
    ('MSC_NURSING', 'Pediatric Nursing'),
    ('MSC_NURSING', 'Psychiatric Nursing'),
    ('MSC_NURSING', 'Community Health Nursing'),

    -- MDS
    ('MDS', 'Orthodontics'),
    ('MDS', 'Oral & Maxillofacial Surgery'),
    ('MDS', 'Periodontics'),
    ('MDS', 'Prosthodontics'),
    ('MDS', 'Conservative Dentistry & Endodontics'),
    ('MDS', 'Oral Medicine & Radiology')

) AS s(degree_code, speciality_name)
JOIN masters.degrees d
    ON d.code = s.degree_code;


-- ==========================================
-- 2. OT TECHNICIAN QUALIFICATIONS
-- ==========================================

INSERT INTO masters.ot_qualifications (name, code)
VALUES
(
    'Diploma in Operation Theatre Technology',
    'DIPLOMA_OTT'
),
(
    'Diploma in OT & Anaesthesia Technology',
    'DIPLOMA_OT_ANAESTHESIA'
),
(
    'B.Sc. Operation Theatre Technology',
    'BSC_OTT'
),
(
    'B.Sc. Operation Theatre & Anaesthesia Technology',
    'BSC_OT_ANAESTHESIA'
),
(
    'B.Voc. Operation Theatre Technology',
    'BVOC_OTT'
),
(
    'M.Sc. Operation Theatre Technology',
    'MSC_OTT'
);


-- ==========================================
-- 3. OT TECHNICIAN SKILLS
-- ==========================================

INSERT INTO masters.ot_skills (name, code)
VALUES
(
    'Operation Theatre Preparation',
    'OT_PREPARATION'
),
(
    'Surgical Instrument Handling',
    'SURGICAL_INSTRUMENT_HANDLING'
),
(
    'Sterilization and Infection Control',
    'STERILIZATION_INFECTION_CONTROL'
),
(
    'Patient Positioning',
    'PATIENT_POSITIONING'
),
(
    'OT Equipment Handling',
    'OT_EQUIPMENT_HANDLING'
),
(
    'CSSD Knowledge',
    'CSSD_KNOWLEDGE'
),
(
    'Pre-operative and Post-operative OT Assistance',
    'PRE_POST_OPERATIVE_ASSISTANCE'
);
