package JavaCollectionFramewordCode.SetCode;

import java.util.TreeSet;

public class TresSetCode1 {
    public static void main(String[] args) {
        TreeSet<Double> ts = new TreeSet<>();
        ts.add(10.5);
        ts.add(9.2);
        ts.add(8.7);
        ts.add(6.3);
        ts.add(2.1);
        ts.add(1.0);
        System.out.println(ts);
        System.out.println(ts.floor(8.0));
        System.out.println(ts.ceiling(8.0));
//      System.out.println(ts.descendingSet());
        ts.pollFirst();
        System.out.println(ts);
        ts.pollLast();
        System.out.println(ts);
    }
}
