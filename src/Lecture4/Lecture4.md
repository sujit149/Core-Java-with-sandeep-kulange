Lecture is all about Class and Object

*** Literals:
1] Null is Literal(constant) in java
2] it is used to initialise the reference
       ex. Employee emp  = null    // it is correct
       but if we try to initialise the variable it will throw an error
        int a = null; it is not allowed
3]NULL is macro in C which is used to initialize pointer
4] example : int*ptr = NULL;
5] null is literal in java wehich is used to initialize refernce variable
6] Example : Employee emp = null;


*** this :
   1] To process value or state of instance we should call method on instance
   2] If we call non static method on instance then compiler implicitly pass reference of current instance as a argument and to store value of the argument compiler implicitly decalre one parameter inside method It is called this reference
    ex. 
    Employee emp = new Employee();
    emp.printRecord(/*by default it will pass emp*/)

    void printRecord(/* emp(it is this reference)*/)

    3] this is keyword in java
    4]using this reference , non static field and non static method can communicate with each other . Hence it is also called as link/connection between non static fied and non static method.
    5] We cannot declare this reference explicitly . It is implicit parameter availble in every method of a class It is considered as first parameter of method  
    6] In simple words , It is a implicit reference variable which is availble in every non static method of a class which is used to store refernece of current or calling instance.
    7]If name of local varaible and name of field is same then we should use this before field


*** Constructor :
    1] If we want to initialize instance then we should use constructor
    2] constructor are special because:
         a] Its name is same as class name 
         b] It does not have any return type
         c] It is designed to call implicitly
         d]Its gets called once per instance

    3] Types of Constructor
        1] Parameterless Constructor:
             * A constructor which do not take any parameter is called parameterless constructor
             * Consider Example

               class Date {
                private int day, month, year
                public Date() {   // Parameterless Constructor
                        this.day = 25;
                        this.month = 11;
                        this.year = 2020;
                }
               }

              *If we create instance without passing an argument then parameterless constructor gets called
              ex.
                 Date dt = new Date();  // here parameterless constructor will call

        2] Parameterized Constructor
        * A constructor which take parameter is called parametreized constructor
           ex.
              class Date {
                private int day, month, year;
                public Date(int day, int month, int year) {         // parameterized constructor
                this.day = day;
                this.month = month;
                this.year = year;

                }
              }
         * If we create instance by passing argument then parameterized constructor gets called
           ex.
              Date dt = new date (25,11,2020); // here parameterized constructor will call
        
        3] Default constructor: 
             *If we do not define constructor (no constructor ) inside a class then compiler generates one constructor for a class by default it is called default constructor
             * The default constructor is zero argument constructor 

             ex.
                 class Date {
                        private int day, month,year;
                        public void print() {

                        }
                 }
          *Instantiation
              date dt1 = new date(); // here default constructor will call
              date dt2 =  new date (25,11,2022); compiler error



        ** Constructor chaining: 
            1] If class contains set of constructor then constructor can reuse logic of another constructor .
            2] If we want to reuse implemetation of existing constructor inside another constructor then we should call constructor explicitly it is called constructor chaining  
            3] For constructor chaining we should use `this` statement.
            ex.
              class Date {
                private int day, month, year;
                public Date() {
                        this(25,11,2026);
                }
                public Date(int day, int month, int year) {
                        this.day = day;
                        this.month = month;
                        this.year = year;
                }

              }
            * this statement must be first statement inside constructor body




*** Value Type versus Reference Type
         A] Value Type : 
                        1] Primitive type is also called as value type
                        2] There are 8 value types in Java
                        3]Variable of value type get space on Java stack
                        4] Variable of value type contain value
                        5] In case of copy value gets copied
                        6] Variable of value type do not contain null
                        7] We can not use new operator to create instance of value type
         B] Refernce Type: 
                          1] Non primitive type is called reference type
                          2] There are 4 reference type in java
                          3] Instance if refernece type get space on Heap 
                               Employee emp  = new Employee(); 
                                emp get space on stack and this is pointing to new employee 
                                new Employee get space on Heap 
                          4] Variable of refernece conatin reference
                          5]In case of reference , refrence gets copied
                          6] Variable of reference type can contain null
                          7] it is mandatory to use new operator to create instance of reference type 