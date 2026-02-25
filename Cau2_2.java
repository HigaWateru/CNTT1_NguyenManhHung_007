// Bai 2 Phan 2
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("n = ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i < n; i++) arr[i] = sc.nextInt();
        int max = 0, count = 1, maxPosL = 0;
        int l = 0;
        while(l < n - 1) {
            count = 1;
            int r = l + 1, kc = arr[r] - arr[l];
            while(arr[r] - arr[r - 1] == kc) {
                count++;
                r++;
            }
            if(count > max) {
                max = count;
                maxPosL = l;
                l += count;
            }
        }
        System.out.println("Độ dài: " + max);
        for(int i = 1; i <= max; i++) System.out.print(arr[maxPosL + i - 1] + " ");
    }
}
