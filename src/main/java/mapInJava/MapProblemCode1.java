package mapInJava;

import java.util.HashMap;
import java.util.Set;

public class MapProblemCode1 {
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
     Set<Character> s=map.keySet();
        for(Character ch:s){
            System.out.println(ch+":"+map.get(ch));
        }

    }
}
