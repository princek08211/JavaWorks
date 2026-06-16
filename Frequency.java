
import java.util.Scanner;

public class Frequency {

          void countfrequency(int arr[]) {
        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == -1)
                continue;

            int count = 1;

            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                    arr[j] = -1;
                }
            }

            System.out.println(arr[i] + " occurs " + count + " times");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
         Frequency obj=new Frequency();
         
       obj. countfrequency(arr);

        sc.close();
    }
}