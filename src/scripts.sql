create database if not exists db_student_management;

use db_student_management;

create table students (
                          student_id int primary key auto_increment,
                          full_name varchar(150) not null,
                          birth_date date not null ,
                          email varchar(100) not null unique,
                          address varchar(255) not null,
                          major varchar(50) not null,
                          gpa double not null
);

insert into students values
                         (null, "Quoc Tuan", "2002:07:30", "tuan@gmail.com", "HCM", "IT", "4"),
                         (null, "Quoc Bao", "2002:12:22", "bao@gmail.com", "HCM", "QTKD", "3"),
                         (null, "Khanh Hung", "2002:05:14", "hung@gmail.com", "HN", "IT", "4");

delimiter //
create procedure get_all_student()
begin
select * from students;
end //
delimiter ;

delimiter //
create procedure create_student(new_name varchar(255), new_date date, new_email varchar(100), new_add varchar(255), new_major varchar(50), new_gpa double)
begin
insert into students values
    (null, new_name, new_date, new_email, new_add, new_major, new_gpa);
end //
delimiter ;

delimiter //
create procedure get_student_for_id(id_search int)
begin
select *
from students
where student_id = id_search;
end //
delimiter ;

DELIMITER //
-- Cập nhật sinh viên
CREATE PROCEDURE update_student(IN s_id INT, IN f_name VARCHAR(150), IN b_date DATE, IN mail VARCHAR(100), IN addr VARCHAR(255), IN mj VARCHAR(50), IN gpa_val DOUBLE)
BEGIN
UPDATE students
SET full_name=f_name, birth_date=b_date, email=mail, address=addr, major=mj, gpa=gpa_val
WHERE student_id=s_id;
END //
delimiter ;

-- Xóa sinh viên
DELIMITER //
CREATE PROCEDURE delete_student(IN s_id INT)
BEGIN
DELETE FROM students WHERE student_id=s_id;
END //
delimiter ;

-- Tìm kiếm gần đúng (Sử dụng LIKE)
DELIMITER //
CREATE PROCEDURE search_student_by_name(IN f_name VARCHAR(150))
BEGIN
SELECT * FROM students WHERE full_name LIKE CONCAT('%', f_name, '%');
END //
DELIMITER ;