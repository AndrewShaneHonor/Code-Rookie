import java.util.Scanner;

public class Main2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int k = sc.nextInt();
        int minOperations = Integer.MAX_VALUE;
        boolean possible = false;

        for (int i = 0; i < n; i++) {
            int target = arr[i];
            int operations = 0;
            boolean valid = true;
            for (int j = 0; j < n; j++) {
                int diff = Math.abs(arr[j] - target);

                if (diff % k != 0) {
                    valid = false;
                    break;
                }
                operations = operations + (diff / k);
            }
            if (valid) {
                possible = true;
                if (operations < minOperations) {
                    minOperations = operations;
                }
            }
        }
        if (possible) {
            System.out.println(minOperations);
        } else {
            System.out.println(-1);
        }
    }
}