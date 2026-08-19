import java.util.HashSet;
import java.util.Set;

public class DupElem {
    public static void main(String[] args) {
        int [] arr = {1,2,3,1,3};
        Set<Integer> uniqueSet = new HashSet<>();
        Set<Integer> duplicateSet = new HashSet<>();

        for(int i = 0; i< arr.length ; i++){
            if(uniqueSet.contains(arr[i])){
                duplicateSet.add(arr[i]);
            }else{
                uniqueSet.add(arr[i]);
            }
        }
        System.out.println(duplicateSet);
    }
}
