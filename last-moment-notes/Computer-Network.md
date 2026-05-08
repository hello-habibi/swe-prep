# Computer Network for Placement 

- [Computer Network for Placement](#computer-network-for-placement)
  - [OSI](#osi)
  - [TCP/IP](#tcpip)
  - [OSI vs TCP](#osi-vs-tcp)
  - [Protocols Cheat](#protocols-cheat)
  - [Cheat](#cheat)
    - [Define network](#define-network)
    - [Define bandwidth, node and link ?](#define-bandwidth-node-and-link-)
    - [Explain TCP model ..](#explain-tcp-model-)
    - [Significance of Data Link Layer](#significance-of-data-link-layer)
    - [Define gateway, difference between gateway and router ..](#define-gateway-difference-between-gateway-and-router-)
    - [What does PING Command Do?](#what-does-ping-command-do)
    - [DNS, DNS Forwarder, NIC](#dns-dns-forwarder-nic)
    - [What is MAC address ?](#what-is-mac-address-)
    - [What is IP address, private IP address, public IP address, APIPA ?](#what-is-ip-address-private-ip-address-public-ip-address-apipa-)
    - [Difference Between IPv4 and IPv6?](#difference-between-ipv4-and-ipv6)
    - [What is subnet ?](#what-is-subnet-)
    - [Firewalls](#firewalls)
    - [Different type of delays](#different-type-of-delays)
    - [3 way handshaking](#3-way-handshaking)
    - [What is HTTP and HTTPS protocol ?](#what-is-http-and-https-protocol-)
    - [What is SMTP protocol?](#what-is-smtp-protocol)
    - [TCP vs UDP Protocol](#tcp-vs-udp-protocol)
    - [What happens when you enter “google.com” (very very famous question)](#what-happens-when-you-enter-googlecom-very-very-famous-question)
    - [Hub, Switch, Repeaters, Bridges](#hub-switch-repeaters-bridges)
    - [VPN](#vpn)
    - [LAN](#lan)


## OSI

## TCP/IP

## OSI vs TCP

## Protocols Cheat


## Cheat

### Define network 

A network is a set of devices that are connected with a physical media link. In
a network, two or more nodes are connected by a physical link or two or more networks are connected by one or more nodes. 

A network is a collection of devices connected to each other to allow the sharing of data.

### Define bandwidth, node and link ?

**Bandwidth is the data transfer capacity** of a computer network in bits per second (Bps). The term may also be used colloquially to indicate a person’s capacity for tasks or deep thoughts at a point in time.

A network is a connection setup of two or more computers directly connected by some physical mediums like optical fibre or coaxial cable. This **physical medium of connection is known as a link**, and **the computers that it is connected to are known as nodes**.

### Explain TCP model .. 

It is a compressed version of the OSI model with only 4 layers. It was developed by the US Department of Defence (DoD) in the 1860s. The name of this model is based on 2 standard protocols used i.e. TCP (Transmission Control Protocol) and IP (Internet Protocol).

1. **Network Access/Link layer** : Decides which links such as serial lines or classic Ethernet must be used
to meet the needs of the connectionless internet layer. Ex – Sonet, Ethernet
2. **Internet** : The internet layer is the most important layer which holds the whole
architecture together. It delivers the IP packets where they are supposed to be
delivered. Ex – IP, ICMP.
3. **Transport** : Its functionality is almost the same as the OSI transport layer. It
enables peer entities on the network to carry on a conversation. Ex – TCP, UDP
(User Datagram Protocol)
4. **Application** : It contains all the higher-level protocols. Ex – HTTP, SMTP, RTP,
DNS

### Significance of Data Link Layer

- It is used for transferring the data from one node to another node.
- It receives the data from the network layer and converts the data into data frames and then attaches the physical address to these frames which are sent to the physical layer.
- It enables the error-free transfer of data from one node to another node.

**Functions of Data-link layer**:

- **Frame synchronisation**: Data-link layer converts the data into frames, and it ensures that the destination must recognize the starting and ending of each frame.
- **Flow control**: Data-link layer controls the data flow within the network.
- **Error control**: It detects and corrects the error occurred during the transmission from source to destination.
- **Addressing:** Data-link layers attach the physical address with the data frames so that the individual machines can be easily identified.
- **Link management**: Data-link layer manages the initiation, maintenance and termination of the link between the source and destination for the effective exchange of data.


### Define gateway, difference between gateway and router .. 

A node that is connected to two or more networks is commonly known as a gateway. It is also known as a router. It is used to forward messages from one network to another. Both the gateway and router regulate the traffic in the network. Differences between gateway and router: A router sends the data between two similar networks while gateway sends the data between two dissimilar networks.

### What does PING Command Do?

The “ping” is a utility program that allows you to check the connectivity between the network devices. You can ping devices using its IP address or name.

### DNS, DNS Forwarder, NIC

**DNS**: 

- DNS is an internet which maps the domain names to their associated IP addresses.
- Without DNS, users must know the IP address of the web page that you wanted to access.


**NIC** stands for Network Interface Card. It is a peripheral card attached to the PC to connect to a network. Every NIC has its own MAC address that identifies the PC on the network. It provides a wireless connection to a local area network. NICs were mainly used in desktop computers.

### What is MAC address ? 

A media access control address (MAC address) is a unique identifier assigned to a network interface controller (NIC) for use as a network address in communications within a network segment.

An example of a MAC address is: 00-B0-D0-63-C2-26. Note: Many devices have multiple MAC addresses, so consider your device and whether you'll be connecting via an ethernet cable (wired) or over a wi-fi network (wireless) before selecting yours.

### What is IP address, private IP address, public IP address, APIPA ? 

An IP address is a unique address that identifies a device on the internet or a local network. IP stands for “Internet Protocol,” which is the set of rules governing the format of data sent via the internet or local network.

Private IP Address – There are three ranges of IP addresses that have been reserved
for IP addresses. They are not valid for use on the internet. If you want to access the
internet on these private IPs, you must use a proxy server or NAT server.

Public IP Address – A public IP address is an address taken by the Internet Service
Provider which facilitates communication on the internet.

APIPA stands for Automatic Private IP Addressing (APIPA). It is a feature or characteristic in operating systems (eg. Windows) which enables computers to self-configure an IP address and subnet mask automatically when their DHCP(Dynamic Host Configuration Protocol:A DHCP Server is a network server that automatically provides and assigns IP addresses, default gateways and other network parameters to client devices. It relies on the standard protocol known as Dynamic Host Configuration Protocol) server isn’t reachable

### Difference Between IPv4 and IPv6? 

![images](images/ipv4v6.jpeg)

### What is subnet ? 

A subnet is a network inside a network achieved by the process called subnetting which helps divide a network into subnets. It is used for getting a higher routing efficiency and enhances the security of the network. It reduces the time to extract the host address from the routing table.

### Firewalls 

The firewall is a network security system that is used to monitor the incoming
and outgoing traffic and blocks the same based on the firewall security policies. It acts as a wall between the internet (public network) and the networking devices (a private network). It is either a hardware device, software program, or a combination of both. It adds a layer of security to the network.

### Different type of delays 

The delays, here, means the time for which the processing of a particular packet takes place.

We have the following types of delays in computer networks:

- Transmission Delay
- Propagation delay
- Queueing delay
- Processing delay

### 3 way handshaking 

Three-Way HandShake or a TCP 3-way handshake is a process which is used in a TCP/IP network to make a connection between the server and client. It is a three-step process that requires both the client and server to exchange synchronization and acknowledgment packets before the real data communication process starts.

Three-way handshake process is designed in such a way that both ends help you to initiate, negotiate, and separate TCP socket connections at the same time. It allows you to transfer multiple TCP socket connections in both directions at the same time.

![images](images/handshake.jpg)

### What is HTTP and HTTPS protocol ? 

HTTP is the HyperText Transfer Protocol which defines the set of rules and standards on how the information can be transmitted on the World Wide Web (WWW). It helps the web browsers and web servers for communication. It is a ‘stateless protocol’ where each command is independent with respect to the previous command. HTTP is an application layer protocol built upon the TCP. It uses port **80** by default. HTTPS is the HyperText Transfer Protocol Secure or Secure HTTP. It is an advanced and a secured version of HTTP. On top of HTTP, `SSL/TLS` protocol is used to provide security. It enables secure transactions by encrypting the communication and also helps identify network servers securely. It uses port 443 by default.

### What is SMTP protocol?

> POP3 and IMAP - https://youtu.be/SBaARws0hy4

- **SMTP**: Simple Mail Transfer Protocol - Send Mail - port(25)
- **POP3**: Post Office Protocol V3 (No Synchronization) - Receive Mail - port(110(default), 995(SSL))
- **IMAP**: Internet Message Access Protocol - Synchronized - Receive mail - port(143(default), 993(SSL))

**SSL**: Secure Socket Layer

> TCP(default) or UDP protocol is used.

SMTP is the Simple Mail Transfer Protocol. SMTP sets the rule for communication between servers. This set of rules helps the software to transmit emails over the internet. It supports both End-to-End and Store-and-Forward methods. It is in always-listening mode on port 25.

### TCP vs UDP Protocol

TCP is a connection-oriented protocol, whereas UDP is a connection-less protocol. A key difference between TCP and UDP is speed, as TCP is comparatively slower than UDP. Overall, UDP is a much faster, simpler, and
efficient protocol, however, retransmission of lost data packets is only possible with TCP.

TCP provides extensive error checking mechanisms. It is because it **provides flow control and acknowledgment** of data. UDP has only the basic error checking mechanism using **checksums**.

![images](images/bitmap2.webp)

### What happens when you enter “google.com” (very very famous question) 

- Check the browser cache first if the content is fresh and present in the cache display the same.
- If not, the browser checks if the IP of the URL is present in the cache (browser and OS) if not then requests the OS to do a DNS lookup using UDP to get the corresponding IP address of the URL from the DNS server to establish a new TCP connection.
- A new TCP connection is set between the browser and the server using three-way handshaking.
- An HTTP request is sent to the server using the TCP connection.
- The web servers running on the Servers handle the incoming HTTP request and send the HTTP response.
- The browser processes the HTTP response sent by the server and may close the TCP connection or reuse the same for future requests.
- If the response data is cacheable then browsers cache the same.
- Browser decodes the response and renders the content.

![images](./images/search-google.avif)

### Hub, Switch, Repeaters, Bridges

**Repeater**: Work in physical layer. Regenerate the strength of signal. (Repeater(x = x) is not amplifier(x = 2x)). 

- 2 port repeater   
- Signal forwarding
- No filtering - just forward the signal (সিগনাল কে পাঠাবে কিনা সিদ্ধান্ত নিতে পারে না)
- No buffer to store signal
- Collision domain maximum(n - no. of ports)

**Hub**: Hub is a networking device which is used to transmit the signal to each port
(except one port) to respond from which the signal was received. Hub is operated on a Physical layer. In this packet filtering is not available. It is of two types: Active Hub, Passive Hub.

- Hub is a multi-port repeater. 
- Contains extra functionality above on repeater. (Check connection is okay or not - LED Blink for each)
- Forwarding...
- **No filter**...(Pure hardware - no decision taking mechanism)
- Collision domain maximum.

**Active hubs** repeat and strengthen incoming transmissions. They are also sometimes referred to as repeaters. **Passive hubs** simply serve as a point of connectivity, without any additional capabilities.

> Both Hub and Repeater work in Physical layer & both component is just a pure hardware, no software.

**Bridge**: Connect two different LANs or networks. Bridge has interface, using interface bridge connect each network. Bridge has two interface called `p1` and `p2` interfaces. Bridge are two types. Static and Dynamic or transparent.

- Layer - 2 Devices
- Work in both **Physical and Data link layer**
- Connect two different LAN's
- Forwarding...
- Filter ... **YES** (Using MAC address)
- Collision domain ... **NO** (Store and forward)
- Create spanning tree to ignore loop. 

```
        pc1, pc2, .... pcn --> port1 [bridges(filtering, storage, forward)] port2 <---- pc1, pc2, ... pcn 

        Use [Src(MAC), Dest(MAC)] to forward and filtering signals.

        port is known as interface in bridges.

        Network1 --- [HUB] --- por1 [Bridges] port2 ---- [HUB] ----- Network2
```

**Switch**: Switch is a network device which is used to enable the connection
establishment and connection termination on the basis of need. Switch is operated on the Data link layer. In this packet filtering is available. It is a type of full duplex
transmission mode and it is also called an efficient bridge

- Layered-2 device
- Multi-port bridge
- Full duplex link 
- Collision domain (zero)
- Traffic is minimal. (Using MAC address)
- Packet filtering is available.

### VPN

**VPN (Virtual Private Network)**: VPN or the Virtual Private Network is a private WAN
(Wide Area Network) built on the internet. It allows the creation of a secured tunnel
(protected network) between different networks using the internet (public network). By using the VPN, a client can connect to the organization's network remotely.

**Advantages of VPN**

1. VPN is used to connect offices in different geographical locations remotely and is
cheaper when compared to WAN connections.
2. VPN is used for secure transactions and confidential data transfer between
multiple offices located in different geographical locations.
3. VPN keeps an organization’s information secured against any potential threats or
intrusions by using virtualization.
4. VPN encrypts the internet traffic and disguises the online identity

**Disadvantages of VPN**:

1. Not designed for continuous use
2. Complexity prevents scalability
3. Lack of granular security
4. Unpredictable performance
5. Unreliable availability

### LAN 

A local area network (LAN) is a collection of devices connected together in one physical location, such as a building, office, or home. A LAN can be small or large, ranging from a home network with one user to an enterprise network with thousands of users and devices in an office or school.


