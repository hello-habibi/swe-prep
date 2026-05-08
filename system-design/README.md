# সিস্টেম ডিজাইন


- [সিস্টেম ডিজাইন](#সিস্টেম-ডিজাইন)
  - [System Design Basics: Horizontal vs. Vertical Scaling](#system-design-basics-horizontal-vs-vertical-scaling)
    - [Horizontal Scaling vs Vertical Scaling](#horizontal-scaling-vs-vertical-scaling)
  - [System Design Primer: How to start with distributed systems?](#system-design-primer-how-to-start-with-distributed-systems)
    - [Scaling](#scaling)
    - [Is Relisient](#is-relisient)
    - [Backup](#backup)
    - [Microservices](#microservices)
    - [Distributed Systems](#distributed-systems)
    - [Load Balancer](#load-balancer)
    - [Decoupling](#decoupling)
    - [Logging and Matrics](#logging-and-matrics)
    - [Extensible](#extensible)


## System Design Basics: Horizontal vs. Vertical Scaling

ধরুন আপনার কাছে একটি কম্পিউটার আছে। আর আপনি সেই কম্পিউটারে একটা প্রোগ্রাম লিখলেন। এখন আপনি চাচ্ছেন সবাই যেন এই প্রোগ্রামটি ব্যবহার করতে পারে। কিন্তু এখনতো আপনি সবার কাছে কাছে গিয়ে কম্পিউটার দিতে পারবেন না। তাহলে এখন সমাধান কি??

তাহলে আমরা এখন যেইটা করতে পারি, সেইটা হলো আমরা আমাদের প্রোগ্রামটা **এক্সপোজ** (প্রকাশ) করতে পারি, using some **protocols**, যেইটা **ইন্টারনেট** ব্যবহার করে চলতে পারবে।

> সমাধান হিসেবে - এখানে আমরা একটা API তৈরি করতে পারি। API হলো এপ্লিকেশন প্রোগ্রামিং ইন্টারফেস, যেইটা দুইটা ভিন্ন সিস্টেম অথবা এপ্লিকেশন এর মধ্যে যোগাযোগ করতে সাহায্য করে। API একটা **রিকুয়েস্ট** নেয়, এরপর রিকুয়েস্ট এর উপর বেস করে একটা **রেসপন্স** দেয়।

**API Diagram**:


![images](images/api.png)




এখন আমরা এমন একটা সিস্টেম কল্পনা করবো,




1. এইটা একটা **ডেটাবেজ** এর সাথে কানেক্টেট থাকতে পারে।
2. Configure the **API endpoints** - that people are connected to.
3. যদি কোনো ভাবে সিস্টেম ফেইলিউর হই? যদি পাওয়ার কেটে যায়? অথবা সিস্টেম ক্রাশ করে? তখন আমরা কি করবো? কারণ আমরা তো সিস্টেম বন্ধ রাখতে পারবো না। আমাদের সিস্টেম সব সময় চালু রাখতে হবে, কাস্টমার সার্ভিস এর জন্য। এর জন্য একটা সমাধান হিসেবে আমরা আমরা আমাদের প্রোগ্রাম অথবা এপ্লিকেশন **CLOUD** এ **HOST** করতে পারি।




> **ক্লাউড** হলো set of computers that somebody provides to you for money. **AWS, Google Cloud**




এখন ধরে নিলাম আমরা আমাদের সার্ভিস Cloud এ Host করেছি। এইসব কিছু মেইন্টেইন Cloud Service Provider যারা আছেন তারাই করবেন। যেমনঃ System failure.




আমাদের এখন মূল ফোকাস হবে, **Business Logic**. এখন মনে করি আমাদের সার্ভিসটা অনেক client এ ব্যবহার করছে। আমাদের বর্তমান server(আমাদের মেশিন) এই সবগুলো ব্যবহারকারীর রিকুয়েস্ট হ্যান্ডেল করতে পারছে না, এখন আমরা কি করবো?




- **Solution-I**: আমরা বড় একটা মেশিন কিনতে পারি। যেইটা দ্রুত প্রসেস করতে পারে (Vertical scaling)।
- **Solution-II**: আমরা অনেক গুলো মেশিন কিনতে পারি (সেইম প্রোসেসিং পাওয়ার এর)। Requested are randomly distributed among the multiple machines. (Horizontal scaling)




> Buying more machines or buying bigger machine is called **scalability**.




**Scalability** refers to the ability of an organization (or a system, such as a computer network) to perform well under an increased or expanding workload. A system that scales well will be able to maintain or increase its level of performance even as it is tested by larger and larger operational demands.




এখন সল্যুশন-১ কে আমরা **Vertical** scaling বলবো, এবং সল্যুশন-২ কে আমরা **Horizontal** scaling বলবো।




### Horizontal Scaling vs Vertical Scaling




![images](images/horizontal-vs-vertical-scaling-diagram.png)




<div align="center">




| Horizontal Scaling (More Machines) | Vertical Scaling (More Power) |
| ---------------------------------- | ----------------------------- |
| Requires Load Balancing | Don't need any load balancing |
| It is RESILIENT(স্থিতিস্থাপক, প্রাণবন্ত) | Single point of failure. |
| Network calls(RPC) - Little slower | IPC(Faster) |
| Data Inconsistency is a real issue | Consistent(Same machine) |
| Scales well as USER increases | Hardware limit |
</div>




**Note**: IPC(Interprocess Communication), RPC(Remote Procedure Calls)




এখন উপরের টেবিলে আমরা Horizontal scaling এবং Vertical scaling এর বিষয়ে জানতে পারলাম। এখন প্রশ্ন হলো আমরা কোন পদ্ভতি ব্যবহার করবো?




উত্তর হলো দুইটাই। Horizontal scaling এর ক্ষেত্রে good characteristics গুলো হলো - **Resilient** & **Scales well**, এবং vertical scaling এর ক্ষেত্রে good characteristics গুলো হলো - **Consistent DB** & **IPC - Faster Communication**.




একটা সিস্টেম ডিজাইন এর ক্ষেত্রে আমাদের কিছু কোয়ালিটির কথা মাথায় রাখতে হবে।




1. Is this Resilient?
2. Is this scalable?
3. Is this consistent?




এখন এই সিদ্ধান্ত গুলো আমরা কিভাবে নিবো। এর জন্যেই আমাদের System Design নিয়ে পড়তে হবে। সুবিধা অসুবিধা গুলো এনালাইসিস করার সামার্থ্য থাকতে হবে।




## System Design Primer: How to start with distributed systems?


### Scaling

**Question**: You have a shop. Can you scale?




**Scenario-1**: ধরুন আপনার একটা পিজ্জার 🤤😋 দোকান রয়েছে (ঈশ যদি থাকতো, কেউ যদি আমাকে পিজ্জা খাওয়াতে চান তাহলে এই মেইল এ আমাকে invite করতে পারেন, ([Email Address](mailto:nahidmdh18@gmail.com))। এখন আপনার দোকানে একজন মাত্র শেফ/ বাবুর্চী রয়েছে। এখন একটা বিষয়তো দৃশ্যমান, যে একজন শেফ সব গুলো অর্ডার হ্যান্ডেল করতে পারবে না।




এখন প্রশ্ন হলো, আপনি কিভাবে সব গুলো **Orders** হ্যান্ডেল করবেন?




**Case-I**: Now you are a manager. You can tell your chef to work harder, and you pay more for hard work. Put you more money, he/she give you more output🫠!!




**So what do we want to say??**


### Is Relisient

- Optimized process & increase throughput with the same resource. In technical terms it calls **vertical scaling**.
- Preparing beforehand, at non-peak hours.




এখন আপাদও আমাদের সিস্টেমটির ইনিশিয়াল সেটআপ হয়ে গেছে, এখন আমাদের সিস্টেমটা **Resilient** বানাতে হবে। আবারো মনে করিয়ে দিচ্ছি **Resilient** বিষয়টা কি, Resilient হলো, আপনার সিস্টেম ফেইলিউর হলে আপনার ব্যাকআপ প্ল্যান কি? আপনার সিস্টেম কত দ্রুত recover করতে পারে? `Recovers from failure quickly`.


### Backup

এখন, ধরুন আপনার শেফ suddently অসুস্থ হয়ে পড়লো, এখন কিন্তু আপনরা ব্যবসা একটা সমস্যার মধ্যে পড়ে গেলো, কারণ আপনি সেইদিন কোনো ব্যবসা করতে পারছেন না অথবা পারবেন না। This person of chef is a **Single Point of Failure!**


তাহলে আমরা এখন কি করতে পারি, আমরা একটা backup chef hire করতে পারি শুধু মাত্র ওইদিনের জন্য, এবং আমরা ওইদিনের জন্য ওকে পে করবো।


তাহলে আমরা একটা পয়েন্ট পেলাম,


- Keep backups and avoid single points failure. In computer systems, it is something like master-slave architecture. Here master is the main chef and slave is the **backup** chef.


![images](images/master-slave%20architecture.png)


### Microservices

এখন আমরা আমাদের business বানানোর জন্য আরো chef নিয়োগ দিতে পারি। যেমনঃ আমরা ১০ জন পার্মানেন্ট ও ৫ জন ব্যাকআপ chef নিয়োগ দিতে পারি। এখন,


- Hiring more chef's (or resources) is called horizontal scaling.


এখন ধরুন আমাদের পিজ্জা শপ এ মোট ১০ জন শেফ রয়েছে। এদের মধ্যে ৭ জন ভালো পিজ্জা বানাতে পারে, এবং ৩ জন ভালো রুটি বানাতে পারে। তো এখন আমরা কিভাবে আমাদের শপ কে সাজাতে পারি? আমরা চাইলে বিভিন্ন টিম এ ভাগ করে দিতে পারি।


যেমনঃ ২ টা পিজ্জা টিম এবং একটা রুটি বানানোর টিম বানাতে পারি।


এক্ষেত্রে আমাদের সুবিধা কি কি হলো, আমরা আমাদের টিম কে ডিস্ট্রিবিউট করে দিলাম, এর সাথে সাথে আমরা আমাদের অর্ডার গুলো কেউ ডিস্ট্রিবিউট করে দিতে পারলাম। একেকটা টিম শুধু মাত্র অই কাজের স্পেশাল স্কিল্ড পার্সন গুলো কাজ করবে। এর ফলে আমাদের সিস্টেমটা আরো scalable হলো। এই কনসেপ্টাকে বলা হয় **Microservices**।


### Distributed Systems

এখন আমরা কিছু সিনারিয়ো চিন্তা করি, ধরুন আপনার পিজ্জা শপটা যেখানে আছে, সেই এরিয়ায় **blackout** (a complete interruption of power) হয়ে গেলো, আপনার ওই পিজ্জা শপটার লাইসেন্স ক্যান্সেল হয়ে গেলো? আপনি কি ওই দিন গুলো আপনরা ব্যবসা বন্ধ রাখবেন?


তাহলে আমরা সমাধান হিসেবে কি করতে পারি? আমরা একটা সেপারেট শফ নিতে পারি, in different place. Which can also deliver pizza's. হতে পারে পিজ্জা ডেলিভারি পেতে/হতে কিছুটা এক্সটা সময় লাগতে পারে। ওখানে আরো ছোট ছোট সমস্যা থাকতে পারে, but still, at least you have backups.


তাহলে আমরা এখন যেইটা করতে যাচ্ছি, এইটা কিন্তু অনেক বড় একটা পদক্ষেপ, আমাদের দুইটা আলাদা আলাদা দোকান, যেই গুলো কিনা, ভিন্ন জায়গায় আছে, এদের মাঝে একটা communication চালু করতে হবে।


এখানে আমাদের রাউটিং করতে হবে, পিজ্জা রিকুয়েস্ট কোন দোকান এ যাবে? তারা অর্ডারটা নিতে পারবে কিনা?? আমরা এতক্ষণ যেই বিষয়টা নিয়ে আলোচনা করলাম, এইটাকে বলে **Distributed Systems**. এখানে আরেকটা বিষয় মাথায় রাখতে হবে যে, অর্ডার গুলো যেই শফ এর কাছাকাছি হবে, অর্ডারটা অন্য কোন সমস্যা না থাকলে সেখানে প্লেস হবে। **Locally Handle**


এখন আমরা উদাহরন হিসেবে যদি **large scale distributed system (Facebook)** কে চিন্তা করি!! আমরা এখানে সারা বিশ্ব থেকেই রিকুয়েস্ট পাবো? এখন আমরা যদি **quick response** পেতে চাই তাহলে আমাদের কতগুলো লোকাল সার্ভার স্থাপন করতে হবে বিশ্বজুড়ে।


তাহলে আমরা এইটা বুঝতে পারলাম যে, distributed system, আমাদের দ্রুত সার্ভিস প্রোভাইড করতে সক্ষম, এবং more **fault tolerance**. একটা যায়গায় সমস্যা হলে ব্যাকআপ সিস্টেম হিসেবে কাজ করবে।

### Load Balancer

এখন আমরা আমাদের পিজ্জা দোকানকে নিয়ে ভাবি, ধরে নেই আমাদের পিজ্জা দোকান এখন নিজের মডেল অনুসারে সার্ভিস প্রোভাইড করছে।


![images](images/Pizza%20Shop.jpeg)


উপরের ডায়াগ্রামটি দেখলেই আমরা বুঝতে পারি যে, **Customer Request** টা কোন দোকানে রাউটিং করা হবে!! এই যে ডিসিশন এর কাজটি যে করেছে, তাকে বলা হয় **Load Balancer**


তাহলে এখন পর্যন্ত আমাদের পিজ্জা দোকানটি,


- Scalable
- Fault tolerance
- Extensibility


### Decoupling

এখন মনে করি, আমাদের পিজ্জা সিস্টেমটি, পিজ্জা শপ-১ don't care এবাউট পিজ্জা ডেলিভারি এজেন্ট, এদের মধ্যে কমন কিছু নেই। ডেলিভারি এজেন্ট responsible for deliver the goods. Same for পিজ্জা শপ-২। এখানে আমরা যেইটা দেখতে পাচ্ছি সেইটা হলো some sort of separation of responsibilities, instead of having the same managers managing the pizza shop and the delivery agents. We want to separate that out. It's called **decoupling** the system.


![images](images/Pizza%20Shop%20-%20De%20coupling.png)


### Logging and Matrics

এখন এমন হতে পারে যে, কিছু সমস্যার কারণে পিজ্জা বানাতে সময় বেশি লাগতে পারে, ডেলিভারি দিতে কিছু এক্সট্রা সময় বেশি লাগতে পারে, অথবা অন্য কোন ইভেন্ট। তাহলে এক্ষেত্রে আমরা কি করতে পারি আমার আমাদের প্রতিটা ডেটা লগ হিসেবে রাখতে পারি।


<div align="center">
<h3>Pizza Delivery Log</h3>
</div>


<div align="center">


| Shop | Delivery Agent | Time Taken | Problem Encountered |
|----------------|----------------|------------|-------------------------|
| Shop-01 | Agent-01 | 30 minutes | No issues reported |
| Shop-02 | Agent-02 | 40 minutes | Customer not available |
| Shop-01 | Agent-01 | 25 minutes | No issues reported |
| Shop-02 | Agent-03 | 35 minutes | No issues reported |
| Shop-02 | Agent-02 | 45 minutes | Late delivery |


</div>




আমরা চাইলে এখন এই ডেটার উপর নিচের অপারেশন গুলো চালাতে পারি।


- Analytics
- Auditing
- Reporting
- Machine Learning


পুরো বিষয়টি - **Logging and Matrics** নামে আমরা বলতে পারি। 

### Extensible

এখন আমরা পুরো সিস্টেমটিকে Decoupling কেনো করেছি?? এর কারণ হিসেবে আমরা বলতে পারি, এর ফলে আমরা আমাদের সিস্টেমটিকে **Extensible** করতে পারি। 

এখন পর্যন্ত পুরো যে বিষয়টা নিয়ে আমরা আলোচনা করলাম, এইটাকে বলে হাইলেভেল ডিজাইন। আমরা এর পরের সেকশন থেকে লো লেভেল ডিজাইন নিয়ে আলোচনা করাবো। 

<div align="center">

![images](https://media3.giphy.com/media/jTl1jRlJbAJUPjAhXe/giphy.gif?cid=ecf05e479db8aj1ujtams951loos9f0bzwkqxa608a4a4ox5&ep=v1_gifs_search&rid=giphy.gif&ct=g)

</div>