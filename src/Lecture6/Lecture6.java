class InstanceCounter {
    private static int count;
    public InstanceCounter() {
        InstanceCounter.count++;
    }
    public static int getCount() {
        return InstanceCounter.count;
    }
}

class Lecture6 {
    public static void main(String[] args) {

        InstanceCounter ic1 = new InstanceCounter();

        InstanceCounter ic2 = new InstanceCounter();

        InstanceCounter ic3 = new InstanceCounter();
        System.out.println("number of instnace are : "+ InstanceCounter.getCount());



    }
}