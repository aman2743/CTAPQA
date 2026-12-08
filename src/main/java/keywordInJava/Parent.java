package keywordInJava;

class Parent {
    final void display() {
        System.out.println("Parent display method");
    }
}

class Child extends Parent {

    // Cannot override final method
//     void display() {
//         System.out.println("Child display method");
//     }
}