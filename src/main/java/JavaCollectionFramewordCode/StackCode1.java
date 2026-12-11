package JavaCollectionFramewordCode;

import java.util.Stack;

public class StackCode1 {
    public static void main(String[] args){
        Stack<String> stack=new Stack<>();
        stack.push("Aman");
        stack.push("Kumar");
        stack.push("Java");
        stack.push("Selenium");
        System.out.println(stack);
        boolean b=stack.empty();
        System.out.println(b);
        System.out.println(stack.peek());
        System.out.println(stack.search("Java"));
        System.out.println(stack.search("Selenium"));
        System.out.println(stack.search("Aman"));
        stack.pop();
        System.out.println(stack);
        stack.pop();
        System.out.println(stack);
        stack.add("Python");
        System.out.println(stack);
    }
}
