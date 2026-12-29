package collections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.TreeSet;

public class CollectionDemo {
    static void main() {
        List<Integer> nums = new ArrayList<>();
        nums.add(6);
        nums.add(7);
        nums.add(7);

//        for(Integer num: nums){
//            System.out.println(num);
//        }

        Set<String> namesSet = new TreeSet<>();
        namesSet.add("Arun");
        namesSet.add("NLTech");
        namesSet.add("Kiran");
        namesSet.add("Ajay");
        namesSet.add("NLTech");

//        for(String name: namesSet){
//            System.out.println(name);
//        }

        Queue<String> namesQueue = new LinkedList<>();
        namesQueue.add("Kiran");
        namesQueue.add("Ajay");
        namesQueue.add("NLTech");
        namesQueue.add("Pushkar");

//        while(!namesQueue.isEmpty()){
//            System.out.println(namesQueue.poll());
//        }

        //System.out.println(nums.getLast());
        //System.out.println(nums.indexOf(9));

        Map<Integer, String> studentMap = new Hashtable<>();
        studentMap.put(1, "Kiran");
        studentMap.put(2, "Ajay");
        studentMap.put(3, "Pushkar");
        studentMap.put(2, "Aman");
        studentMap.put(4, "Kiran");

        System.out.println(studentMap.keySet());

        for (Integer key: studentMap.keySet()) {
            System.out.println(key + ":"+ studentMap.get(key));
        }
    }
}
