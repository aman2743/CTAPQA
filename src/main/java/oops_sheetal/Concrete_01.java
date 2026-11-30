package oops_sheetal;

public class Concrete_01 {
    static void Amex (){
        System.out.println("Amex : username");
    }
     static void JP_Morgan (){
     System.out.println("JP_Morgan : Username");
    }
  }
    abstract class Apple extends Concrete_01 {

    abstract void microsoft ();
    abstract void nvidia ();
      }

        class child_02 extends Apple {

            @Override
            void microsoft() {
             System.out.println("Microsoft : Username");
            }

            @Override
            void nvidia() {
                System.out.println("Nvidia : Username");
            }
            public static void main (String[] args){
                child_02 c2 = new child_02();
                c2.microsoft();
                c2.nvidia();

            }
        }
