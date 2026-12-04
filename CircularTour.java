import java.util.*;

public class CircularTour {

    public static int findTour(int petrol[], int distance[], int n) {

        int start = 0;
        int balance = 0;
        int deficit = 0;

        for (int i = 0; i < n; i++) {

            balance = balance + petrol[i] - distance[i];

            if (balance < 0) {
                start = i + 1;
                deficit = deficit + balance;
                balance = 0;
            }
        }

        if (balance + deficit >= 0) {
            return start;
        }

        return -1;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of petrol pumps:");
        int n = sc.nextInt();

        int[] petrol = new int[n];
        int[] distance = new int[n];

        System.out.println("Enter petrol and distance:");

        for (int i = 0; i < n; i++) {
            petrol[i] = sc.nextInt();
            distance[i] = sc.nextInt();
        }

        int result = findTour(petrol, distance, n);

        if (result == -1) {
            System.out.println("Tour is not possible");
        } else {
            System.out.println("Starting point: " + result);
        }

        sc.close();
    }
}