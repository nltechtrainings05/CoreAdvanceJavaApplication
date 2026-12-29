package raceconditions;

public class Demo {
    static void main() throws InterruptedException {
        Counter counter = new Counter();

        Runnable obj1 = () -> {
            for(int i=1;i<=10000;i++){
                counter.increment();
            }
        };

        Runnable obj2 = () -> {
            for(int i=1;i<=10000;i++){
                counter.increment();
            }
        };

        Thread thread1 = new Thread(obj1);
        Thread thread2 = new Thread(obj2);
        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();

        System.out.println(counter.count);
    }
}
