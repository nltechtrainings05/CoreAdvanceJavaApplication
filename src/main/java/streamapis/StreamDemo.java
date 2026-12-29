package streamapis;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamDemo {
    static void main() {
        List<Integer> nums = Arrays.asList(4, 5, 7, 3, 2, 6);
        int sum = 0;
        // even numbers
        for(int n: nums){
            if(n%2 == 0){
                // multiply by 2
                n = n*2;

                // sum of all numbers
                sum = sum+n;
            }
        }

        Stream<Integer> s1 = nums.stream();
        Stream<Integer> s2 = s1.filter(n -> n%2==0);
        Stream<Integer> s3 = s2.map(n-> n*2);
        int result = s3.reduce(0,(a, b) -> a+b);

        int result2 = nums.stream().filter(n -> n%2==0).map(n -> n*2).reduce(0, (a, b) -> a+b);

        System.out.println(result2);

        Stream<Integer> sortedValues = nums.stream().filter(n-> n%2==0).sorted();
        sortedValues.forEach(n -> System.out.println(n));


        //System.out.println(result);
//        Consumer<Integer> consumer = n -> System.out.println(n);
//        nums.forEach(consumer);

        // sum of all numbers
        //System.out.println(sum);

        List<List<String>> employeesInDepartment = List.of(
                List.of("Kiran", "Ajay"),
                List.of("Pushkar", "Aman"),
                List.of("Priya", "Neha")
        );

//        employeesInDepartment.stream().flatMap(department -> department.stream()).
//                forEach(employee -> System.out.println(employee));

        List<String> employees = employeesInDepartment.stream().flatMap(department -> department.stream()).
                collect(Collectors.toList());



        System.out.println(employees);

    }
}
