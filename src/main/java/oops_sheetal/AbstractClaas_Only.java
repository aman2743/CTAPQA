package oops_sheetal;

 abstract class AbstractClaas_Only {
    abstract void flipkartusername();
    abstract void flipkartpassword ();

    public static void main (String[] args) {
        AbstractClaas_Only  N1 = new AbstractClaas_Only() {
            @Override
            void flipkartusername() {
                System.out.println("1");
            }
            @Override
            void flipkartpassword() {
                System.out.println("2");
            }
        };

        N1.flipkartpassword();
        N1.flipkartusername();

    }
}

