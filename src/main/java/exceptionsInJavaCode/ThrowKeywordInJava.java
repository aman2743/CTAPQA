package exceptionsInJavaCode;

public class ThrowKeywordInJava {
    public static void main(String[] args) {
        try {
            System.out.println("After throwing the exception");
            throw new ArithmeticException("java.lang.ArithmeticException: / by zero");

        } catch (ArithmeticException e) {
            System.out.println("Caught an exception: " + e.getMessage());
        }
    }
}
