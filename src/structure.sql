create database db_clinic_booking;
use db_clinic_booking;
create table clinic_appointments(
    appointment_id INT PRIMARY KEY auto_increment,
    patient_name VARCHAR(100) not null,
    doctor_name VARCHAR(100) not null,
    appointment_time DATETIME not null,
    booking_date DATETIME not null,
    duration_minutes INT not null,
    status VARCHAR(30) not null
);
insert into clinic_appointments(patient_name, doctor_name, appointment_time, booking_date, duration_minutes, status)
values ('Nguyen Van A','Bac Si A','2026-12-29 12:00:00','2026-12-1',50,'Scheduled'),
       ('Nguyen Thi B','Bac Si B','2026-12-30 15:00:00','2026-12-5 15:00:00',150,'Cancelled'),
       ('Nguyen Van C','Bac Si C','2026-12-25 16:00:00','2026-12-3 12:00:00',60,'Completed');
select * from clinic_appointments;
DELIMITER //

-- 1. Lay danh sach lich hen--
CREATE PROCEDURE p_get_all_appointments()
BEGIN
    SELECT * from clinic_appointments ORDER BY appointment_id;
end //

-- 2.Them moi lich hen kham --
CREATE PROCEDURE p_insert_appointments(
    IN p_patient_name VARCHAR(100),
    IN p_doctor_name VARCHAR(100),
    IN p_appointment_time DATETIME,
    IN p_booking_date DATETIME,
    IN p_duration_minutes INT,
    IN p_status VARCHAR(30)
)
BEGIN
    INSERT INTO clinic_appointments(patient_name, doctor_name, appointment_time, booking_date, duration_minutes, status)
        values (p_patient_name,p_doctor_name,p_appointment_time,p_booking_date,p_duration_minutes,p_status);

end //

-- 3. lay lich hen kham theo ten benh nhan --
CREATE PROCEDURE p_search_appointment_by_patient_name(IN p_patient_name VARCHAR(100))
BEGIN
    select * from clinic_appointments
        where LOWER(patient_name) like CONCAT('%',LOWER(p_patient_name),'%')
    ORDER BY appointment_id;
end //

-- 4. cap nhat lich hen kham theo appointment id --
CREATE PROCEDURE p_update_appointment(
    IN p_appointment_id INT,
    IN p_patient_name VARCHAR(100),
    IN p_doctor_name VARCHAR(100),
    IN p_appointment_time DATETIME,
    IN p_booking_date DATETIME,
    IN p_duration_minutes INT,
    IN p_status VARCHAR(30)
)
begin
    update clinic_appointments
        set patient_name = p_patient_name,
            doctor_name = p_doctor_name,
            appointment_time = p_appointment_time,
            booking_date = p_booking_date,
            duration_minutes = p_duration_minutes,
            status = p_status
    where appointment_id = p_appointment_id;
end //

-- 5. Xoa theo appointment Id --
CREATE procedure p_delete_appointment(IN p_appointment_id INT)
begin
    delete from clinic_appointments where appointment_id = p_appointment_id;
end //

-- 6. tim lich hen theo ten bac si --
CREATE PROCEDURE p_search_appointment_by_doctor_name(IN p_doctor_name VARCHAR(100))
BEGIN
    select * from clinic_appointments
    where LOWER(doctor_name) like CONCAT('%',LOWER(p_doctor_name),'%')
    ORDER BY appointment_id;
end //
delimiter ;;