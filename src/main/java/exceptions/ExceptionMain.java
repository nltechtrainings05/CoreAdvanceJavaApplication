package exceptions;

import java.io.BufferedReader;

public class ExceptionMain {
    static void main() {
        int divideBy = 0;
        int result = 0;
        try {
            ExceptionMain exceptionMain = new ExceptionMain();
            exceptionMain.generateResult(divideBy);
        } catch(ArithmeticException e){
            System.out.println("Exception occurred: " + e.getMessage());
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Another exception occurred: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Another super exception occurred: " + e.getMessage());
        } finally {
            System.out.println(result);
        }

        System.out.println("Application has been executed successfully");
    }

    public int generateResult(int divideBy) throws NLTechException {
        if(divideBy==0){
            throw new NLTechException("Divide by zero is not allowed");
        }
        int result = 18 / divideBy;
        return result;
    }
}
