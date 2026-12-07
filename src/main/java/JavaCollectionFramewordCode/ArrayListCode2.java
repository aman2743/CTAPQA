package JavaCollectionFramewordCode;

import java.util.ArrayList;

public class ArrayListCode2 {
    public static void main(String[] args) {
        ArrayList <Integer> arrayList = new ArrayList<>();
        arrayList.add(10);
        arrayList.add(20);
        arrayList.add(30);
        arrayList.add(40);
        arrayList.add(50);
        arrayList.add(30);
        System.out.println(arrayList);
        arrayList.addFirst(5);
        System.out.println(arrayList);
        arrayList.addLast(60);
        System.out.println(arrayList);
        arrayList.add(2, 15);
        System.out.println(arrayList);
        arrayList.remove(3);
        System.out.println(arrayList);
        arrayList.remove(Integer.valueOf(30));
        System.out.println(arrayList);

    }
}
