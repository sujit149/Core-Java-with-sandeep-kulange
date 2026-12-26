Day 07


*** Absolute Path asnd Relative Path
       ** Path 
             1] Example :C:\Learning\Core-Java-with-sandeep-kulange\src\Lecture7

             2] Path contains :
                 a] Root directory  here in example C
                 b] Path Separator character  here in example \  
                 c] Sub Directories = Learning\Core-Java-with-sandeep-kulange\src
                 d] File Name = Lecture7,java
                         
       ** Absolute Path: 
                        1] Example: C:\Learning\Core-Java-with-sandeep-kulange\src\Lecture7

                        2] A path of a file from root directory is called Absolute path


       ** relative path: 
                       1] Path of file from current directory is called as relative path
                       Example : Core-Java-with-sandeep-kulange this is current folder in directory to access this we can use below 
                                 .\src\Lecture7


*** Coding / Naming Conventions:
              1] Pascal case Coding Convention:
                         1] System
                         2]StringBuilder
                         3] NullPointerException
                         4] IndexOutOfBoundsexception
                  2] In this case first charascter of each word must be in upper case
                  3] In java we should use this convention for:
                       1] Type Name (Interface, Class, Enum, Annotation)
                       2] File Name
              
              2]Camel Case coding Convention
                     1] Example 
                           1] main()
                           2] parseInt()
                           3] showInputDialog()
                     2]In this case excluding first word first character of each word must be in upper case
                     3] we should use this convention for :
                            1] Method Local variable
                            2] Method Parameter
                            3] Field
                            4] Method
                            5] object refernce/ reference



*** Coding convention for final varaiable and enum constant
             * Final Variable:
                                1] Name of the final variable/ field must be in upper case
                                2] example: public static final double PI = 3.142;

              * Enum:
                      enum Color {
                            RED, GREEN, BLUE
                      }
                      Name of the enum constant must be in upper case


*** Naming Convention for Package:
           * Example
                    1] java
                    2] java.lang
                    3]java.lang.reflect
                    4]java.util
                    5]java.io
                    6]com.mysql.cj.jdbc
                    7]org.cdac.sunbeam.dac
              * Name of the package should be in lower case
              

*** Path and classpath

*** Package:
            1] It is a java language feature which is used 
               a] To avoid name clashing / collision / name ambiguity
               b] To group functinally equivalent/ related types together
            2] Type refers to interface, class enum and annotation
            3] Package can contain:
                 1] Sub Package (package inside package)
                 2] Interface
                 3] Class
                 4] Enum
                 5] Error
                 6] Exception
                 7] Type Annotation

             4] Package is a keyword in java
             5] If we want to define any type inside package then we should use package declaration statement inside .java file.
             6] If we define any type / class inside package then it is called packaged type/class
             7] Package declaration statement must be first statement inside .java file.
                       package p1;  // ok
                       package p2 ;  // not ok

                        class Complex {

                        }

                        * We cannot decalre multiple packages on same line
                        package p1,p2;

       ** How to use Package?
              1] If we compile .java file then package is physically mapped to folder 
              2] If we want to use any type inside differant package then

                 A]   * Either we should use F.Q. Type name 
                      * java.util.Scanner sc = new java.util.scanner(System.in)
                 B]   Or
                       *import statement 
                       import java.util.Scanner(System.in);
                       Scanner sc = new Scanner(System.in);

       * We can write multiple import statement inside .java file but it must appear before type defination and after package decalaration
                   package org.sunbeam.dac;
                   import java.util.Scanner;
                   class Program {


                   } 

       *If we define any type inside packkage then its default access modifier is package level private . Such class we cannnot use in differant package 

       ??? class Complex {        /// ??? is default / package level private 

       }
       * If we want to use type in differant package then its access modifier must be public 
         public class Complex {

         }

       * Access modifier of type can be either package level private or public only
       * According to java language specification name of the public type/class and name of the .java file must be same . Hence we can not write multiple public classes inside same .java file.
