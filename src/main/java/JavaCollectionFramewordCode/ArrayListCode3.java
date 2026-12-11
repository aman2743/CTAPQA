package JavaCollectionFramewordCode;

import java.util.ArrayList;

public class ArrayListCode3 {
    public static void main(String[] args) {
        ArrayList <Integer> arrayList = new ArrayList<>();
        arrayList.add(10);
        arrayList.add(20);
        arrayList.add(30);
        arrayList.add(40);
        arrayList.addAll(ArrayListCode4.getArrayList());
        System.out.println(arrayList);
        System.out.println(arrayList.get(2));
        System.out.println(arrayList.getFirst());
        System.out.println(arrayList.getLast());
        System.out.println(arrayList);

    }
}
