# ORM - Object Relational Mapping

- [ORM - Object Relational Mapping](#orm---object-relational-mapping)
  - [**Technical ORM Questions:**](#technical-orm-questions)
  - [**Behavioral ORM Questions:**](#behavioral-orm-questions)


## **Technical ORM Questions:**

1. **What is ORM, and why is it used?**
   - ORM stands for Object-Relational Mapping, which is a programming technique that allows us to map objects in our application code to tables in a relational database. It's used to simplify database interactions and eliminate the need to write raw SQL queries, making it easier to work with databases in object-oriented applications.

2. **Name some popular ORM frameworks.**
   - Some well-known ORM frameworks include Hibernate for Java, Entity Framework for .NET, SQLAlchemy for Python, and Doctrine for PHP.

3. **How does ORM handle database operations?**
   - ORM frameworks use mapping configurations to link application domain objects (entities) to database tables. They provide methods to perform CRUD operations like Create, Read, Update, and Delete, which are translated into SQL queries or database commands under the hood.

4. **What are the primary components of an ORM framework?**
   - The main components of an ORM framework include entity classes that represent database tables, mapping configurations that define how entities are linked to tables, and a session or unit of work for managing database transactions.

5. **Explain the difference between lazy loading and eager loading in ORM.**
   - Lazy loading means that related objects are only fetched from the database when accessed, which can reduce unnecessary queries. Eager loading loads related objects upfront when the main object is queried, which can improve performance but might load more data than necessary.

6. **What are the common challenges in ORM?**
   - Common challenges in ORM include performance bottlenecks due to inefficient queries, handling database schema changes, and dealing with complex or custom queries that are not well-suited for ORM frameworks.

7. **How do you optimize database queries when using an ORM?**
   - Query optimization techniques in ORM include batch processing, caching frequently used data, using indexing, and carefully designing the database schema to match application requirements.

8. **What is a one-to-many and many-to-many relationship in ORM?**
   - In ORM, a one-to-many relationship means that one entity can be associated with multiple instances of another entity. A many-to-many relationship means that multiple instances of one entity can be associated with multiple instances of another entity.

9. **How do you map an inheritance hierarchy in ORM?**
   - Inheritance hierarchies can be mapped in ORM using various strategies like single-table inheritance (where all subclasses share one table), table per class (each class gets its table), or table per subclass (each class gets its table and the base class table).

## **Behavioral ORM Questions:**

10. **Can you describe a project where you used ORM in a real-world scenario?**
    - Certainly, in my previous role, I worked on a customer management system where we used Hibernate as the ORM framework for a Java-based application. We mapped customer data to database tables and could easily perform operations like adding, updating, and querying customer information, which significantly streamlined our development process.

11. **How do you handle schema changes in a production environment when using ORM?**
    - When schema changes are required, we usually create database migration scripts and follow a version control approach. The ORM framework often provides tools for generating these scripts, which we can then execute to update the database schema without losing data.

12. **Have you worked with any specific ORM framework extensively?**
    - Yes, I have significant experience with Entity Framework in .NET. I used it in several projects to map entities to database tables, manage relationships, and optimize queries for performance.

13. **How do you balance the convenience of using an ORM with the need for fine-grained control over database queries?**
    - I believe in using ORM for routine operations and leveraging its convenience. However, for complex queries or when performance is critical, I'm comfortable writing custom SQL queries and integrating them with the ORM framework when necessary. It's all about striking the right balance between convenience and control.

14. **Can you explain a situation where you had to optimize database queries for a performance-critical application?**
    - In a recent project, we had a performance issue with an application using Hibernate. We addressed it by reviewing the generated SQL queries, optimizing the database schema, and implementing caching strategies to reduce query load. These changes resulted in a significant performance improvement.

15. **How do you stay up-to-date with the latest developments in ORM and database technologies?**
    - To stay current, I regularly read documentation and articles related to ORM frameworks. I also participate in online communities, attend relevant conferences, and follow thought leaders in the field.

16. **Describe a situation where you had to troubleshoot and resolve an issue related to ORM.**
    - In one project, we encountered a problem with a Hibernate query not performing as expected. After in-depth analysis, I realized that it was due to improper indexing. I fixed the issue by adding the appropriate indexes to the database, resulting in a significant performance boost.