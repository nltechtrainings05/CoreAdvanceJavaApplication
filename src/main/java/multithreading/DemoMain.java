package multithreading;

import java.util.Date;

public class DemoMain {
    static void main() throws InterruptedException {
        One one = new One();
        Two two = new Two();

        Date startDate = new Date();
        one.start();
        Thread.sleep(2);
        two.start();
        Date endDate = new Date();
        System.out.println("Total time taken: " + (endDate.getTime() - startDate.getTime()) + " ms");
    }
}
