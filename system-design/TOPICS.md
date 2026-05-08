# Topics of System Design

1. What is System Design
2. SQL vs NoSQL
   1. Definition & Comparison
   2. কখন কোনটা ব্যবহার করবো? 
   3. Scaling
      1. Horizontal(NoSQL) & Vertical(SQL)
   4. Transaction & Acid Property
      1. SQL fully support ACID property. (Best for Banking & ATM S/W)
      2. NoSQL doesn't fully support ACID property.
   5. Database Performance
      1. Database Indexing
      2. Query Optimization (Write optimize Query)
      3. Database sharding
      4. Connection pool
      5. Hardware & Infrastructure  
3. Client-Server Architecture
4. Reliability
   1. Fault
      1. Hardware Fault
      2. Software Fault (Perform testing to solve)
      3. Human Fault (Wrong configuration - Testing)
   2. High Availability (Use multiple server)
   3. Fault tolerant
   4. Downtime
   5. The x-9 Structures of availability
   6. Single point of failure
   7. How to prevent single point of failure - 
5. Performance matrix
   1. Throughput(একটি নির্দিষ্ট সময়ের ভিত্তিতে কোনো সিস্টেম যতটুকু কাজ সম্পাদন করতে পারে সেটি হচ্ছে Throughput। যেমন, প্রতি ১০ সেকেন্ড এ সিস্টেম যদি ৫০ টি API request সম্পন্ন করতে পারে তাহলে তার Throughput হবে ৫০/১০ = ৫।)
   2. Time to first Byte
   3. Latency
   4. Response time (Server process time + latency)
   5. Error rate
6. 