import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class firstNonRepeated {
public static void main(String[] args) {
    

        String str = "aabbcd";
        Map<Character , Integer> map =new LinkedHashMap<>();
       
        for(int i= 0;i < str.length(); i++){
             char ch = str.charAt(i);

             if(map.containsKey(ch)){
                map.put(ch,map.get(ch) + 1);
             }
             else{
                map.put(ch,1);
             }
        }
       for (char ch: map.keySet()){
        if(map.get(ch) == 1 ){
            System.out.println("non repeated  " + ch );
            return;
        }

       }
    }
}


