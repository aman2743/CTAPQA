package mapInJava;

import java.util.HashMap;
import java.util.Set;

public class MapProblemCode2 {
    public static void main(String[] args) {
//      Count each character in the string and print it.
        String str = "Seleniumisanopensourceumbrellaprojectoftoolsandlibraries";
        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (map.containsKey(ch)) {
                map.put(ch, map.get(ch) + 1);
            } else {
                map.put(ch, 1);
            }
        }
        char maxChar = str.charAt(0);
        Set<Character> s = map.keySet();
        for (Character ch : s) {
            if (map.get(ch) > map.get(maxChar)) {
                maxChar = ch;
            }
        }
        System.out.println(maxChar + ":" + map.get(maxChar));

    }
}
