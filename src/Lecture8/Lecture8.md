Day 8


* java.lang pac4kage contains all the fundamentals types of core java
* java.lang package is by default imported in every .java file hence to use any type decalred in java.lang package , use of import statement is optional

*** Static Import
                 * If static members belong to same class then static method can access another static members directly(w/o class name)
                 * If static members belong to the differant class then static method can not access another static members directly(w/o class name ). In this case it is mandatory to use class name and dot operator.
                 * If we want to use static members of the calss w/o class name then we should use static import statement



*** Array:
           * Collection A data structure which contasins elements
           * Data Structures:
                 - Linear/Sequential
                      1] Array
                               - Single Dimensional
                               - Multi dimensional
                               - Ragged Array
                      2]Stack
                      3] Queue
                               - Linear Queue
                               - Circular Queue
                               - Priority Queue
                               - double Ended Queue (Deque "Deck")
                       4] LinkedList
                               - Singly LinkedList
                                     - Linear Singly LinkedList
                                     - Circular Singly LinkedList
                               - Doubly LinkedList
                                      - Linear Doubly LinkedList
                                      - Circular Doubly LinkedList

                  - Non Linear
                           - tree
                           - Graph
                           - Hashtable

      * element : A value stored inside data structure / collection is called element
      
      
      * Array : Array is a linear data structure / collection which is used to store elements of same type in continous memory location
      * Array is refernce type. In other words to create instance of array it is mandatory to use new operator
      * example : Create array of 3 integers

      ```java
      new int[3];
      ```

      *If we want to access elements of array ythen we should use integer index . array index always begins with 0.

      * If we create array of 5 integers :
            - Min index : 0
            - Max index : 4

      * in java checking array bounds (min and max index ) is a job of JVM
      * If we specify illegal index then JVM throws ArrayIndexOutOfBoundsException
      * "java.util.arrays" class conatins various methods for manipulating arrays (such as sorting and searching)
         - public static <T>List<T> asList(T..a)
         - public static int binarysearch(int[] a)





Lecture is at 55 minute
                              