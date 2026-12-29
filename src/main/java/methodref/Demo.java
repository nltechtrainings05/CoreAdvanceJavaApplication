package methodref;

import java.util.List;

public class Demo {
    static void main() {
        List<String> names = List.of("Kiran", "Ajay", "Pushkar", "Aman", "NLTech");
        List<String> upperCaseNames = names.stream().map(String::toUpperCase).toList();
        upperCaseNames.forEach(System.out::println);
    }
}
