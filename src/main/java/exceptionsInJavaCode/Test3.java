package exceptionsInJavaCode;

public class Test3 {
    public static void main(String[] args) {
        doStuff();
    }
    public static void doStuff() {
        doMoreStuff();
    }
    public static void doMoreStuff() {
        try {
            System.out.println(10 / 0);
        }catch(ArithmeticException e) {
            e.printStackTrace();
//            System.out.println(e.getMessage());
//            System.out.println(e.toString());
        }
    }
}
