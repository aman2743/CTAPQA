package exceptionsInJavaCode;

public class ThrowKeywordInJava1 {
    public static void main(String[] args) {
        ThrowKeywordInJava1 obj = new ThrowKeywordInJava1();
        obj.divide(10, 0);
    }

    public void divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero is not allowed.");
        }
        System.out.println("Result: " + (a / b));
        }
    }
