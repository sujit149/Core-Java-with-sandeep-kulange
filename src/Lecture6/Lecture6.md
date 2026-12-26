Day 06
*** 
       1] we can make constructor private but this constructor can only be initiated from same class not from other class

*** Singleton Class: 
                1] A class from which we can create a  only one instance is called singleton 



*** Method Overloading:
           1] we can give the same name to trhe multiple functions
           2]If implemetation of method is logically same then we should give same name to the method . It helps developer to reduce maintainance of code
           3] If we want to give same name to the method then it is necessary to follow some rules
              3.1] If we want to give same name to the mehtod and if type of all the parameter are same then number of parameter passed to the method must be differant
              3.2]If we want to give same name to the method and if number of parameters are same then type of atleast one parameter must be differant
              3.3] If we want to give same name to the method and if number of parametewrs passed to the method are same then order of type of parameters must be differant
              3.4] Method can return value but catching that value is optional
              3.5] On the basis of only differant return type we can not give same name and same parameter to the method
            
            4]Process of defining method using above rules is called as method overloading. In simple words , process of defining method with same name and differant signature is called method overloading
            5] we can overload main method in java
            6] we can define multiple constructors inside class . It is called constructor overloading
            7] If implementation of methods are logically same/equivalent then we should overload method


*** Final: 
           1] final is keyword in java
           2] If we dont want to modify value of method local variable then we should declare it final
           3]Once we store or assign a value to final variable then we can not modify it.


*** Final Field:
           1]If we dont want to modify state/value of any field inside any method of the class then we should decalre such field final
           2]If we want to decalre any field final then we should declare it static too
           3] we can decalre reference final but we cannot decalre instance final


