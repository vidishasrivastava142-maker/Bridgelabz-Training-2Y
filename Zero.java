import java.util.*;

public class ZeroSumSubarrays {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size:");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        HashMap<Integer, ArrayList<Integer>> map = new HashMap<>();

        int sum = 0;

        map.put(0, new ArrayList<>());

        map.get(0).add(-1);

        System.out.println("Zero Sum Subarrays:");

        for (int i = 0; i < n; i++) {

            sum = sum + arr[i];

            if (map.containsKey(sum)) {

                for (int start : map.get(sum)) {

                    for (int j = start + 1; j <= i; j++) {
                        System.out.print(arr[j] + " ");
                    }

                    System.out.println();
                }
            }

            if (!map.containsKey(sum)) {
                map.put(sum, new ArrayList<>());
            }

            map.get(sum).add(i);
        }

        sc.close();
    }
}