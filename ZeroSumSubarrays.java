import java.util.HashMap;
import java.util.ArrayList;

public class ZeroSumSubarrays {

    public static void main(String[] args) {

        int[] arr = {1, 2, -3, 3, -1, 2};

        HashMap<Integer, ArrayList<Integer>> map = new HashMap<>();

        int sum = 0;

        map.put(0, new ArrayList<>());

        map.get(0).add(-1);

        for (int i = 0; i < arr.length; i++) {

            sum += arr[i];

            if (map.containsKey(sum)) {

                for (int index : map.get(sum)) {

                    System.out.println(
                        "Subarray: " + (index + 1) + " to " + i
                    );
                }
            }

            if (!map.containsKey(sum)) {
                map.put(sum, new ArrayList<>());
            }

            map.get(sum).add(i);
        }
    }
}