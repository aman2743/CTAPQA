package JavaCollectionFramewordCode.SetCode;

import java.util.LinkedHashSet;

public class LinkedHashSetCode1 {
    public static void main(String[] args) {
        LinkedHashSet<String> linkedHashSet=new LinkedHashSet<>();
        linkedHashSet.add("Test");
        linkedHashSet.add("Automation");
        linkedHashSet.add("Selenium");
        linkedHashSet.add(null);
        System.out.println(linkedHashSet);
        linkedHashSet.remove("Test");
        linkedHashSet.add(null);
        System.out.println(linkedHashSet);
    }
}
