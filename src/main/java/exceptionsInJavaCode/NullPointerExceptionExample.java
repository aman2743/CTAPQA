package exceptionsInJavaCode;

public class NullPointerExceptionExample {
    static void printName(String name) throws ArithmeticException, NullPointerException,
            ArrayIndexOutOfBoundsException {
        // Accessing a method on null implicitly throws NullPointerException
        System.out.println(name.toUpperCase());
    }

    static void main(String[] args) {
        printName(null);
    }
}
