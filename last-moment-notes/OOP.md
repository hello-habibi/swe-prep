# OOP

- [OOP](#oop)
  - [Java](#java)
    - [Data Hiding](#data-hiding)
    - [Abstraction](#abstraction)
    - [Encapsulation](#encapsulation)
    - [Tightly Encapsulate](#tightly-encapsulate)
    - [IS-A Relationship(Inheritance)](#is-a-relationshipinheritance)
      - [Multi Class Inheritance](#multi-class-inheritance)
      - [Multi Level Inheritance](#multi-level-inheritance)
      - [Cyclic Inheritance](#cyclic-inheritance)
    - [HAS-A relationship](#has-a-relationship)
    - [Composition vs Aggregation](#composition-vs-aggregation)
    - [Method Signature](#method-signature)
    - [Polymorphism](#polymorphism)
    - [Three Pillars of OOP's](#three-pillars-of-oops)
    - [Anonymous Class](#anonymous-class)
    - [Inner Classes](#inner-classes)
    - [Exception](#exception)
    - [Multithreading](#multithreading)
    - [Collections](#collections)
    - [Java Swing](#java-swing)
    - [Generics](#generics)
    - [Functional Interfaces](#functional-interfaces)
    - [Stream API](#stream-api)
  - [C++](#c)
    - [Virtual Function](#virtual-function)
    - [Inheritance](#inheritance)
    - [Polymorphism](#polymorphism-1)
  - [Python](#python)
    - [Python Data Structure](#python-data-structure)
    - [Python OOP](#python-oop)
    - [Exception](#exception-1)


## Java

### Data Hiding

- Our internal data should not go out directly that is outside person can't access
our internal data directly.
- By using private modifier we can implement data hiding.

```java
class Account {
    private double balance;
    ......

    public String getData() {
        /* validation */

        return data;
    }
}
```

- After providing proper username and password only , we can access our Account information.
- The main advantage of data hiding is **security**.

**Note**: recommended modifier for data members is private.


### Abstraction

Hide internal implementation and just highlight the set of services, is called abstraction. By using **abstract** classes and **interfaces** we can implement abstraction.

```java
public abstract class MyAbstractClass {
    // Abstract method (no method body).
    public abstract void abstractMethod();
    
    // Concrete method with an implementation.
    public void concreteMethod() {
        // Implementation here
    }
}
```

```java
public interface MyInterface {
    // Constant fields are implicitly public, static, and final.
    int MY_CONSTANT = 42;

    // Method declarations (no method bodies) - implicitly public and abstract.
    void method1();

    void method2();

    // You can also define default methods with an implementation in Java 8+.
    default void defaultMethod() {
        // Implementation here
    }

    // You can define static methods in interfaces in Java 8+ as well.
    static void staticMethod() {
        // Implementation here
    }
}
```

By using ATM GUI screen bank people are highlighting the set of services what they are offering without highlighting internal implementation.

**The main advantages of Abstraction are**:

1. We can achieve security as we are not highlighting our internal
implementation.(i.e., outside person doesn't aware our internal implementation.)
2. Enhancement will become very easy because without effecting end user we can
able to perform any type of changes in our internal system.
3. It provides more flexibility to the end user to use system very easily.
4. It improves maintainability of the application.
5. It improves modularity of the application.
6. It improves easyness to use our system.


### Encapsulation

- Binding of data and corresponding methods into a single unit is called Encapsulation .
- If any java class follows data hiding and abstraction such type of class is said to be encapsulated class.
  
> Encapsulation=Data hiding +Abstraction

![images](images/bank.jpg)

Every data member should be declared as private and for every member we have to
maintain getter & Setter methods.

**The main advantages of encapsulation are** :
- We can achieve security.
- Enhancement will become very easy.
- It improves maintainability and modularity of the application.
- It provides flexibility to the user to use system very easily.

The main disadvantage of encapsulation is it increases length of the code and slows down execution.

### Tightly Encapsulate

Just every single variable are private. 

Which of the following classes are tightly encapsulated?

```java
class A {
    int x=10; //not
}

class B extends A {
    private int y=20; //not
}

class C extends B {
    private int z=30; //not
}
```

**Note**: if the parent class is not tightly encapsulated then no child class is tightly
encapsulated.

### IS-A Relationship(Inheritance)

1. Also known as inheritance.
2. By using "extends" keywords we can implement IS-A relationship.
3. The main advantage of IS-A relationship is reusability.

```java
class Parent {
    public void method1() {}
}

class Child extend Parent {
    public void method2() {}
}

class Test {
    public static void main(String[] args) {
        Parent p = new Parent();
        p.method1();                // valid
        p.method2();                // Invalid
    
        Child c = new Child();
        c.method1();                // valid
        c.method2();                // valid

        Parent p1 = new Child();
        p1.method1();               // valid
        p1.method2();               // invalid
    }
}
```

**Note** :

1. Whatever the parent has by default available to the child but whatever the child
has by default not available to the parent. Hence on the child reference we can
call both parent and child class methods. But on the parent reference we can call
only methods available in the parent class and we can't call child specific
methods.
2. Parent class reference can be used to hold child class object but by using that
reference we can call only methods available in parent class and child specific
methods we can't call.
3. Child class reference cannot be used to hold parent class object.

**Example**:
The common methods which are required for housing loan, vehicle loan, personal loan
and education loan we can define into a separate class in parent class loan. So that
automatically these methods are available to every child loan class.

```java
class Loan {
    //common methods which are required for any type of loan.
}

class HousingLoan extends Loan {
    //Housing loan specific methods.
}

class EducationLoan extends Loan {
    //Education Loan specific methods.
}
```

- For all java classes the most commonly required functionality is define inside
    object class hence object class acts as a root for all java classes.
- For all java exceptions and errors the most common required functionality
    defines inside Throwable class hence Throwable class acts as a root for exception hierarchy.

![images](images/object.jpg)

#### Multi Class Inheritance

Having more than one Parent class at the same level is called multiple inheritance. **Java doesn't support multiple inheritance.**

Java support multiple inheritance using **interfaces**

```java
interface A{}
interface B{}

class C implements A, B {}

class D {};

class E extends D implements A, B {}   // valid
class E implements A, B extends D {}   // invalid
```

#### Multi Level Inheritance

```java
class A {}            // Direct child of Object class
class B extends A{}   // B indirect child of Object class
```

Java doesn't support multiple inheritance cause, it creates ambiguity.

```java
class A {
    void method1();
}

class B {
    void method1();
}

class C extends A, B {
    .....
}

class Test {
    public static void main (String [] args) {
        C c = new C();

        c.method1();            // which method1() is called?
    }
}
```

> Interfaces having dummy declarations and they won't have implementations hence no ambiguity problem.

![images](images/multiple-interface.jpg)

#### Cyclic Inheritance 

Java doesn't support **cyclic inheritance**

```java
class A extends B {}       // invalid
class B extends A {}       // invalid

// or
class A extends A {}       // invalid
```

### HAS-A relationship

1. HAS-A relationship is also known as composition (or) aggregation.
2. There is no specific keyword to implement HAS-A relationship but mostly we can use **new operator**.
3. The main advantage of HAS-A relationship is reusability.

```java
class Engine {
    //engine specific functionality
}

class Car {
    Engine e=new Engine();
    //........................;
    //........................;
    //........................;
}
```

- class Car HAS-A engine reference.
- The main dis-advantage of HAS-A relationship increases dependency between the components and creates maintains problems.

### Composition vs Aggregation

Composition and aggregation are two ways to represent relationships between classes in object-oriented programming. They describe how one class is connected to another class, typically involving objects as components or parts of a whole. Let's explore both concepts with examples:

**Composition**: 

Composition is a "belong-to" type of relationship in which one object is logically related with other objects. It is also referred to as "has-a" relationship. We can understand has-a or belong-to by using the following example:

A classroom belongs to a school, or we can say a school has a classroom. So, calling both of them is only a matter of point of view.

Composition is a strong type of "has-a" relationship because the containing object is its owner. So, objects are tightly coupled, which means if we delete the parent object, the child object will also get deleted with it.

```java
import java.util.*;

class Office {
    public String name;
    public String address;
    
    Office(String name, String address) {
        this.name = name;
        this.address = address;
    }
}

class Company {
    public String name;
    private final List<Office> offices;
    
    Company(String name, List<Office> offices) {
        this.name = name;
        this.offices = offices;
    }
    
    public List<Office> getTotalOfficesOfCompany() {
        return offices;
    }
}

class CompositionExample {
    public static void main(String[] args) {
        Office o1 = new Office("Google India Pvt. Ltd", "Bangalore");
        Office o2 = new Office("Google India Pvt. Ltd", "Gurgaon");
        Office o3 = new Office("Google India Pvt. Ltd", "Hyderabad");
        Office o4 = new Office("Google India Pvt. Ltd", "Mumbai");
        
        List<Office> offices = new ArrayList<>();
        offices.add(o1);
        offices.add(o2);
        offices.add(o3);
        offices.add(o4);
        
        Company company = new Company("Google", offices);
        System.out.println(company.name + " offices:");
        
        for (Office office : company.getTotalOfficesOfCompany()) {
            System.out.println("Name: " + office.name + " Address: " + office.address);
        }
    }
}
```


**Aggregation**: 

Aggregation relationship is also a "has-a" relationship. The only difference between Aggregation and Composition is that in Aggregation, objects are not tightly coupled or don't involve owning. All the objects are independent of each other and can exist even if the parent object gets deleted. Let's understand this by using the following example:

A car comes with a wheel, and if we take off its wheels, the wheels will still exist. But a car without wheels won't be as useful as a car with its wheels, and that's how this relationship existed in the first place for assembling the parts to a bigger construct, which is capable of more things than its parts.

Let's take an example to understand how we can implement the logic for the Aggregation relationship in Java:

```java
public class Address {
    String city, state, country, zip, street;

    public Address(String street, String city, String state, String zip, String country) {
        this.city = city;
        this.state = state;A program under execution is know as process and thread is a basic unit of execution or CPU Utilization.
        this.country = country;
        this.street = street;
        this.zip = zip;
    }
}

public class AggregationExample {
    int empId;
    String empName;
    Address empAddress;

    public AggregationExample(int empId, String empName, Address empAddress) {
        this.empId = empId;
        this.empName = empName;
        this.empAddress = empAddress;
    }

    void display() {
        System.out.println("Employee Id: " + empId);
        System.out.println("Employee Name: " + empName);
        System.out.println("Address: " + empAddress.street + " " + empAddress.city + " " + empAddress.state + " " + empAddress.zip + " " + empAddress.country);
    }

    public static void main(String[] args) {
        Address add1 = new Address("15205 North Kierland Blvd. Suite 100", "Scottsdale", "AZ", "85254", "America");
        Address add2 = new Address("2829 Ala Kalanikaumaka, Kukui'ula Village", "Koloa", "HI", "96756", "America");

        AggregationExample employee1 = new AggregationExample(001, "Lucy", add1);
        AggregationExample employee2 = new AggregationExample(002, "Paul", add2);

        employee1.display();
        employee2.display();
    }
}
```

### Method Signature

```java
class Test {
    public void m1(double d) { }
    public void m2(int i) { }

    public static void main(String ar[]) {
        Test t=new Test();
        t.m1(10.5);
        t.m2(10);
        t.m3(10.5);             // Compile Error
    }
}
```

> Within the same class we can't take 2 methods with the same signature otherwise we will get compile time error.

```java
class Demo {
    public void method1() {}
    public void method1() {}    // Compile error, doesn't allowed
}
```

### Polymorphism

Same name with different forms is the concept of polymorphism.

**Example 1**: We can use same abs() method for int type, long type, float type etc.

1. abs(int)
2. abs(long)
3. abs(float)

![images](images/polymorphism.png)

### Three Pillars of OOP's

1) Inheritance talks about reusability.
2) Polymorphism talks about flexibility.
3) Encapsulation talks about security.

**Beautiful definition of polymorphism**: A boy starts love with the word friendship, but girl ends love with the same word friendship, word is the same but with different attitudes. This concept is nothing but
polymorphism.

![images](images/pillers.jpg)

### Anonymous Class



### Inner Classes

### Exception

An Error is a severe situation generated when the user performs an unexpected operation, while. An Exception is an event that occurs during the program execution and disrupts the normal flow of the program's execution.

### Multithreading

### Collections

### Java Swing

### Generics

### Functional Interfaces


### Stream API

## C++

### Virtual Function

In addition to supporting runtime polymorphism and dynamic dispatch, virtual functions also enhance overall code efficiency and streamline C++ development. They enable objects of multiple derived classes to be treated consistently through a single interface provided by the base class.




### Inheritance

### Polymorphism

## Python

### Python Data Structure

### Python OOP

### Exception