import java.util.*;
public class Main {
    public static boolean checkTriplets(int i, int j, int k, int[] arr) {
        if (i == j || j == k || i == k) return false;  
        return (arr[i] + arr[j] + arr[k] == 0);
    }

    public static boolean isDuplicate(int[][] triplets, int count, int[] triplet) {
        for (int i = 0; i < count; i++) {
            if (triplets[i][0] == triplet[0] &&
                triplets[i][1] == triplet[1] &&
                triplets[i][2] == triplet[2]) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        
        int maxTriplets = n * n * n;
        int[][] foundTriplets = new int[maxTriplets][3];
        int count = 0;

        System.out.println("Triplets that sum to zero:");

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a.length; j++) {
                for (int k = 0; k < a.length; k++) {
                    if (checkTriplets(i, j, k, a)) {
                        int[] triplet = {a[i], a[j], a[k]};
                        Arrays.sort(triplet);  // soro avoid duplicateke  0]1, 0, 1]

                        if (!isDuplicate(foundTriplets, count, triplet)) {
                            foundTriplets[count][0] = triplet[0];
                            foundTriplets[count][1] = triplet[1];
                            foundTriplets[count][2] = triplet[2];
                            count++;

                            System.out.println(Arrays.toString(triplet));
                        }
                    }
                }
            }
        }

        if (count == 0) {
            System.out.println("No triplets found.");
        }
    }
}
