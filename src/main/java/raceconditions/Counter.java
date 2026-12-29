package raceconditions;

public class Counter {
    int count;

    public synchronized void increment(){
        // count = 12000
        // count = 12002
        // count = 12001
        count++;
    }
}
