# System Design

## Server-side load balancer

All backend server instances are registered with a central load balancer. A client requests this load balancer which then routes the request to one of the server instances using various algorithms like round-robin. AWS ELB(Elastic Load Balancing) is a prime example of server-side load-balancing that registers multiple EC2 instances launched in its auto-scaling group and then routes the client requests to one of the EC2 instances.

**Advantages of server-side load balancing**:

- Simple client configuration: only need to know the load-balancer address.
- Clients can be untrusted: all traffic goes through the load-balancer where it can be looked at. Clients are not aware of the backend servers.

## Vertical Scaling and Horizontal Scaling

**Vertical Scaling (Scale-Up)**:

Vertical scaling involves adding more resources to a single server or machine to improve its performance and capacity.
This typically means increasing the CPU, RAM, storage, or other resources of a single server.
It's often limited by the physical constraints of the hardware and can become expensive as you reach the upper limits of a single machine's capabilities.
Vertical scaling is commonly used in traditional relational database systems (SQL databases) to handle increased workloads by upgrading the server hardware.

**Horizontal Scaling (Scale-Out):**

Horizontal scaling involves adding more machines or nodes to a system to distribute the load and improve performance.
In this approach, multiple machines work together in parallel to handle the load.
It is more cost-effective and scalable as it allows you to add more servers or nodes as needed, making it suitable for handling larger workloads.
Horizontal scaling is often used in NoSQL databases, distributed systems, and web applications, where the demand for resources can vary and is often unpredictable.