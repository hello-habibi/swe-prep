# Database Management System

- [Database Management System](#database-management-system)
  - [Database?](#database)
  - [DBMS?](#dbms)
  - [RDBMS?](#rdbms)
  - [2 Tier and 3 Tier Database Scheme or Architecture](#2-tier-and-3-tier-database-scheme-or-architecture)
  - [Integrity Constraints](#integrity-constraints)
  - [Keys](#keys)
    - [Candidate Key](#candidate-key)
    - [Primary Key (PK = Unique + Not Null)](#primary-key-pk--unique--not-null)
    - [Alternate Key (AK):](#alternate-key-ak)
    - [Foreign Key](#foreign-key)
      - [Referential Integrity](#referential-integrity)
    - [Composite Key:](#composite-key)
    - [Super Key](#super-key)
  - [Entity Relation (ER) Model](#entity-relation-er-model)
    - [Type of Attributes](#type-of-attributes)
    - [Relationship](#relationship)
      - [One to One (1:1)](#one-to-one-11)
      - [One to Many (1:M)](#one-to-many-1m)
      - [Many to Many (N:M)](#many-to-many-nm)
  - [Normalization](#normalization)
    - [First Normal Form](#first-normal-form)
    - [Second Normal Form](#second-normal-form)
    - [Third Normal From](#third-normal-from)
    - [BCNF (Boys Codd Normal Form)](#bcnf-boys-codd-normal-form)
  - [De-normalization](#de-normalization)
  - [Transaction](#transaction)
    - [ACID Property](#acid-property)
    - [Transaction States](#transaction-states)
  - [CCP (Concurrent Control Protocol)](#ccp-concurrent-control-protocol)
  - [Database Lock](#database-lock)
  - [Database Indexing](#database-indexing)
  - [SQL vs NO-SQL](#sql-vs-no-sql)
  - [ORM](#orm)
  - [MySQL - SQL Query](#mysql---sql-query)
    - [Find the Second Highest Salary](#find-the-second-highest-salary)
    - [Find the Employee Manager](#find-the-employee-manager)
    - [Remove Duplicates](#remove-duplicates)
    - [JOIN](#join)
    - [Rollback \& Commit](#rollback--commit)
    - [Trigger](#trigger)


## Database?

A database is an organized collection of structured information, or data, typically stored electronically in a computer system. A database is usually controlled by a database management system (DBMS). Databases are used to store, manage, and retrieve information in a systematic and structured manner.

**Key characteristics of databases include**:

- Data Structure (tables, rows, columns)
- Data Integrity (store data must be accurate, validation, constraints (not null, unique, check), referential integrity)
- Querying (SQL)
- ACID Properties (Atomicity, Consistency, Isolation, Durability)
- Scalability (Large number of user and data)
- Security (Access control - sensitive data)

**Type of Databases**:

- Relational (Structured - MySQL, Oracle, PostgreSQL)
- NoSQL (Unstructured or semi-structured - MongoDB)
- Graph DB (Social network and Recommendation System - **Neo4j**)
- Time Series Data (Optimized for storing and querying time series data - in stock market, **InfluxDB**)

## DBMS?

Database Management System (DBMS) is a software for storing and retrieving users’ data while considering appropriate security measures. It consists of a group of programs which manipulate the database. The DBMS accepts the request for data from an application and instructs the operating system to provide the specific data.

**Advantages**:

- Improved data sharing (multi)
- Improved data security
- Better data integration
- Minimized data inconsistency
- Improved data access
- Improved decision making
- Improved end-user productivity

## RDBMS?

A Relational Database Management system (RDBMS) is a database management system that is based on the relational model. It has the following major components: Table, Record/Tuple/Row, Field, and Column/Attribute. Examples of the most popular RDBMS are MYSQL, Oracle, IBM DB2, and Microsoft SQL Server database.

Relational databases have the following properties:

- Values are atomic.
- All of the values in a column have the same data type.
- Each row is unique.
- The sequence of columns is insignificant.
- The sequence of rows is insignificant.
- Each column has a unique name.
- Integrity constraints maintain data consistency across multiple tables.

## 2 Tier and 3 Tier Database Scheme or Architecture

- **2-Tier**: `Client Application - Database Server`
  - Simple
  - Security Issue
  - Not applicable for large no. of users.
  - Client - Server Architecture

**Example**: Physically goto to Rail-station or banking, and take the services.

- **3-Tier**: `Client Application - Application Server/Business logic - Database Server`
  - Complex
  - Maintain problem
  - Improve security.
  - Applicable Large no. of users.

**Example**: Most of the web services are 3-tier architecture based.

## Integrity Constraints

Integrity constraints are rules defined in a db to maintain data accuracy, consistency and reliability.

**Types of Integrity Constraints**:

-  Domain Constraints (Age: Int check(age > 0), Name: Varchar, mobile int) 
-  Entity Integrity Constraints (Primary key - not null and unique)
-  Referential Integrity Constraints (Foreign Key)
-  Key Constraints (Candidate Key - Unique (License no., passport, birth-certificate no., NID no.))

## Keys

A **key** refers to an `attribute/a set of attributes` that help us identify a row (or tuple) uniquely in a table (or relation). A key is also used when we want to establish relationships between the different columns and tables of a relational database.


<div align="center">
  <h3>Student Table</h3>

  | StudentID | FirstName | LastName | Age | Major            |
  | --------- | --------- | -------- | --- | ---------------- |
  | 101       | John      | Doe      | 20  | Computer Science |
  | 102       | Jane      | Smith    | 22  | Engineering      |
  | 103       | Mark      | Johnson  | 21  | Biology          |
  | 104       | Sarah     | Lee      | 19  | History          |
</div>

**Key** is one of the attribute from the above table, all keys are `StudentId`, `FirstName`, `LastName`, `Age`, `Major`

**Key** can uniquely identify any two tuples. 

For student table, we can assume `StudentId`  uniquely identify the Student table.

### Candidate Key

A **candidate** key is a column or a combination of columns that uniquely identifies each row in a table. It is used to ensure that there are no duplicate or ambiguous records in a table. A Candidate key is a subset of Super keys and devoid of unnecessary attributes that are not important for uniquely identifying tuples.

or,

A **candidate** key is a set of attributes that can be used as a primary key. In a table, you can have multiple candidate keys. **Example**: In an "Employees" table, both the "Employee ID" and "Social Security Number" can be candidate keys.

<div align="center">
  <h3> Student Table</h3>

  | Student ID | Student Email     | National ID | First Name | Last Name | Age | Major            |
  | ---------- | ----------------- | ----------- | ---------- | --------- | --- | ---------------- |
  | 101        | john@example.com  | US123456    | John       | Doe       | 20  | Computer Science |
  | 102        | jane@example.com  | UK987654    | Jane       | Smith     | 22  | Engineering      |
  | 103        | mark@example.com  | CA456789    | Mark       | Johnson   | 21  | Biology          |
  | 104        | sarah@example.com | AU789012    | Sarah      | Lee       | 19  | History          |

</div>

For above table,

- Student Id
- Student Mail
- National Id

is the candidate key.

### Primary Key (PK = Unique + Not Null) 

- A **primary** key is a unique identifier for each record in a table. It ensures the uniqueness of each record and is used to enforce data integrity.
- In a "Students" table, the "Student ID" column can be the primary key, ensuring that each student has a unique ID.

### Alternate Key (AK):

An **alternate** key is a candidate key that is not chosen as the primary key. **Example**: In the same "Employees" table, if "Employee ID" is chosen as the primary key, then "Social Security Number" becomes an alternate key.

### Foreign Key

A **foreign** key is an attribute in one table that refers to the primary key in another table, establishing relationships between tables.

Or, A **foreign** key is an attribute or set of attributes that references to primary key of the same table or another table (relation).

**Customer Table**

| **Customer ID(PK)** | First Name | Last Name | Email             | Phone          |
| ------------------- | ---------- | --------- | ----------------- | -------------- |
| 101                 | John       | Doe       | john@example.com  | (123) 456-7890 |
| 102                 | Jane       | Smith     | jane@example.com  | (456) 789-0123 |
| 103                 | Mark       | Johnson   | mark@example.com  | (789) 123-4567 |
| 104                 | Sarah      | Lee       | sarah@example.com | (234) 567-8901 |

**Order Table**

| Order ID | **Customer ID(FK)** | Order Date | Total Amount |
| -------- | ------------------- | ---------- | ------------ |
| 201      | 101                 | 2023-10-01 | $100.00      |
| 202      | 102                 | 2023-10-02 | $75.50       |
| 203      | 103                 | 2023-10-03 | $225.25      |
| 204      | 101                 | 2023-10-03 | $50.00       |
| 205      | 104                 | 2023-10-04 | $120.75      |


In **Order** table `Customer Id` is the `FK`, that is `PK` in **Customer** table.

In **MySQL**:

```sql
-- Create the Customer table
CREATE TABLE Customer (
    CustomerID INT PRIMARY KEY,
    FirstName VARCHAR(50),
    LastName VARCHAR(50),
    Email VARCHAR(100),
    Phone VARCHAR(15)
);

-- Create the Order table
CREATE TABLE Order (
    OrderID INT PRIMARY KEY,
    CustomerID INT,  -- references Customer(CustomerId)
    OrderDate DATE,
    TotalAmount DECIMAL(10, 2),
    FOREIGN KEY (CustomerID) REFERENCES Customer(CustomerID)
);

-- Alter table
ALTER TABLE Order  
ADD CONSTRAINT 
FOREIGN KEY (CustomerId)
REFERENCES Customer(CustomerId)
```

> A table contains multiple **FK**

#### Referential Integrity

[Referential Integrity in FK](https://youtu.be/DM2lAomoDrg?list=PLxCzCOWd7aiFAN6I8CuViBuCdJgiOkT2Y)

**Student**:

| Roll No | Name         | Address     |
| ------- | ------------ | ----------- |
| 101     | John Doe     | 123 Main St |
| 102     | Jane Smith   | 456 Elm Ave |
| 103     | Mark Johnson | 789 Oak Dr  |
| 104     | Sarah Lee    | 234 Pine Rd |

**Course**:

| Course ID | Course Name    | Roll No |
| --------- | -------------- | ------- |
| 201       | Math 101       | 101     |
| 202       | History 101    | 102     |
| 203       | Science 101    | 103     |
| 204       | Literature 101 | 104     |

| Operation | Referenced Table (Student)            | Referencing Table (Course) |
| --------- | ------------------------------------- | -------------------------- |
| Insert    | No violation                          | May cause violation (FK)   |
| Update    | May cause violation (PK value update) | May cause violation (FK)   |
| Delete    | May cause violation (PK value delete) | No violation               |

- **Referenced table**:
  - **Insert**: No violation. We can add any number of students without any violation.
  - **Update**: If we change student roll no., that may create a problem. Suppose if we update `101` to `110`, then **Course** table roll no. should be changed. We can solve this problem using `ON_UPDATE_CASECADE`
  - **Delete**: If we delete a student, then it may create a problem. Suppose if we delete student who's id is `102`. But in referencing table is shows student who's id is `102` is read `History Course`. Question aries, a person who is not a student, how can he/she study a course. To solve this problem we can use `ON_DELETE_CASECADE`.

Same for **Referencing table**. 

### Composite Key:

A **composite** key is a primary key that consists of two or more attributes combined to uniquely identify records.
**Example**: In an "Orders" table, a composite key could be composed of "Order ID" and "Customer ID" to uniquely identify orders for a particular customer.

### Super Key

- Super key is a combination of all possible attributes which can uniquely identify two tuples in a table.
- Super set of candidate key is known is Super Key.

Candidate Key + Any other Attribute -> Super Key

| RollNo | Name | Age |
| ------ | ---- | --- |
| 1      | A    | 12  |
| 2      | B    | 12  |

Here RollNo is a candidate key, 

Now super keys are,

- RollNo + Name 
- RollNo + Age 
- RollNo + Name + Age

## Entity Relation (ER) Model

- **Entity**: Any object which has physical existence is known as **entity**. Ex: Student(....), Customer(....)
- **Relation**: Association of Two or more entities. 

```
                    Entity               Relation               Entity
            Student(roll, name, age) -----<Study>----- Course(courseId, courseName, roll)
```

- **Entity**: Student, Course, Department
- **Schema**: Student(roll, name, address, age), Course(courseId, courseName, roll)
- **Attributes**: Characteristics of an entity. For student entity `roll`, `name`, `address`, and `age` is an attributes.

### Type of Attributes

Assume `Student(roll, name, address, mobile no., course, age)` 

- Single(roll no., age) vs Multi-valued(address)
- Simple(age) vs Composite(name) - can be divided by first_name, middle_name, & last_name 
- Stored(DOB) vs Derived(age)
- Key(Used to uniquely identify each record - roll) and Non-key(mobile no. name, address, age, course)
- Required (roll, name, address), Non-required(mobile no.)
- Complex (Composite + Multi-valued)

[Attributes and Keys in ER Diagrams](https://csveda.com/database-management-system/attributes-and-keys-in-er-diagrams/) 

![images](images/Attribute-Representation-in-ER-Diagram.png)

### Relationship

#### One to One (1:1)

One-to-one relationships are used when one entity is associated with at most one other entity. For example, a Blog has one BlogHeader , and that BlogHeader belongs to a single Blog.

**One Way**:

**Employee Table:**

| EID(pk) | Name         | Address     |
| ------- | ------------ | ----------- |
| 101     | John Doe     | 123 Main St |
| 102     | Jane Smith   | 456 Elm Ave |
| 103     | Mark Johnson | 789 Oak Dr  |
| 104     | Sarah Lee    | 234 Pine Rd |

**Department Table:**

| DID(pk) | Name      | Location      |
| ------- | --------- | ------------- |
| 1       | HR        | New York      |
| 2       | Marketing | Los Angeles   |
| 3       | Finance   | Chicago       |
| 4       | IT        | San Francisco |

**Work Table (One-to-One Relationship):**

| EID(fk) | DID(fk) |
| ------- | ------- |
| 101     | 1       |
| 102     | 2       |
| 103     | 3       |
| 104     | 4       |

In this example:

- The "Employee" table contains information about employees, with "EID" as the primary key.
- The "Department" table contains information about departments, with "DID" as the primary key.
- The "Work" table represents the one-to-one relationship between employees and departments, with "EID" referencing the "Employee" table and "DID" referencing the "Department" table.

In one-to-one relationship table, both eid and did can be primary key. So we can merger either (Employee + work)
or (Work + Department).

**Another Way**:

| Employee ID(pk) | First Name | Last Name |       Email       | Department ID(fk) |
| --------------- | ---------- | --------- | :---------------: | :---------------: |
| 101             | John       | Doe       | john@example.com  |         1         |
| 102             | Jane       | Smith     | jane@example.com  |         2         |
| 103             | Mark       | Johnson   | mark@example.com  |         3         |
| 104             | Sarah      | Lee       | sarah@example.com |         4         |


| Department ID(pk) | Department Name |
| ----------------- | --------------- |
| 1                 | HR              |
| 2                 | Marketing       |
| 3                 | Finance         |
| 4                 | IT              |



#### One to Many (1:M)

In a one-to-many relationship, one record in a table can be associated with one or more records in another table. For example, each customer can have many sales orders.

**First way**:

You can create three tables, one for "Customers," one for "Orders," and one to represent the relationship between them. Here's how you can do it in Markdown:

**Customers Table:**

| CID(pk) | Name         | City          |
| ------- | ------------ | ------------- |
| 101     | John Doe     | New York      |
| 102     | Jane Smith   | Chicago       |
| 103     | Mark Johnson | Los Angeles   |
| 104     | Sarah Lee    | San Francisco |

**Orders Table:**

| OID(pk) | Item      | Cost  | Date       |
| ------- | --------- | ----- | ---------- |
| 201     | Product A | 50.00 | 2023-10-01 |
| 202     | Product B | 75.50 | 2023-10-02 |
| 203     | Product C | 25.25 | 2023-10-03 |
| 204     | Product D | 30.00 | 2023-10-03 |
| 205     | Product E | 45.75 | 2023-10-04 |

**Customer Orders Relationship Table:**

| CID(fk) | OID(pk, fk) |
| ------- | ----------- |
| 101     | 201         |
| 101     | 203         |
| 102     | 202         |
| 103     | 205         |
| 104     | 204         |

Meanwhile in Relationship table, **OID** is the primary key, we can combined **Relationship table with Order Table**

**Second way**:

**Customer Table:**

| CID(pk) | Name         | City          |
| ------- | ------------ | ------------- |
| 101     | John Doe     | New York      |
| 102     | Jane Smith   | Chicago       |
| 103     | Mark Johnson | Los Angeles   |
| 104     | Sarah Lee    | San Francisco |

**Order Table:**

| OID(pk) | Item      | Cost  | CID(fk) | Date       |
| ------- | --------- | ----- | ------- | ---------- |
| 201     | Product A | 50.00 | 101     | 2023-10-01 |
| 202     | Product B | 75.50 | 102     | 2023-10-02 |
| 203     | Product C | 25.25 | 101     | 2023-10-03 |
| 204     | Product D | 30.00 | 104     | 2023-10-03 |
| 205     | Product E | 45.75 | 103     | 2023-10-04 |

#### Many to Many (N:M)

A many-to-many relationship exists when one or more items in one table can have a relationship to one or more items in another table.

**Student Table:**

| Student ID | First Name | Last Name | Age | Major            |
| ---------- | ---------- | --------- | --- | ---------------- |
| 101        | John       | Doe       | 20  | Computer Science |
| 102        | Jane       | Smith     | 22  | Engineering      |
| 103        | Mark       | Johnson   | 21  | Biology          |
| 104        | Sarah      | Lee       | 19  | History          |

**Course Table:**

| Course ID | Course Name     | Instructor    |
| --------- | --------------- | ------------- |
| 201       | Data Structures | Prof. Smith   |
| 202       | Calculus        | Prof. Johnson |
| 203       | Chemistry 101   | Prof. Brown   |
| 204       | History of Art  | Prof. Lee     |

**Study Table (Many-to-Many Relationship):**

| Student ID | Course ID |
| ---------- | --------- |
| 101        | 201       |
| 101        | 202       |
| 102        | 201       |
| 103        | 203       |
| 104        | 204       |

Here we cannot combined both because in **Study** table **Student id and Course Id** combined-ly is the **primary key**.


## Normalization

Normalization is the process of organizing data in a database. It includes creating tables and establishing relationships between those tables according to rules designed both to protect the data and to make the database more flexible by eliminating redundancy and inconsistent dependency.

### First Normal Form

**Note**: Every table must contains primary key.

- Table should not contains any multi-valued attribute.
- In 1NF, each column in a table must have atomic (indivisible) values, and each row must be unique. There should be no repeating groups or arrays.

In 1NF, each column must contain atomic (indivisible) values, and there should be no repeating groups or arrays within a row. Here's an example of a table that violates 1NF.

**Table: Student**

| roll(pk) | name | course      |
| -------- | ---- | ----------- |
| 1        | A    | C/C++       |
| 2        | B    | Java        |
| 3        | A    | Python/Ruby |

Here the course column contains multi-valued column. In first normal form, there cannot contains any multi-valued attribute. So we can mitigate this problem in several ways.

**First Way**:

| roll | name | course |
| ---- | ---- | ------ |
| 1    | A    | C      |
| 1    | A    | C++    |
| 2    | B    | Java   |
| 3    | A    | Python |
| 3    | A    | Ruby   |

`pk = roll + course`

**Second Way**:

| roll(pk) | name | course1 | course2 |
| -------- | ---- | ------- | ------- |
| 1        | A    | C       | C++     |
| 2        | B    | Java    | NULL    |
| 3        | A    | Python  | Ruby    |

**Best way**: Divide the table in two separate table.

| roll(pk) | name |
| -------- | ---- |
| 1        | A    |
| 2        | B    |
| 3        | A    |

and,

| roll(fk) | course |
| -------- | ------ |
| 1        | C      |
| 1        | C++    |
| 2        | Java   |
| 3        | Python |
| 3        | Ruby   |

`pk = roll + course`

### Second Normal Form

- Table must be in first normal form.
- Table should not contain any partial dependency. (All the non-prime attributes should be fully functional dependent on candidate key)

To create a table that violates the Third Normal Form (3NF) by having partial dependency on a non-prime attribute (storeId), you can design a simple example. Here's a table that exhibits this partial dependency:

**Table: CustomerStoreLocations**

| CustomerId | StoreId | Location      |
| ---------- | ------- | ------------- |
| 1          | 1       | New York      |
| 2          | 2       | Los Angeles   |
| 3          | 1       | New York      |
| 4          | 3       | San Francisco |
| 5          | 2       | Los Angeles   |

- **Primary Key**: (CustomerId, StoreId)
- **Candidate key**: CustomerId, StoreId
- **Prime Attribute**: CustomerId, StoreId
- **Non-prime attribute**: Location

According to 2nd normal from any non prime attribute should be fully functional depended on candidate key, or table should not contains any partial dependency. 

But in the above table `StoreId` and `Location` is partially depended. To fix this issue, we divided the table. **Every time, if there is any issues we divided the table**.

| CustomerId | StoreId(fk) |
| ---------- | ----------- |
| 1          | 1           |
| 2          | 2           |
| 3          | 1           |
| 4          | 3           |
| 5          | 2           |

| StoreId(pk) | Location      |
| ----------- | ------------- |
| 1           | New York      |
| 2           | Los Angeles   |
| 3           | San Francisco |

Now above tables are in 2nd normal form.

### Third Normal From

- Table must be in 2nd normal form.
- And there shouldn't be any transitive dependency.  `A -> B -> C` is a transitive dependency. `A->C`
- or we can say, non-prime attribute cannot determine non-prime attribute.

**Student Table**:

| rollno | district | division   |
| ------ | -------- | ---------- |
| 1      | Jamalpur | Mymensingh |
| 2      | Dinajpur | Rangpur    |
| 3      | Jamalpur | Mymensingh |
| 4      | Pabna    | Rajshahi   |
| 5      | Dinajpur | Rangpur    |

- CK (rollno)
- FD (rollno->district) & (district -> division)  ----> (rollno -> division) (transitive dependency)

Also we can explain the same problem in different way, `no non-prime attribute cannot determine any non-prime attribute`.

Here district is determine by division. or division is determine by district.

| rollno(pk) | district | division(fk) |
| ---------- | -------- | ------------ |
| 1          | Jamalpur | 1            |
| 2          | Dinajpur | 2            |
| 3          | Jamalpur | 1            |
| 4          | Pabna    | 3            |
| 5          | Dinajpur | 2            |

| divId(pk) | division   |
| --------- | ---------- |
| 1         | Mymensingh |
| 2         | Rangpur    |
| 3         | Rajshahi   |

### BCNF (Boys Codd Normal Form)

LHS of FD should only and only can be a candidate key or a super key. 

## De-normalization

The goal of demoralization is to move data from normalized tables back into a single table to have the data where it is needed. For example, if a query joins multiple tables to get the data but indexing is not sufficient, demoralizing may be better.

Denormalization is a database design technique that involves intentionally introducing redundancy into the data model to improve query performance. It goes against the principles of normalization, which aim to eliminate redundancy to maintain data integrity and reduce storage space. Denormalization is typically performed for specific use cases where query performance is critical and the trade-offs are acceptable. Here are some reasons why you might consider denormalization:

Query Performance: The primary motivation for denormalization is to optimize query performance. In some cases, highly normalized databases may require complex and resource-intensive JOIN operations to retrieve data. Denormalization can reduce or eliminate the need for JOINs, resulting in faster query execution.

Reduced JOINs: JOIN operations can be computationally expensive, especially for large datasets. By denormalizing data, you can reduce the number of JOINs required to retrieve information. This can lead to a significant improvement in query response times.

## Transaction

A database transaction is a sequence of multiple operations performed on a database, and all served as a single logical unit of work — taking place wholly or not at all.

Simply we can say transaction is a logical unit of works. Transaction by default atomic in nature. 

- **Rollback**
- **Commit**

### ACID Property

Every transaction must satisfy this properties. Before and after transaction, database must consistent. To achieve consistency in DB we need to must follow or ensure ACID properties in transaction.

ACID is an acronym that stands for Atomicity, Consistency, Isolation, and Durability. These properties are essential in database management and ensure the reliability and integrity of transactions within a database:

1. **Atomicity:** Transactions are atomic, meaning they are treated as a single, indivisible unit. Either the entire transaction is completed, or none of it is. If any part of the transaction fails, the entire transaction is rolled back to its original state.

2. **Consistency:** Transactions bring the database from one consistent state to another consistent state. This means that the data must satisfy certain integrity constraints before and after the transaction. If a transaction violates these constraints, it is rolled back.

3. **Isolation:** Transactions are isolated from each other. Even if multiple transactions are executed concurrently, each transaction is unaware of the existence of others. This isolation ensures that the results of one transaction do not affect the results of others until they are committed.

4. **Durability:** Once a transaction is committed, its effects are permanent and survive system failures. Data changes made by committed transactions are stored securely and can be recovered even if the system crashes.

### Transaction States

![images](images/tstate.png)

1. **Active:** The transaction is in progress and has executed some of its operations but has not yet been completed.

2. **Partially Committed:** The transaction has executed all its operations and is waiting for a confirmation to be committed. In this state, the changes made by the transaction are not yet permanent and can still be rolled back.

3. **Committed:** The transaction has successfully executed all its operations, and the changes are now permanent and can be seen by other transactions. Once committed, the transaction cannot be rolled back.

4. **Aborted:** The transaction has encountered an error or exception and has been rolled back. In this state, any changes made by the transaction are undone, and the database is reverted to its state before the transaction began.

5. **Failed:** The transaction has encountered a system failure or an unexpected error. In this state, the transaction cannot proceed, and it may be retried or abandoned depending on the system's recovery mechanisms.

## CCP (Concurrent Control Protocol)

Concurrency Control is the management procedure that is required for controlling concurrent execution of the operations that take place on a database.

The concurrency control protocols ensure the atomicity, consistency, isolation, durability and serializability of the concurrent execution of the database transactions.

Therefore, these protocols are categorized as:

- **Lock Based Concurrency Control Protocol** - `shared-lock(only for read)`, `exclusive-lock(r/w)`
- Timestamp Concurrency Control Protocol
- Validation Based Concurrency Control Protocol



## Database Lock

Database lock provide better concurrency and prevent to access uncontrolled data. 

## Database Indexing

Indexing is a way to optimize the performance of a database by minimizing the number of disk accesses required when a query is processed. It is a data structure technique which is used to quickly locate and access the data in a database.


## SQL vs NO-SQL

Here's a comparison of SQL (relational databases) and NoSQL databases in a table form:

| Aspect            | SQL (Relational Databases)           | NoSQL Databases                |
|-------------------|-------------------------------------|--------------------------------|
| Data Structure    | Tables with rows and columns        | Various, including documents, key-value, column-family, graph, and more |
| Schema            | Fixed schema with structured data    | Dynamic schema with unstructured or semi-structured data |
| Query Language    | SQL (Structured Query Language)      | Query languages specific to each NoSQL database (e.g., MongoDB uses MongoDB Query Language) |
| Scaling           | Vertical scaling (scaling up)        | Horizontal scaling (scaling out) |
| Consistency       | Strong consistency                  | Eventual consistency (varies by type) |
| ACID Transactions | Supported                            | May support, but often focuses on CAP theorem (Consistency, Availability, Partition Tolerance) |
| Joins             | Easily support complex joins         | Limited or no support for complex joins |
| Relationships     | Relational data model with foreign keys | No fixed relationships; data often denormalized |
| Speed             | Structured and optimized for read-heavy workloads | Flexible, suitable for write-heavy and unstructured data |
| Use Cases         | Well-suited for structured, tabular data, and transactions | Varied use cases including document storage, caching, real-time analytics, and more |
| Examples          | MySQL, PostgreSQL, Oracle, SQL Server | MongoDB, Cassandra, Redis, Couchbase, Neo4j |


## ORM 

ORM stands for Object-Relational Mapping, which is a programming technique that allows us to map objects in our application code to tables in a relational database. It's used to simplify database interactions and eliminate the need to write raw SQL queries, making it easier to work with databases in object-oriented applications.

- Performance issue
- dealing with complex or custom queries that are not well-suited for ORM frameworks

## MySQL - SQL Query

![images](images/637b27b7e8229_difference_between_delete_and_truncate.png)

### Find the Second Highest Salary

- Using order by clause

```sql
SELECT DISTINCT salary
FROM Employee
ORDER BY salary desc
Limit 1, 1; -- Limit 1 offset 1
```

- Using sub-query

```sql
SELECT MAX(salary)
FROM Employee
where salary < ( SELECT MAX(salary) FROM Employee);
```

### Find the Employee Manager

- Self Join

```sql
CREATE TABLE Employees (
    EmployeeID INT PRIMARY KEY,
    FirstName VARCHAR(50),
    LastName VARCHAR(50),
    ManagerID INT  -- Foreign key to EmployeeID (self-join)
);

-- Insert sample data
INSERT INTO Employees (EmployeeID, FirstName, LastName, ManagerID)
VALUES
    (1, 'John', 'Doe', NULL),   -- CEO, no manager
    (2, 'Alice', 'Smith', 1),   -- Employee reporting to John Doe
    (3, 'Bob', 'Johnson', 1),   -- Employee reporting to John Doe
    (4, 'Carol', 'Williams', 2), -- Employee reporting to Alice Smith
    (5, 'David', 'Brown', 2);   -- Employee reporting to Alice Smith

SELECT * FROM Employees;

SELECT e.FirstName, m.FirstName
FROM Employees AS e
LEFT JOIN Employees AS m on m.EmployeeID = e.managerId;
```

### Remove Duplicates

### JOIN

```SQL
SELECT ___, ___, ___
FROM T1
INNER/LEFT/RIGHT JOIN T2 ON T1.___ = T2.___
INNER/LEFT/RIGHT JOIN T3 ON T2.___ = T3.___
WHERE
GROUP BY
HAVING 
ORDER BY
LIMIT .....
```

### Rollback & Commit

```sql
-- DEFAULT CONFIGURATION IS AUTOCOMMIT = 1
SET AUTOCOMMIT = 0;

SQL STATEMENT_1....;
SQL STATEMENT_2....;
SQL STATEMENT_3....;
        :
        :
        :
        :
SQL STATEMENT_N....;

COMMIT / ROLLBACK;
```

### Trigger

```sql
-- Create the Orders table
CREATE TABLE Orders (
    OrderID INT PRIMARY KEY,
    CustomerName VARCHAR(255),
    OrderAmount DECIMAL(10, 2)
);

-- Create the OrderAudit table to log changes
CREATE TABLE OrderAudit (
    LogID INT PRIMARY KEY,
    OrderID INT,
    Action VARCHAR(10),
    ChangeDate DATETIME
);

-- Create a trigger that logs changes to the Orders table
CREATE TRIGGER LogOrderChanges
ON Orders
AFTER INSERT, UPDATE, DELETE
AS
BEGIN
    -- Insert a record into the OrderAudit table when an operation occurs
    IF EXISTS (SELECT 1 FROM inserted)
    BEGIN
        INSERT INTO OrderAudit (OrderID, Action, ChangeDate)
        SELECT OrderID, 'INSERT', GETDATE() FROM inserted;
    END

    IF EXISTS (SELECT 1 FROM deleted)
    BEGIN
        INSERT INTO OrderAudit (OrderID, Action, ChangeDate)
        SELECT OrderID, 'DELETE', GETDATE() FROM deleted;
    END
END;
```