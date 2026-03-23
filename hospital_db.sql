-- create database Hospital_DB;
use Hospital_DB;

-- create table patients (
-- 	patient_id int auto_increment primary key,
--     full_name varchar(255) not null
-- );

-- create table pharmacies (
-- 	medicine_id int auto_increment primary key,
--     medicine_name varchar(255) not null,
--     stock int default 0
-- );

-- create table beds (
-- 	bed_id int auto_increment primary key,
--     bed_status enum('Occupied', 'Empty')
-- );

-- truncate table patients;
-- truncate table pharmacies;
-- truncate table beds;

-- insert into patients(full_name)
-- values ("nguyenvana"), ("tranthib"), ("levanc");

-- insert into pharmacies (medicine_name, stock)
-- values 
-- 	("Bo than TW3", 10),
--     ("hoat huyet NN", 20),
--     ("Cam xuyen huong", 50);
--     
-- insert into beds(bed_status)
-- values("Occupied"), ("Empty"), ("Empty");


select * from patients;
select * from beds;
select * from pharmacies;