package mapInJava;

import java.util.*;

public class MapCode1 {
    public static void main(String[] args){
        HashMap<Integer,String> map = new HashMap<>();
        map.put(123, "Mohan");
        map.put(221, "Sohan");
        map.put(334, "Shyam");
        map.put(345,"Sohan");
        map.put(345,"Radha");
        System.out.println(map);
        System.out.println(map.get(334));

    }
}
