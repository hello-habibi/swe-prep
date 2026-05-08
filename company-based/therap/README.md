# Therap BD 

- [Therap BD](#therap-bd)
  - [Data Structures and Algorithms](#data-structures-and-algorithms)
    - [Difference between Stack \& Queue](#difference-between-stack--queue)
  - [Object Oriented Programming](#object-oriented-programming)
    - [Difference between `abstract` class and `interface` in Java](#difference-between-abstract-class-and-interface-in-java)
  - [Database Design \& Query](#database-design--query)
  - [Software Development Life Cycle](#software-development-life-cycle)
  - [Operating System](#operating-system)
  - [Computer Networking](#computer-networking)


## Data Structures and Algorithms

### Difference between Stack & Queue

| Characteristic          | Stack                     | Queue                     |
|------------------------|---------------------------|---------------------------|
| Order of Processing    | Last-In-First-Out (LIFO)  | First-In-First-Out (FIFO) |
| Insertion and Removal  | Top of the stack          | Rear and Front of the queue |
| Use Cases              | Backtracking, undo, function call management | Task scheduling, breadth-first traversal |
| Operations             | Push, Pop, Peek            | Enqueue, Dequeue, Peek     |
| Data Structure         | Typically arrays or linked lists | Arrays, linked lists, and variations like priority queues |
| Real-world Analogy     | Stack of plates           | Queue at a ticket counter |


## Object Oriented Programming

**class**: class কি? class is nothing but produce is new data type. class is the blueprint of an object. A class contains both data(attributes) and methods(behavior of that object). এখন class এর ভিতরে data and method কিভাবে থাকে? 
সেখানে তারা encapsulated আকারে থাকে। 

**encapsulation**: encapsulation both data and method কে binding করে একটা class এর মধ্যে রাখে। এখন encapsulation কি প্রোভাইড করে?? encapsulation মূলত security provide করে। 

```java
class Animal {
    int age;
    String name;

    // ......

    void barking() {
        // write your logic or code here...
    }

    void eating() {
        // write your logic or code here...
    }
}
```

এখন একটা class এর ভিতরে varible কে instance variable বলা হয়। প্রশ্ন হলো instance variable কেনো বলা হয়?

**instance variable**: Variables defined within a class are called instance variables because each instance of the
class (that is, each object of the class) contains its own copy of these variables.

**Notice** that the general form of a class does not specify a main( ) method.

**declaring object**: এখন আমরা object কিভাবে declare করবো? 

```java
    Animal animal; // declare reference to object
```

এখন `animal` এইটা কি? এইটা জাস্ট একটা variable. যেইটা কিনা `Animal` class এর একটা অবজেক্ট কে রেফার করতে পারে। তাহলে আমরা এখন অবজেক্ট কিভাবে create করবো? 

```java
animal = new Animal(); // allocate a Animal object
```

**new**: The new operator **dynamically** allocates (that is, allocates at **run time**) memory for an object
and returns a reference to it. This reference is, more or less, the **address** in memory of the object
allocated by new. This reference is then stored in the variable.

```java
package classobjects;

public class Animal {
    String name;

    void show() {
        System.out.println(name);
    }

    public static void main(String[] args) {
        Animal animal;
        // System.out.println(animal); // java: variable animal might not have been initialized

        animal = new Animal();
        System.out.println(animal); // classobjects.Animal@4517d9a3
        System.out.println(animal.getClass().getName()); // classobjects.Animal

        animal = null;              // dereference the animal object
        System.out.println(animal); // null
    }
}
```

**class vs object**: Let’s once again review the distinction between a class and an object. A class creates a
new data type that can be used to create objects. That is, a class creates a logical framework
that defines the relationship between its members. When you declare an object of a class, you
are creating an instance of that class. Thus, a class is a logical construct. An object has physical
reality. (That is, an object occupies space in memory.) It is important to keep this distinction
clearly in mind.

### Difference between `abstract` class and `interface` in Java


| Feature                        | Abstract Class                 | Interface                     |
|--------------------------------|--------------------------------|-------------------------------|
| Definition                      | A class can be declared as abstract using the `abstract` keyword. | An interface is defined using the `interface` keyword.         |
| Constructor                    | Can have constructors.        | Cannot have constructors.       |
| Fields                         | Can have instance variables with any access modifiers. | Can only have constants (public, static, final fields). |
| Default Methods (Java 8+)      | Cannot provide default method implementations. | Can provide default method implementations using the `default` keyword. |
| Static Methods (Java 8+)       | Can have static methods.      | Can have static methods with implementations. |
| Multiple Inheritance           | Supports single inheritance, meaning a class can extend only one abstract class. | Supports multiple inheritance, meaning a class can implement multiple interfaces. |
| Extending from other Classes   | Can extend a regular class (concrete class) or another abstract class. | Cannot extend a class, whether it's abstract or concrete. |
| Implementing from other Classes| Can implement interfaces.      | Cannot implement classes.      |
| Purpose                        | Typically used when you want to provide a common base class with some shared behavior. | Used to define a contract that multiple unrelated classes can adhere to. |
| Access Modifiers                | Can have various access modifiers for methods (public, protected, private, default). | All methods are implicitly public (Java 8+ allows `private` and `default` methods). |
| Inheritance with Constructors   | Subclasses must call super() to invoke the constructor of the abstract class. | Implementing classes don't inherit constructors. |
| Extending Abstract Classes      | Subclasses extend the abstract class and inherit fields and methods. | Implementing classes must provide implementations for all interface methods. |


## Database Design & Query

## Software Development Life Cycle

## Operating System

## Computer Networking


| Feature                | Tree                                   | Graph                                  |
|------------------------|----------------------------------------|----------------------------------------|
| **Definition**         | A hierarchical data structure with a single root and a set of nodes where each node has a parent-child relationship. | A collection of nodes (vertices) and edges connecting pairs of nodes. Nodes may have any relationships, and cycles are allowed. |
| **Root**               | One designated node at the top (root) with no parent. | Not applicable; graphs may not have a single starting point. |
| **Edges**              | Directed or undirected edges connecting nodes. | Directed or undirected edges representing relationships between nodes. |
| **Cycles**             | No cycles allowed.                    | Cycles are allowed.                     |
| **Connectivity**       | Nodes are connected in a hierarchical manner. | Connectivity patterns can vary widely, allowing for complex relationships. |
| **Usage**              | Commonly used for hierarchical relationships, file systems, and representing hierarchical data. | Used to model a wide range of relationships, including social networks, transportation systems, and dependencies between elements. |
| **Examples**           | Family tree, organizational hierarchy. | Social network, transportation network. |
| **Traversal Order**    | Typically traversed in a specific order, such as pre-order, in-order, or post-order. | Traversal order depends on the algorithm used; common methods include depth-first or breadth-first. |
| **Implementation**     | Can be implemented using arrays, linked lists, or specialized structures like AVL or Red-Black trees. | Implemented using adjacency lists, adjacency matrices, or specialized structures like hash graphs or adjacency sets. |
| **Example in Code**    | Example in C++:                       | Example in Python using NetworkX:      |
| ```cpp                | ```python                             |
| struct TreeNode {      | import networkx as nx                 |
|     int val;           | G = nx.Graph()                        |
|     TreeNode *left;    | G.add_edges_from([(1, 2), (2, 3)])    |
|     TreeNode *right;   | ```                                    |
| };                     |                                        |
| ```                    |                                        |
