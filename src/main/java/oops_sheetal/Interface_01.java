package oops_sheetal;

  interface Amex {
      void AmexUsername ();
      void AmexPassword ();
          }

    interface JPMorgan {
      void JP_username ();
      void JP_password ();
    }


     public class Interface_01 implements Amex,JPMorgan {

             @Override
             public void AmexUsername () {
                 System.out.println("Amex");
             }

             @Override
             public void AmexPassword () {
                 System.out.println("Amex@123");

             }

             @Override
             public void JP_username () {
                 System.out.println("JPMorgan");

             }

             @Override
             public void JP_password () {
                 System.out.println("JP@123");
             }
                 public static void main(String[] args) {
                     Interface_01 s1 = new Interface_01 ();
                     s1.AmexUsername();
                     s1.AmexPassword();
                     s1.JP_password();
                     s1.JP_username();

                 }

             }
