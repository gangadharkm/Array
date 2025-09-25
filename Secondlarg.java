
package arrayprogram;

import java.util.Scanner;

public class Secondlarg {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array:");
        int n = sc.nextInt();
        int[] x = new int[n];
        
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            x[i] = sc.nextInt();
        }

        int sl = getSecondLargest(x);
        System.out.println("Second largest element is: " + sl);
    }

    private static int getSecondLargest(int[] ar) {
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int i = 0; i < ar.length; i++) {
            if (ar[i] > largest) {
                secondLargest = largest;
                largest = ar[i];
            } else if (ar[i] > secondLargest && ar[i] != largest) {
                secondLargest = ar[i];
            }
        }

        if (secondLargest == Integer.MIN_VALUE) {
            System.out.println("No second largest element found (all elements may be equal).");
            return -1;  // or throw exception
        }
        return secondLargest;
    }
}
