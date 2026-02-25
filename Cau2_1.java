// Cau 2 Phan 1
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] count = new int[1000000];
        System.out.print("n = ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            count[arr[i]]++;
        }
        for(int i = 0; i < n; i++) {
            if(count[arr[i]] > 1) {
                for (int j = i; j < n - 1; j++) arr[j] = arr[j + 1];
                arr[n - 1] = 0;
                n--;
                i--;
            }
        }
        if(arr.length <= 0) System.out.print("Số lượng phần tử không thể nhỏ hơn 0");
        else for(int x = 0; x < n; x++) System.out.print(arr[x] + " ");
    }
}