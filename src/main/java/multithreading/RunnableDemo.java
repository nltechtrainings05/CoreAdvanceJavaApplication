package multithreading;

public class RunnableDemo {
    static void main() throws InterruptedException {
//        Runnable obj = new Runnable() {
//            @Override
//            public void run() {
//                for(int i=1;i<100;i++){
//                    System.out.println("Hi");
//                }
//            }
//        };

        Runnable obj = () -> {
                for(int i=1;i<100;i++){
                    System.out.println("Hi");
                }
        };

        Runnable obj2 = new Three();

        Thread thread1 = new Thread(obj);
        Thread thread2 = new Thread(obj2);

        thread1.start();
        Thread.sleep(2);
        thread2.start();
    }
}
