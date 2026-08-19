import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class CheckAnangram {
    public static void main(String[] args) {
        String s1 = "silent";
        String s2 = "listen";

        //approach 1
//Step 1 : Convert both strings to character arrays.
char[] str1 = s1.toCharArray();
char[] str2 = s2.toCharArray();
System.out.println(str1);
System.out.println(str2);
//Step 2: Sort both arrays.
Arrays.sort(str1);
Arrays.sort(str2);
System.out.println(str1);
System.out.println(str2);
//Step 3: Compare them.
 System.out.println(Arrays.equals(str1, str2));

 System.out.println("Approach 2 -----------");

 
 //approach 2 
 Map<Character,Integer> map = new HashMap<>();
//check length 
 if (s1.length() != s2.length()) {
            System.out.println(false);
            return;
        }
//  Count characters of str1
 for (char str : s1.toCharArray()){
map.put(str, map.getOrDefault(str, 0) + 1);

}
 //    Decrease characters using str2
 for (char str : s2.toCharArray()){
    map.put(str, map.get(str)-1);
 }

 //check count
  for (int count : map.values()) {
            if (count != 0) {
                System.out.println(false);
                return;
            }
        }
        System.out.println(true);
    }


}
