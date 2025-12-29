INSERT INTO patient(name,gender,birth_date,email,blood_group)
values
    ('nikhil','MALE','2002-12-03','nikki@gmail.com','A_POSITIVE'),
    ('akhil','MALE','2005-12-03','akki@gmail.com','AB_POSITIVE'),
    ('cherry','MALE','2007-12-03','cherry@gmail.com','B_NEGATIVE'),
    ('roshi','MALE','2009-12-03','roshi@gmail.com','O_POSITIVE'),
    ('pavan','MALE','2011-12-03','pavan@gmail.com','O_NEGATIVE');

INSERT into doctor(name,specialization,email)
values
    ('Dr. Rakesh Mehta' , 'Cardiology' , 'rakesh.mehta@example.com'),
    ('Dr. Sneha Kapoor' , 'Dermatalogy' , 'sneha.kapoor@example.com'),
    ('Dr. Arjun Nair' , 'Orthopedics' , 'arjun.nair@example.com');

insert into appointment(appointment_time,reason,doctor_id,patient_id)
values
    ('2025-07-01 10:30:00' , 'General Checkup',1,2),
    ('2025-07-02 11:00:00' , 'Skin Rash',2,2),
    ('2025-07-03 09:45:00','Knee Pain',3,3),
    ('2025-07-04 14:00:00','Follow-up visit',1,1),
    ('2025-07-05 16:15:00','Consultation',1,4),
    ('2025-07-06 08:30:00','Allergy Treatment',2,5);