package week_2;

interface Runnable {
    void run();
}

class RunnableCarExample9 implements Runnable {

    @Override
    public void run() {
        System.out.println("Car is running.");
    }
}

public class Example9 {
    public static void main(String[] args) {

        RunnableCarExample9 c = new RunnableCarExample9();

        c.run();
    }
}
