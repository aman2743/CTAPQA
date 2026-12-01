package exceptionsInJavaCode;

public class ThrowsKeywordInJava {
    static void divideNumbers(int firstNumber, int secondNumber) throws ArithmeticException,
            NullPointerException, ArrayIndexOutOfBoundsException {
        int result = firstNumber / secondNumber;
        System.out.println("Result: " + result);
    }

    public static void main(String[] args) {
        divideNumbers(10, 0);
    }
}