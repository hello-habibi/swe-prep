# SQL Query Practice

- [SQL Query Practice](#sql-query-practice)
  - [SQL Exercise - I](#sql-exercise---i)
    - [Build Schema](#build-schema)
    - [Insert Data](#insert-data)
    - [Questions](#questions)
  - [SQL-Query Exercise - II](#sql-query-exercise---ii)


## SQL Exercise - I

### Build Schema

![images](images/Computer-store-db.png)

```sql
-- LINK: https://en.wikibooks.org/wiki/SQL_Exercises/The_computer_store

CREATE TABLE Manufacturers (
  Code INTEGER,
  Name VARCHAR(255) NOT NULL,
  PRIMARY KEY (Code)   
);

CREATE TABLE Products (
  Code INTEGER,
  Name VARCHAR(255) NOT NULL ,
  Price DECIMAL NOT NULL ,
  Manufacturer INTEGER NOT NULL,
  PRIMARY KEY (Code), 
  FOREIGN KEY (Manufacturer) REFERENCES Manufacturers(Code)
) ENGINE=INNODB;
```

### Insert Data 

```sql
INSERT INTO Manufacturers(Code,Name) VALUES(1,'Sony');
INSERT INTO Manufacturers(Code,Name) VALUES(2,'Creative Labs');
INSERT INTO Manufacturers(Code,Name) VALUES(3,'Hewlett-Packard');
INSERT INTO Manufacturers(Code,Name) VALUES(4,'Iomega');
INSERT INTO Manufacturers(Code,Name) VALUES(5,'Fujitsu');
INSERT INTO Manufacturers(Code,Name) VALUES(6,'Winchester');

INSERT INTO Products(Code,Name,Price,Manufacturer) VALUES(1,'Hard drive',240,5);
INSERT INTO Products(Code,Name,Price,Manufacturer) VALUES(2,'Memory',120,6);
INSERT INTO Products(Code,Name,Price,Manufacturer) VALUES(3,'ZIP drive',150,4);
INSERT INTO Products(Code,Name,Price,Manufacturer) VALUES(4,'Floppy disk',5,6);
INSERT INTO Products(Code,Name,Price,Manufacturer) VALUES(5,'Monitor',240,1);
INSERT INTO Products(Code,Name,Price,Manufacturer) VALUES(6,'DVD drive',180,2);
INSERT INTO Products(Code,Name,Price,Manufacturer) VALUES(7,'CD drive',90,2);
INSERT INTO Products(Code,Name,Price,Manufacturer) VALUES(8,'Printer',270,3);
INSERT INTO Products(Code,Name,Price,Manufacturer) VALUES(9,'Toner cartridge',66,3);
INSERT INTO Products(Code,Name,Price,Manufacturer) VALUES(10,'DVD burner',180,2);
```

### Questions

1. Select the names of all the products in the store.

```sql
SELECT Name from Products;
```

2. Select the names and the prices of all the products in the store.

```sql
SELECT Name, Price FROM Products;
```

3. Select the name of the products with a price less than or equal to $200.

```sql
SELECT Name FROM Products
WHERE Price <= 200;
```

4. Select all the products with a price between $60 and $120.

```sql
SELECT Name FROM Products
WHERE Price >= 60 && Price <= 120;
```

```sql
SELECT Name FROM Products
WHERE Price BETWEEN 60 and 120;
```

5. Select the name and price in cents (i.e., the price must be multiplied by 100).


```sql
/* Without AS */
 SELECT Name, Price * 100 FROM Products;
 
 /* With AS */
 SELECT Name, Price * 100 AS PriceCents FROM Products;
```

6. Compute the average price of all the products.

```sql
SELECT AVG(Price) FROM Products;
```

7. Compute the average price of all products with manufacturer code equal to 2.

```sql
SELECT AVG(Price) FROM Products
WHERE Manufacturer=2;
```

8. Compute the number of products with a price larger than or equal to $180.

```sql
select count(*) from Products where Price >= 180;
```

9. Select the name and price of all products with a price larger than or equal to $180, and sort first by price (in descending order), and then by name (in ascending order).

```sql
select Name, Price from Products where Price >= 180
order by Price desc, Name;
```

10. Select all the data from the products, including all the data for each product's manufacturer.

```sql
-- without left join
select * from Products, Manufacturers
where Products.Manufacturer = Manufacturers.code;

-- with left join
select * from Products
left join Manufacturers
on Products.Manufacturer = Manufacturers.code;
```

11. Select the product name, price, and manufacturer name of all the products.

```sql
select Products.Name, Products.Price, Manufacturers.Name 
from Products
Left join Manufacturers
on Products.Manufacturer = Manufacturers.code;
```

12. Select the average price of each manufacturer's products, showing only the manufacturer's code.

```sql
SELECT AVG(Price), Manufacturer
FROM Products
GROUP BY Manufacturer;
```

13. Select the average price of each manufacturer's products, showing the manufacturer's name.

```SQL
 /* Without INNER JOIN */
 SELECT AVG(Price), Manufacturers.Name
   FROM Products, Manufacturers
   WHERE Products.Manufacturer = Manufacturers.Code
   GROUP BY Manufacturers.Name;
 
 /* With INNER JOIN */
 SELECT AVG(Price), Manufacturers.Name
   FROM Products INNER JOIN Manufacturers
   ON Products.Manufacturer = Manufacturers.Code
   GROUP BY Manufacturers.Name;
```

14. Select the names of manufacturer whose products have an average price larger than or equal to $150.

```sql
 /* Without INNER JOIN */
 SELECT AVG(Price), Manufacturers.Name
   FROM Products, Manufacturers
   WHERE Products.Manufacturer = Manufacturers.Code
   GROUP BY Manufacturers.Name
   HAVING AVG(Price) >= 150;
 
 /* With INNER JOIN */
 SELECT AVG(Price), Manufacturers.Name
   FROM Products INNER JOIN Manufacturers
   ON Products.Manufacturer = Manufacturers.Code
   GROUP BY Manufacturers.Name
   HAVING AVG(Price) >= 150;
```

15. Select the name and price of the cheapest product.

```sql
 SELECT name,price
  FROM Products
  ORDER BY price ASC
  LIMIT 1

/* With a nested SELECT */
/* WARNING: If there is more than one item with the cheapest price it will select them both */
 SELECT Name, Price
   FROM Products
   WHERE Price = (SELECT MIN(Price) FROM Products);
```

16. Select the name of each manufacturer along with the name and price of its most expensive product.

**Wrong One!!**

```sql
select max(Products.Price), Manufacturers.Name 
from Products
INNER join Manufacturers
on Products.Manufacturer = Manufacturers.code
group by Manufacturers.code;
```

**Right One!!**

```sql
/* With a nested SELECT and without INNER JOIN */
   SELECT A.Name, A.Price, F.Name
   FROM Products A, Manufacturers F
   WHERE A.Manufacturer = F.Code
     AND A.Price =
     (
       SELECT MAX(A.Price)
         FROM Products A
         WHERE A.Manufacturer = F.Code
     );
 
 /* With a nested SELECT and an INNER JOIN */
   SELECT A.Name, A.Price, F.Name
   FROM Products A INNER JOIN Manufacturers F
   ON A.Manufacturer = F.Code
     AND A.Price =
     (
       SELECT MAX(A.Price)
         FROM Products A
         WHERE A.Manufacturer = F.Code
     );
```

17. Select the name of each manufacturer which have an average price above $145 and contain at least 2 different products.

```sql
select Manufacturers.Name, avg(Products.Price) as avgPrice, Count(Products.Name)
from Products
inner join Manufacturers
on Products.Manufacturer = Manufacturers.Code
group by Manufacturers.Name
having avg(Products.Price) > 145 and Count(Products.Name) >= 2;
 

Select m.Name, Avg(p.price) as p_price, COUNT(p.Manufacturer) as m_count
FROM Manufacturers m, Products p
WHERE p.Manufacturer = m.code
GROUP BY m.Name , p.Manufacturer
HAVING Avg(p.price) >= 150 and COUNT(p.Manufacturer) >= 2;
```

18. Add a new product: Loudspeakers, $70, manufacturer 2.

```sql
 INSERT INTO Products( Code, Name , Price , Manufacturer)
  VALUES ( 11, 'Loudspeakers' , 70 , 2 );
```

19. Update the name of product 8 to "Laser Printer".

```sql
 UPDATE Products
   SET Name = 'Laser Printer'
   WHERE Code = 8;
```

20. Apply a 10% discount to all products.

```sql
 UPDATE Products
   SET Price = Price - (Price * 0.1);
```

21. Apply a 10% discount to all products with a price larger than or equal to $120.

```sql
 UPDATE Products
   SET Price = Price - (Price * 0.1)
   WHERE Price >= 120;
```

## SQL-Query Exercise - II

![images](images/300px-Employees.png)

```sql
-- LINK : https://en.wikibooks.org/wiki/SQL_Exercises/Employee_management
-----------------------------------------
-- Build the Schema
-----------------------------------------

CREATE TABLE Departments (
  Code INTEGER PRIMARY KEY,
  Name varchar(255) NOT NULL ,
  Budget decimal NOT NULL 
);

CREATE TABLE Employees (
  SSN INTEGER PRIMARY KEY,
  Name varchar(255) NOT NULL ,
  LastName varchar(255) NOT NULL ,
  Department INTEGER NOT NULL , 
  foreign key (department) references Departments(Code) 
);

INSERT INTO Departments(Code,Name,Budget) VALUES(14,'IT',65000);
INSERT INTO Departments(Code,Name,Budget) VALUES(37,'Accounting',15000);
INSERT INTO Departments(Code,Name,Budget) VALUES(59,'Human Resources',240000);
INSERT INTO Departments(Code,Name,Budget) VALUES(77,'Research',55000);

INSERT INTO Employees(SSN,Name,LastName,Department) VALUES('123234877','Michael','Rogers',14);
INSERT INTO Employees(SSN,Name,LastName,Department) VALUES('152934485','Anand','Manikutty',14);
INSERT INTO Employees(SSN,Name,LastName,Department) VALUES('222364883','Carol','Smith',37);
INSERT INTO Employees(SSN,Name,LastName,Department) VALUES('326587417','Joe','Stevens',37);
INSERT INTO Employees(SSN,Name,LastName,Department) VALUES('332154719','Mary-Anne','Foster',14);
INSERT INTO Employees(SSN,Name,LastName,Department) VALUES('332569843','George','ODonnell',77);
INSERT INTO Employees(SSN,Name,LastName,Department) VALUES('546523478','John','Doe',59);
INSERT INTO Employees(SSN,Name,LastName,Department) VALUES('631231482','David','Smith',77);
INSERT INTO Employees(SSN,Name,LastName,Department) VALUES('654873219','Zacary','Efron',59);
INSERT INTO Employees(SSN,Name,LastName,Department) VALUES('745685214','Eric','Goldsmith',59);
INSERT INTO Employees(SSN,Name,LastName,Department) VALUES('845657245','Elizabeth','Doe',14);
INSERT INTO Employees(SSN,Name,LastName,Department) VALUES('845657246','Kumar','Swamy',14);
```

1. Select the last name of all employees.

```sql
select LastName from Employees;
```

2. Select the last name of all employees, without duplicates.

```sql
select distinct LastName from Employees;
```

3. Select all the data of employees whose last name is "Smith".

```sql
select * from Employees
where LastName="Smith";
```

4. Select all the data of employees whose last name is "Smith" or "Doe".

```sql
select * from Employees
where LastName="Smith" or LastName="Doe";

select * from Employees
where LastName in ("Smith", "Doe");
```

5. Select all the data of employees that work in department 14.

```sql
select * from Employees
where Department = 14
```

6. Select all the data of employees that work in department 37 or department 77.

```sql
select * from Employees
where Department=14 or Department=37;

select * from Employees
where Department in (14, 37);
```

7. Select all the data of employees whose last name begins with an "S".

```sql
select * from Employees
where LastName like "S%";
```

8. Select the sum of all the departments' budgets.

```sql
select sum(Budget) from Departments;
```

9. Select the number of employees in each department (you only need to show the department code and the number of employees).

```sql
-- Bad one
select Departments.Code, count(*) from Departments, Employees
where Departments.Code = Employees.Department
group by Department;

-- Good one
SELECT Department, COUNT(*)
  FROM Employees
  GROUP BY Department;
```

10. Select all the data of employees, including each employee's department's data.

```sql
SELECT *
 FROM Employees E INNER JOIN Departments D
 ON E.Department = D.Code;
```

11. Select the name and last name of each employee, along with the name and budget of the employee's department.

```sql
/* Without labels */
SELECT Employees.Name, LastName, Departments.Name AS DepartmentsName, Budget
  FROM Employees INNER JOIN Departments
  ON Employees.Department = Departments.Code;

/* With labels */
SELECT E.Name, LastName, D.Name AS DepartmentsName, Budget
  FROM Employees E INNER JOIN Departments D
  ON E.Department = D.Code;
```

12. Select the name and last name of employees working for departments with a budget greater than $60,000.

```sql
/* Without subquery */
SELECT Employees.Name, LastName
  FROM Employees INNER JOIN Departments
  ON Employees.Department = Departments.Code
    AND Departments.Budget > 60000;

/* With subquery */
SELECT Name, LastName FROM Employees
  WHERE Department IN
  (SELECT Code FROM Departments WHERE Budget > 60000);
```

13. Select the departments with a budget larger than the average budget of all the departments.

```sql
SELECT *
  FROM Departments
  WHERE Budget >
  (
    SELECT AVG(Budget)
    FROM Departments
  );
```

14. Select the names of departments with more than two employees.

```sql
/*With subquery*/
SELECT D.Name FROM Departments D
  WHERE 2 < 
  (
   SELECT COUNT(*) 
     FROM Employees
     WHERE Department = D.Code
  );
/* With IN and subquery */
SELECT Name FROM Departments
  WHERE Code IN
  (
    SELECT Department
      FROM Employees
      GROUP BY Department
      HAVING COUNT(*) > 2
  );

/* With UNION. This assumes that no two departments have
   the same name */
SELECT Departments.Name
  FROM Employees INNER JOIN Departments
  ON Department = Code
  GROUP BY Departments.Name
  HAVING COUNT(*) > 2;
```

