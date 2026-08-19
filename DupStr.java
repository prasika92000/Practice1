import java.util.HashMap;
import java.util.Map;

public class DupStr {
    public static void main(String[] args) {
        String str = "programming";
        Map<Character , Integer> map =new HashMap<>();
       
        for(int i= 0;i < str.length(); i++){
             char ch = str.charAt(i);

             if(map.containsKey(ch)){
                map.put(ch,map.get(ch) + 1);
             }
             else{
                map.put(ch,1);
             }
        }
        System.out.println("Duplicate elements : : : ");
       for (char ch: map.keySet()){
        if(map.get(ch) > 1 ){
            System.out.println(ch + " --> " + map.get(ch) );
        }

       }
    }
}
