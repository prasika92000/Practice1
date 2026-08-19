import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDup {
    public static void main(String[] args) {
        String str = "tree";
        Set<Character> uset = new LinkedHashSet<>();
        Set<Character> dset = new LinkedHashSet<>();

         for(int i = 0; i< str.length() ; i++){
            char ch = str.charAt(i);
            if(uset.contains(ch)){
                dset.add(ch);
            }else{
                uset.add(ch);
            }
         }
         System.out.println(uset);
    }
}


/* Set<Character> set = new LinkedHashSet<>();
for (char ch : str.toCharArray()) {
    set.add(ch);
}
for (char ch : set) {
    System.out.print(ch);
} */