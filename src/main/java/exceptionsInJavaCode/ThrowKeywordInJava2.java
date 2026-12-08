package exceptionsInJavaCode;

public class ThrowKeywordInJava2 {
    static ArithmeticException e = new ArithmeticException("/ by zero");
    public static void main(String[] args) {
        try {
            throw e;
        } catch (ArithmeticException e) {
            System.out.println("Caught an exception: " + e.getMessage());
        }
    }
}
