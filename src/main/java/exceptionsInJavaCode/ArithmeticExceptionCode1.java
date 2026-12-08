package exceptionsInJavaCode;

import java.io.FileNotFoundException;
import java.sql.SQLException;

public class ArithmeticExceptionCode1 {
    public static void main(String args[]) {
        int i = 10;
        int j = 0;
        String str = "Testing";
        try {
//            int k = i / j;
            System.out.println(str.length());
//            System.out.println("k = " + k);
        } catch (ArrayIndexOutOfBoundsException ai) {
            System.out.println("Array index out of bounds exception occurred.");
        } catch (ArithmeticException ae) {
            System.out.println("Arithmetic exception occurred.");
        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.toString());
        }finally {
            System.out.println("Finally block executed.");
        }
    }
}