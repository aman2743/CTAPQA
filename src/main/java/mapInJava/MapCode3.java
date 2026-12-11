package mapInJava;

import java.util.HashMap;
import java.util.Set;

public class MapCode3 {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Noida", 201301);
        map.put("Delhi", 110001);
        map.put("Gurgaon", 122001);
        map.put("Gaziabad", 120101);

        Set<String> s=map.keySet();
        for(String str:s){
            System.out.println(str+":"+map.get(str));
        }

    }
}
