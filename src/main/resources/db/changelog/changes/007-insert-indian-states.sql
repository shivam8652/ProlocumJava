
--liquibase formatted sql

--changeset vishal:007-insert-indian-states

INSERT INTO masters.states (name, code)
VALUES
('Andaman and Nicobar Islands', 'ANDAMAN_NICOBAR'),
('Andhra Pradesh', 'ANDHRA_PRADESH'),
('Arunachal Pradesh', 'ARUNACHAL_PRADESH'),
('Assam', 'ASSAM'),
('Bihar', 'BIHAR'),
('Chandigarh', 'CHANDIGARH'),
('Chhattisgarh', 'CHHATTISGARH'),
('Dadra and Nagar Haveli and Daman and Diu', 'DNH_DD'),
('Delhi', 'DELHI'),
('Goa', 'GOA'),
('Gujarat', 'GUJARAT'),
('Haryana', 'HARYANA'),
('Himachal Pradesh', 'HIMACHAL_PRADESH'),
('Jammu and Kashmir', 'JAMMU_KASHMIR'),
('Jharkhand', 'JHARKHAND'),
('Karnataka', 'KARNATAKA'),
('Kerala', 'KERALA'),
('Ladakh', 'LADAKH'),
('Lakshadweep', 'LAKSHADWEEP'),
('Madhya Pradesh', 'MADHYA_PRADESH'),
('Maharashtra', 'MAHARASHTRA'),
('Manipur', 'MANIPUR'),
('Meghalaya', 'MEGHALAYA'),
('Mizoram', 'MIZORAM'),
('Nagaland', 'NAGALAND'),
('Odisha', 'ODISHA'),
('Puducherry', 'PUDUCHERRY'),
('Punjab', 'PUNJAB'),
('Rajasthan', 'RAJASTHAN'),
('Sikkim', 'SIKKIM'),
('Tamil Nadu', 'TAMIL_NADU'),
('Telangana', 'TELANGANA'),
('Tripura', 'TRIPURA'),
('Uttar Pradesh', 'UTTAR_PRADESH'),
('Uttarakhand', 'UTTARAKHAND'),
('West Bengal', 'WEST_BENGAL');
