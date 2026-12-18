package mapInJava;

import java.util.HashMap;
import java.util.Map;

public class MapProblemCode {
    public static void main(String[] args) {
//      Count each character in the string and print it.
        String str="Selenium is an open-source umbrella project of tools and libraries";
        HashMap<Character,Integer> map=new HashMap<>();

        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(map.containsKey(ch)){
                map.put(ch,map.get(ch)+1);
            }else{
                map.put(ch,1);
            }
        }
        System.out.println(map);
        System.out.println(map.entrySet());

    }
}
