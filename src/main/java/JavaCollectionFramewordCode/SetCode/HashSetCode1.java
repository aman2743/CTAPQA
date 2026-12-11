package JavaCollectionFramewordCode.SetCode;

import java.util.HashSet;

public class HashSetCode1{
    public static void main(String[] args) {
        HashSet<String> set = new HashSet<String>();
        set.add("A");
        set.add("B");
        set.add("C");
        set.add("D");
        set.add("E");
        set.add(null);
        set.add(null); // This will be ignored as sets don't allow duplicate elements
        System.out.println(set);
    }
}
