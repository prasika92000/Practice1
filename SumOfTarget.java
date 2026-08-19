public class SumOfTarget {
    public static void main(String[] args) {
        int[] arr = {3,7,5,6};
        int target = 8;
        for(int i=0; i< arr.length ; i++){
            for(int j=i + 1; j< arr.length ; j++){
                if(arr[i] + arr[j] == target){
                  System.out.println("Numbers: " + arr[i] + ", " + arr[j]);
                    System.out.println("Indexes: " + i + ", " + j);

                }
            }
        }
    }
}
