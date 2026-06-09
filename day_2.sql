create database employee;
create table employee(
id int primary key ,
name varchar(50),
dept varchar(50),
salary int,
role varchar(50));
desc student;
insert into employee value(1,"ajay","IT",25000,"testing");
insert into employee (id,name,dept,salary,role) values
(2,"pavan","IT",260000,"developer"),
(3,"prabhu","engineering",280000,"TL"),
(4,"ammu","IT",220000,"developer");
select * from employee;