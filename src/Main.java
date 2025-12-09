import java.util.*;
public class Main {
    public static int[][] createArray(int n) {
        Random r = new Random();
        int[][] arr = new int[n][8];
        for (int i = 0; i < n; i++) {
            Set<Integer> used = new HashSet<>();
            for (int j = 0; j < 8; j++) {
                int x;
                do {
                    x = r.nextInt(51);
                } while (used.contains(x));
                used.add(x);
                arr[i][j] = x;
            }
        }
        return arr;
    }
    public static void display2D(int[][] arr) {
        for (int[] row : arr) {
            for (int v : row) System.out.print(v + " ");
            System.out.println();
        }
    }
    public static int[] to1D(int[][] arr) {
        int[] one = new int[arr.length * arr[0].length];
        int k = 0;
        for (int[] row : arr) {
            for (int v : row) one[k++] = v;
        }
        return one;
    }
    public static void bubbleSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
    public static void fillBack(int[][] arr, int[] one) {
        int k = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = one[k++];
            }
        }
    }
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int[][] arr = createArray(n);
        display2D(arr);
        int[] one = to1D(arr);
        bubbleSort(one);
        fillBack(arr, one);
        System.out.println();
        display2D(arr);
    }
}