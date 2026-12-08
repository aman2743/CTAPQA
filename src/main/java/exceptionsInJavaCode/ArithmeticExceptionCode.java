package exceptionsInJavaCode;

public class ArithmeticExceptionCode {
    public static void main(String args[]) {
        int i = 10;
        int j = 0;
        try {
            int k = i / j;
            System.out.println("k = " + k);
        } catch (ArithmeticException ae) {
            System.out.println("Division by zero is not allowed.");
        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
        }
    }
}
