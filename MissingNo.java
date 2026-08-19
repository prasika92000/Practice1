public class MissingNo {
    public static void main(String[] args) {
        int[] arr =  {1, 2, 3, 5};
        int n = arr.length + 1;
        int expectedSum = n * (n + 1) / 2;
        int actualSum = 0;
        for (Integer num : arr){
             actualSum = actualSum + num;
        }

        int missingNo = expectedSum - actualSum;
        System.out.println(missingNo);


    }
}



/* int[] arr = {1, 2, 3, 5};

List<Integer> list = new ArrayList<>();

for (int num : arr) {
    list.add(num);
}

// Find maximum
int max = arr[0];

for (int i = 0; i < arr.length; i++) {
    if (arr[i] > max) {
        max = arr[i];
    }
}

System.out.println("Maximum = " + max);

// Find missing number
for (int i = 1; i <= max; i++) {
    if (!list.contains(i)) {
        System.out.println("Missing number = " + i);
    }
} */