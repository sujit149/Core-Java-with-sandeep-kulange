
class Test {
    private int num1 ;  // instance variable
    private int num2;   // instance variable
    private static int num3;     // Class level variable

    static {              // static initialization block
        num3 = 0;
    }

    public Test() {
        this.num1 = 0;
        this.num2 = 0;
    }

    // Instance Method
    public void setNum1(int num1) {
        this.num1 = num1;
    }
    public void setNum2(int num2) {
        this.num2 = num2;
    }

    // class level method
    public static void setNum3(int num3) {
        Test.num3 = num3;
    }

    public void printRecord() {
        System.out.println("num1 :"+ this.num1);
        System.out.println("num1 :"+ this.num2);
        System.out.println("num1 :"+ Test.num3);  // to acccess static variable we are using the Classname and dot operator
    }

}

class Lecture5 {
    public static void main (String[] args) {
        Test t1 = new Test();
        t1.setNum1(10);
        t1.setNum2(20);
        Test.setNum3(30);  // to call static method we have to use class name and dot operator
        t1.printRecord();
    }
}