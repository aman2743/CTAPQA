package staticKeywordsCode;
public class Calculator1 {

    static int add(int a, int b) {
        return a + b;
    }
    public void sum(int a, int b) {
        System.out.println("sum=" + (a + b));
    }

}

class MainClass {
    public static void main(String[] args) {
        int result = Calculator1.add(10, 20);
        System.out.println(result);

    }
}