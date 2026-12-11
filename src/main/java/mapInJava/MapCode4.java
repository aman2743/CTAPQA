package mapInJava;

import java.util.HashMap;
import java.util.List;
import java.util.Set;

public class MapCode4 {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Noida", 201301);
        map.put("Delhi", 110001);
        map.put("Gurgaon", 122001);
        map.put("Gaziabad", 120101);
//        List<Integer> s= map.values();
//        for(Integer i:s){
//            System.out.println(i);
//        }
        System.out.println(map.values());
        System.out.println(map.keySet());
        System.out.println(map.entrySet());

    }
}
