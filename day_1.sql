create database sdata; 
/*create database edata;*/
use sdata; /* used to use data before starting database */
create table student(
id int primary key ,
name varchar(50),
branch varchar(50),
age int);
desc student;
insert into student value(1,"ajay","cse",20);
insert into student (id,name,branch,age) values
(2,"pavi","cse",21),
(3,"prabhu","cse",22),
(4,"ammu","EC",22);
select * from student;
select name,age from student;
select name from student where age>20;
select name,age from student where age>20;
select name,branch from student where branch="cse" and "EC";
insert into student (id,name,branch,age) values
(5,"avi","EC",21),
(7,"bhanu","ISE",23);
select * from student;
select name from student where age between 20 and 21;
select * from student order by age asc;
select * from student order by age desc;
select * from student where name like "a%"; /* starts with  */
select * from student where name like "%a%"; /* in middle */
select * from student where name like "%a"; /* ends with  */
update student set name ="ramesh" where id=5;
select * from student;
update student set branch ="ise" where id=4;
delete from student where id=5;
/* functions (Aggrigate function)  */
select count(*) from student;
select count(*) as totalstudent from student;
select sum(age) as total from student;
select avg(age) as average from student;
select min(age) as min_Age from student;
select max(age) as max_Age from student;
select * from student where name like "a_%";

select branch,count(*) from student group by branch;
select age,count(*) from student group by age;
/*order by -> is used to arange data in order */
/* group by -> is used to combine multiple rows or multiple data */
select branch,count(*) as totalage from student group by branch order by totalage;

/* creating another table i.e course table */ 
create table course(
cid int primary key ,
name varchar(50),
duration varchar(50),
fee decimal(10,2),
id int, 
foreign key (id) references student(id));
desc course;

insert into course (cid,name,duration,fee,id) values
(1,"java","4 months",250000,2),
(2,"fullstack","4 months",250000,4),
(3,"react","4 months",260000,2),
(5,"python","3 months",230000,3),
(6,"django","3 months",230000,1);
select * from course;
select id,cid from course;
/*find the sum of fees  */
select sum(fee) as totalfees from course;
select duration,sum(fee) as totalfees from course group by duration order by totalfees asc; 
/* order by is used to order the data by its asc or desc order */
/* joins */
select student.name,course.name from student join course;
select student.name,course.name from student join course where student.id=course.id;

/* where and on are both are same  */
/* joins types */
select student.name,student.id,course.id,course.name from student join course on student.id=course.id;

select student.name,student.id,course.id,course.name from student inner join course on student.id=course.id;
select student.name,student.age,student.id,course.id,course.duration from student left join course on student.id=course.id;
select student.name,student.id,course.id,course.duration,course.name from student right join course on student.id=course.id;
select student.name,student.id,course.id,course.name from student cross join course on student.id=course.id;

select student.name,course.name,student.age from student join course on student.id=course.id order by student.age asc ;

select student.name,student.branch,course.name from student join course on student.id=course.id where course.name="java";
/* find total fees based on each branch */
select student.branch,course.name from student join course on student.id=course.id;
select student.branch,sum(course.fee) as total from student join course on student.id=course.id group by student.branch;

select student.branch,sum(course.fee) as total from student join course on student.id=course.id group by student.branch order by total asc;

select student.branch as s,sum(course.fee) as total from student join course on student.id=course.id group by student.branch;