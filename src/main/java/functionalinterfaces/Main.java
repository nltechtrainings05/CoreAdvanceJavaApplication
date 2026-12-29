package functionalinterfaces;

public class Main {
    static void main() {
//        TestInterface testInterface = new TestInterface() {
//            @Override
//            public void displayInfo() {
//                System.out.println("This is a functional interface");
//            }
//        };

//        TestInterface testInterface2 = () -> System.out.println("This is a functional interface");

        TestInterfaceNew testInterfaceNew = _ -> System.out.println("This is a functional interface: ");

        TestInterface testInterface = ( a,  b) -> a+b;


        System.out.println(testInterface.displayInfo(5,6));
        //testInterface2.displayInfo();
    }
}
