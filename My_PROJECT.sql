create database student;



use student;


create table Dept(
Deptno int auto_increment Primary Key,
Dname VARCHAR (14),
Loc VARCHAR (13));


create table DupDept(
Deptno int auto_increment Primary Key,
Dname VARCHAR (14),
Loc VARCHAR (13));



insert into dept values('10','sales','JayaNagar');
insert into dept values('20','Operations','JayaNagar');
insert into dept values('30','Technology','JayaNagar');
insert into dept values('40','Marketing','RajajiNagar');
insert into dept values('50','R&D','RajajiNagar');



select*from dept;



insert into dupdept values('20','Operations','JayaNagar');
insert into dupdept values('30','Technology','JayaNagar');
insert into dupdept values('60','Innovation ','Malleswaram');
insert into dupdept values('70','Logistics','Basavanagudi');





CREATE TABLE Empl (
    Empno INT NOT NULL PRIMARY KEY,
    Ename VARCHAR(20),
    EmailId VARCHAR(20) UNIQUE,
    Gender VARCHAR(10),
    Job VARCHAR(9),
    HireDate DATE,
    Mgr INT,
    Salary INT,
    Comm INT,
    Deptno INT,
    CONSTRAINT fk_empl_dept
        FOREIGN KEY (Deptno)
        REFERENCES Dept(Deptno)
);




insert into Empl values('1', 'Arun','arun@yahoo.com','M','Mgr','2010-09-20',10000,100,10);
insert into Empl values('2', 'Ajay','ajayn@yahoo.com','M','Sales','2010-09-20','1',5000,100,10);
insert into Empl values('3', 'Niranjan','neeru@yahoo.com','M','Sales','2011-09-25','1',5500,100,10);
insert into Empl values('4', 'Nigam','nigee@yahoo.com','M','Sales','2011-09-25','1',6300,100,10);
insert into Empl values('5', 'Varun','varunm@yahoo.com','M','Clrk','2012-10-25','1',4500,100,10);
insert into Empl values('6', 'Sateesh','sateesh@yahoo.com','M','Mgr','2009-10-25','0',7500,100,50);
insert into Empl values('7', 'Sampangi','sampoo@yahoo.com','M','R&D','2009-10-25','6',6500,100,50);
insert into Empl values('8', 'Ramu','ramu@gmail.com','M','R&D','2010-10-25','6',6000,150,50);
insert into Empl values('9', 'Raja','raja@gmail.com','M','Clrk','2010-10-25','6',4000,00,50);
insert into Empl values('10', 'Varun','varun@gmail.com','M','R&D','2013-01-25','6',2000,150,50);


