package oops_sheetal;

abstract class Abstract01 {

    abstract void flipkartusername();
    abstract void flipkartpassword();

}

 abstract class google extends Abstract01 {
    abstract void username();
    abstract void password();
}

  class amazon extends google {

    @Override
    void username() {
        System.out.println("Google username : - google_01");
    }

    @Override
    void password() {
        System.out.println("Google Password : - @Google123");
    }

    @Override
    void flipkartusername() {
        System.out.println("flipkart Username : - Fiplkart_001");
    }

    @Override
    void flipkartpassword() {
        System.out.println("flipkart Username : - Fiplkart@123");

    }

    public static void main(String[] args) {
        amazon a1 = new amazon();
        a1.flipkartpassword();
        a1.flipkartusername();
        a1.password();
        a1.username();
    }
}

