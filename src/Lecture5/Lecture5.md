Day 05
*** characteristics of instance: 
                              Please Refer the image Characteristics of instance
               1] Only fields get space per instance and according to order of their declaration inside class.
               2] Method do not get space inside instance rather all the insatnces of same class share single copy of it 
               3]Instance share single copy of method by passing this reference
               4] State : Data/value stored inside instance is called state
               5] Behaviour: 
                           * Set of opeartion which are allowed to perform on instance is called behavior of instance
                           ex:
                           Employee emp = new Employee();
                           emp.acceptRecord();
                           emp.printRecord();

                           * behaviour of instance is acceptRecord and printRecord
                           * Method defined inside class represent behaviour of instance
                6] Identity:
                          * It is property of instance which is used to identify instance uniquely
                          * Identity is that property of an object which distinguishes it from all other objects/instances
                          * Example: value of empid is identity of instance


*** Class: 
            1] Class is collection of fields and methods
            2] Structure(skeleton) and behaviour of instance depends on class hence class is considered as a template/model/blueprint for instance
            3] Class is colection/set of such instances which is having common structure and common behaviour
            4] Class is logical or imaginary entity
            5] Class implemetation represents encapsulation
          


*** Instance:

            1] Any entity which has physical existence is called object
            2]In java object is called as instance
            3] An entity which has State , Behaviour, Identity is called instance
            4] Note all noun entities are instance
            5] Instance is real time or physical entity
            6] Instantiation represent abstraction(Instantiation is process of creating an instance)

*** Location for reference


*** Instance variable and method :
                             1]Field of a class which get space inside instance is called instance variable. In short, non static field decalred inside class is called instance variable
                             2] Insatnce variable get space inside insatnce during instantiation once per insatnce according to order of their declaration inside class
                             3] A method of a class which is designed to process state of instance / designed to call on insatnce is called instance method is called insatnce method
                             4]In short non static method of a class is called instance method 

*** Class Level Variable:
                           1]If we want to share value of any field inside all the insatnces of same class then we should declare such field static.
                           2] static field do not get space isnide instance rather all the instance of same class share single copy of it hence size of instance depends on size of non static field
                           3] Field of a class which do not get space inside instance is called class level variable . In short static field is also called as class level variable
                           4] To access class level variable we should use classname and dot operator
                           5]static field / class level variable get space once per class during class loading on method area



*** Static initialization block: 
                            1] As you have seen you can often provide an initial value for a field in its declaration:
                                 class BedAndBreakfast {
                                    public static int capacity = 10;
                                }
                            2] If initialization requires some logic(ex. error handling or a for loop to fill a complex array) simple assignment is inadequate
                            3] Instance variables can be initialized in constructor ,where error handling or other logic can be used. To provide the same capablity for class variables  the java programming language inludes static initialization blocks
                            4] If we want to initialize static field/ class level variables then we should define static initialization block
                            5] JVM executes it only once per class during class loading
                            6] A static initialization block is a normal block of code enclosed in braces, {}, and preceded by the static keyword here is example:
                            static {
                                // whatever code is needed for initialization goes here
                            }
                            7] A class can have any number of static initialization blocks and they can appear anywhere in the class body. The runtime system guarantess that static initialization blocks are called in the order they appear in the source code

*** Class level method/ static Method:
                         1] To access non static members of the class method should be non static and to access static members of the class method should be static 
                         2] Static method of a class is also called as class level method and class level method is designed to call on class name

                         *** Interview Que. ] Why static method do not get this refernce?
                         3] If we call non static method on instance then method get this refernce
                         4] Static method is designed to call on class name
                         5] Since static method is not designed to call instance it does not get this reference
                         6]since static method do not get this refernce, hence we can not access non static members inside it. In other words static method can access only static members of the class
                         7] Using instance we can access non static members
                         8] Inside method , if there is a requirement to use this refernce then we should declare that method non static otherwise it should be static
