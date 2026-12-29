package streamapis;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ParallelStreamDemo {
    static void main() {
        int size = 10000;
        List<Integer> nums = new ArrayList<>(size);
        Random random = new Random();
        for (int i = 0; i < size; i++) {
            nums.add(random.nextInt(100));
        }


        long sequenceStart = System.currentTimeMillis();
        int sum1 = nums.stream().map(i->{
            try{
                Thread.sleep(1);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return i*2;
        }).mapToInt(i->i).sum();
        long sequenceEnd = System.currentTimeMillis();

        long parallelStart = System.currentTimeMillis();
        int sum2 = nums.parallelStream().map(i->{
            try{
                Thread.sleep(1);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return i*2;
        }).mapToInt(i->i).sum();
        long parallelEnd = System.currentTimeMillis();

        System.out.println(sum1 + " || " + sum2);
        System.out.println((sequenceEnd-sequenceStart) + " || " + (parallelEnd-parallelStart));
    }
}
