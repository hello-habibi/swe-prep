# API - Application Programming Interface

- [API - Application Programming Interface](#api---application-programming-interface)
  - [Introduction to API](#introduction-to-api)
  - [What is a REST API](#what-is-a-rest-api)
    - [Characteristics of REST](#characteristics-of-rest)
  - [What is a Microservice](#what-is-a-microservice)

## Introduction to API

- https://youtu.be/XGa4onZP66Q
- https://youtu.be/s7wmiS2mSXY
- https://youtu.be/bxuYDT-BWaI
- https://youtu.be/ZveW4_ZJtVY

- API stand for Application Programming Interface. You can think API is just a messenger, you can call messenger for an request, the messenger take that request and pass to the service provider and based on the request service provider gives you a response. Example: `Hotel waiter`

- Using API two software can communicate between them.
- You can think API is a gateway. 

**A** stands for Application(Any software that has a specific purpose).

**I** stands for Interface - contract between two application or protocols that dictates how two application talk to each other using request and response.

So put together an **API** is simply a way for different systems or applications to communicate between each other.

```
        Call    ----------> Request  --------> Service provider --> Return Response to client (who call)
```

```                  
                    GET/weather/bd http/w
    BD Weather API  ----------------------> Weather.com API --------------------> Global Weather Data
                    HTTP/2 200 OK
                    Json Response { ...., ... ,....}       <---------------------                        

```

## What is a REST API

Representational State Transfer is an architectural style that define a set of constraints to be used to creating a web services. REST API is way to accessing web services in a simple and flexible way.

It is used to give or fetch some information from a web service. All communication done via REST API uses only HTTP request.

Some HTTP Methods,

    API(https://www.geeksforgeeks.org/api/students) 

    - GET: Used for read information from server. `GET:/api/students`. For success return 200(OK), 404(Not found) or 400(Bad request).

    - POST: Used for create new resources. `POST:/api/students/{“name”:”Raj”}`. On successful creation return 201(Successfully create) status code.

    - PUT/PATCH: It is used to update the resources. Put can also  be used for create resources. But the resources id is chosen by the client instead of server. `PUT:/api/students/1/{"name": "Raj"}`. On success 200 (successful update), 201(Successful creation)

    - DELETE: `DELETE:/api/students/1`. Request for deleting data on ID=1


- API Gateway - https://youtu.be/1vjOv_f9L8I 


### Characteristics of REST

REST (Representational State Transfer) is an architectural style for designing networked applications and services. It is not a standard but a set of principles and constraints. The characteristics of a RESTful API, which adheres to the REST architectural style, include:

1. **Statelessness**: Each request from a client to the server must contain all the information needed to understand and process the request. The server should not store any client state. This simplifies both the client and server and allows for easy scalability.

2. **Client-Server Architecture**: REST separates the client from the server, allowing them to evolve independently. Clients are responsible for the user interface, while servers are responsible for processing requests and managing resources.

3. **Uniform Interface**: RESTful APIs have a uniform and consistent interface that is easy to understand and use. The key principles of a uniform interface include:
   - **Resource-Based**: Resources are identified by URIs, and they are manipulated using a fixed set of standard methods (e.g., GET, POST, PUT, DELETE).
   - **Representation**: Resources can have multiple representations (e.g., XML, JSON) that the client can choose from based on its needs.
   - **Stateless Communication**: Each request from the client to the server must contain all necessary information for the request. The server does not store any client state.
   - **Self-Descriptive Messages**: Responses from the server should include metadata that describes the message's format and how it can be processed.
   - **Hypermedia as the Engine of Application State (HATEOAS)**: The API should provide links (e.g., URLs) in responses that allow clients to discover and navigate to other resources.

4. **Resource-Based**: In REST, everything is a resource (e.g., data entities) that can be identified by a unique URI. Resources can be manipulated using standard HTTP methods.

5. **Representation**: Resources can have multiple representations, such as XML, JSON, or HTML. Clients can choose the representation that best suits their needs.

6. **HTTP Methods**: RESTful APIs use standard HTTP methods to perform actions on resources:
   - GET: Retrieve resource information.
   - POST: Create a new resource.
   - PUT: Update an existing resource or create it if it doesn't exist.
   - DELETE: Remove a resource.
   - PATCH: Make partial updates to a resource.
   - OPTIONS: Retrieve information about the communication options for the resource.
   - HEAD: Retrieve resource headers without the actual content.

7. **Stateless Communication**: Each request from the client to the server should contain all the information needed to understand and process the request. The server should not store client state between requests.

8. **Self-Descriptive Messages**: Responses from the server should include metadata (e.g., Content-Type, Content-Length) that describes the format of the message and how it can be processed.

9. **HATEOAS (Hypermedia as the Engine of Application State)**: In HATEOAS, clients interact with the API by following links provided in the responses. This allows the API to evolve without breaking clients since clients dynamically discover available actions.

10. **Layered System**: REST allows for a layered system architecture where components can interact through a well-defined interface. This separation of concerns promotes scalability and ease of maintenance.

11. **Caching**: Responses from the server can be explicitly marked as cacheable or non-cacheable. Caching helps reduce the load on the server and improve response times for clients.

12. **Idempotent Operations**: Some HTTP methods (e.g., GET, PUT, DELETE) are idempotent, meaning that performing the operation multiple times has the same effect as performing it once.

13. **Security**: REST APIs should implement appropriate security mechanisms, such as authentication and authorization, to protect resources and ensure the privacy and integrity of data.

These characteristics of RESTful APIs contribute to their simplicity, scalability, and flexibility, making them a popular choice for designing web services and distributed systems.

## What is a Microservice

