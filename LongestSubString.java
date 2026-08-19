import java.util.HashSet;
import java.util.Set;

public class LongestSubString {
    public static void main(String[] args) {
        String s = "abcabcbb";

        Set<Character> set = new HashSet<>();

        int left = 0;
        int maxLen = 0;
        int start = 0;

        for (int right = 0; right < s.length(); right++) {

            while (set.contains(s.charAt(right))) {
                set.remove(s.charAt(left));
                left++;
            }

            set.add(s.charAt(right));

            if (right - left + 1 > maxLen) {
                maxLen = right - left + 1;
                start = left;
            }
        }

        System.out.println("Length = " + maxLen);
        System.out.println("Substring = " + s.substring(start, start + maxLen));
    }
}



/* right → move forward
   ↓
duplicate?
   ↓ yes
remove from left
   ↓
move left
   ↓
add character
   ↓
calculate max length */

/* right → adds characters
left  → removes characters
Set   → makes sure there are no duplicates
maxLen → remembers the biggest window


Whenever we get a duplicate:

Duplicate found
      ↓
Remove character from left
      ↓
Move left
      ↓
Still duplicate?
      ↓
Yes → remove again
No
      ↓
Add new character
      ↓
Calculate length

That's why this is called a Sliding Window. */