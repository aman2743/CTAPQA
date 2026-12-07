package JavaCollectionFramewordCode;

import java.util.Vector;

public class VectorCode1 {
    public static void main(String[] args){
        Vector<Integer> vector=new Vector<>();
        vector.add(20);
        vector.add(0,10);
        vector.add(30);
        vector.addFirst(5);
        vector.addLast(40);
        System.out.println(vector);

    }
}
