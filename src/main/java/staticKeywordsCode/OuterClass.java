package staticKeywordsCode;

public class OuterClass {

    public class InnerClass1 {
        public void display() {
            System.out.println("Inner Class 1");
        }
    }

    public class InnerClass2 {
        public void display() {
            System.out.println("Inner Class 2");
        }
    }

    public class InnerClass3 {
        public void display() {
            System.out.println("Inner Class 3");
        }
    }

    public static void main(String[] args) {
        OuterClass outer = new OuterClass();

        OuterClass.InnerClass1 inner1 = outer.new InnerClass1();
        inner1.display();

        OuterClass.InnerClass2 inner2 = outer.new InnerClass2();
        inner2.display();

        OuterClass.InnerClass3 inner3 = outer.new InnerClass3();
        inner3.display();
    }
}