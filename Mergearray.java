package arrayprogram;

public class Mergearray {
	
	    public static void main(String[] args) {
	        int[] arr1 = {1, 2, 3};
	        int[] arr2 = {4, 5, 6,};

	        int[] mg = new int[arr1.length + arr2.length];
	        for (int i = 0; i < arr1.length; i++) {
	            mg[i] = arr1[i];
	        }
	        for (int i = 0; i < arr2.length; i++) {
	            mg[arr1.length + i] = arr2[i];
	        }
	        System.out.println("Merged array:");
	        for (int num : mg) {
	            System.out.print(num + " ");
	        }
	    }
	}
