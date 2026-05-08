# Java Collections Framework

The Collection in Java is a framework that provides an architecture to store and manipulate the group of objects.

Java Collections can achieve all the operations that you perform on a data such as searching, sorting, insertion, manipulation, and deletion.

Java Collection means a single unit of objects. Java Collection framework provides many interfaces (Set, List, Queue, Deque) and classes (ArrayList, Vector, LinkedList, PriorityQueue, HashSet, LinkedHashSet, TreeSet).

Collections are,

1. Growable in nature.
2. Can store homogenous & heterogeneous data.
3. Implemented data structures + ready-made methods.

> Collection is a group of objects.

Collection is an interface. Another thing is available, called **Collections**

**Now what is Collections?** 

> Collections contain a set of methods that are applicable for Collection objects.

**List(I)**:

- List (I) is a child of Collection (I).
- Insertion order is preserve & duplicates allowed.

Below classes are implements List interface.

- ArrayList
- LinkedList
- Vector <---- Stack

**Set(I)**:

- Insertion order not preserve.
- Duplicates are not allowed.

Below classes are implements Set interface.

- HashSet
- LinkedHashSet

**Queue(I)**

- FIFO structure.

Below classes are implements Queue interface.

- PriorityQueue             

**Map(I) - Independent**

- Key-value pair
- Key cannot be duplicate
- Value can be duplicate

Below classes are implements Map interface.

- HashMap
- LinkedHashMap
- HashTable

![images](./../images/java-collection-hierarchy.png)

## Collection Interface Methods

- add(Object o)
- addAll(Collection c)
- remove(Object o)
- removeAll(Collection c)
- retainAll(Collection c) # remove all except `Collection c`
- clear()
- isEmpty()
- size()
- contains(Object o)
- containsAll(Collection c)
- Object[] toArray(Collection c)

### List Interface own methods

- add(index, Object o)
- addAll(index, Collection c)
- remove(index)
- get(index)                                                                          
- set(index, Object o)

## ArrayList class

- Duplicates allowed, insertion order is preserved. 

**Methods available**:

- add(Object o)
- add(index, Object o)
- addAll(Collection c)
- addAll(index, Collection c)
- remove(index)
- remove(Object o)
- removeAll(Collection c)
- set(index, Object o)
- get(index)
- retainAll(Collection c)
- isEmpty()
- contains(Object o)
- containsAll(Collection c)
- size()
- equals()
- clear()
- sort(Comparator cmp)
- iterator()

### Collections 

All the methods contain Collections class is -

1. addAll(Collection c, var-length-args)
2. sort(Collection c, [Comparator])
3. reverse(Collection c)
4. shuffle(Collection c)
5. max(Collection c)
6. min(Collection c)
7. binarySearch(Collection c, target)
8. swap

## LinkedList class 

- implement both List & Deque interface.
- Insertion order is preserved.
- Null allowed, duplicated allowed.
- Useful when frequently insertion and delete operation is performed.

**Methods:**

- add(Object o)
- add(index, Object o)
- addAll(Collection c)
- addAll(index, Collection c)

- remove(index);
- removeAll(Collection c)
- retainAll(Collection c)

- get(index)
- set(index, Object o)

- size()
- clear()
- isEmpty()

- addFirst(Object o)
- addLast(Object o)
- getFirst()
- getLast()
- removeFirst()
- removeLast()

- indexOf(Object o)
- lastIndexOf(Object o)
- toArray()

> **Note**: Note some other functions are also available
> * poll()
> * pollFirst()
> * PollLast()
> * pop()
> * peek()
> * peekFirst()
> * peekLast()
> * offer()
> * offerFirst()
> * offerLast()
> 
> All the methods are stack queue related.
> we see in when we study stack and queue.


## HashSet

- Duplicates are not allowed!
- Insertion order is not preserved!

> **Methods**:
> * add(Object o)
> * addAll(Collection c)
> * remove(Object o)
> * removeAll(Collection c)
> * contains(Object o)
> * containsAll(Collection c)
> * retainAll(Collection c)
> * size()
> * isEmpty()
> * clear()
> * iterator()

## LinkedHashSet 

* Duplicates are not allowed
* Insertion order is preserved

Same as HashSet

## Queue Interface

```markdown
Queue(I)
|_ PriorityQueue(C)
|_ LinkedList(C)
```

## PriorityQueue

> Methods
> * offer()
> * poll()
> * peek()
> * remove()
> * contains()
> * toArray()
> * add()
> * remove()
> * removeAll()
> * clear()
> * size()
> * isEmpty()
> * iterator()

## Queue: LinkedList

> **Methods**
> * poll()
> * pollFirst()
> * PollLast()
> * pop()
> * peek()
> * peekFirst()
> * peekLast()
> * offer()
> * offerFirst()
> * offerLast()


## HashMap

- Insertion order is not preserved
- Duplicate key is not allowed
- Duplicate value is allowed
- Entry = {Key, value}
- One Null key is allowed
- Multiple Null values are allowed

> **Methods**:
> * mp.put(key, value);
> * mp.putAll(Map c)
> * mp.get(key) -> value
> * mp.remove(key)
> * mp.containsKey(key) -> [T|F]
> * mp.containsValue(value) -> [T|F]
> * mp.isEmpty()
> * mp.size()
> * mp.clear()
> * mp.keySet() -> Set
> * mp.values() -> Collection
> * mp.entrySet() -> Set

### Entry Interface

> **Methods related to Entry Interface**
> * getKey()
> * getValue()
> * setValue(Object o)
> * 

## HashTable

![images](./../images/maxresdefault.jpg)