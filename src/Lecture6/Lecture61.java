class Singleton {
    private int num1;
    private static Singleton instance;
    private Singleton() {
        this.num1 = 10;
    }
    public  int getNum1() {
        return num1;
    }
    public static Singleton getInstance() {
        System.out.println("printing the instance value : " +instance);
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }
}
public class Lecture61 {
    public static void main(String[] args) {
         Singleton s1 = Singleton.getInstance();
         System.out.println("printing trhe value num1 = " +s1.getNum1());

    }
}