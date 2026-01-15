package h3;

import java.util.Arrays;

public class H3_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a1 = { 3, 1, 2, 9, 5 };
        int[] a2 = { 5, -1, 5, 0 };
        int[] a3 = { };
        int[] a4 = { 7 };

        System.out.println(Arrays.toString(mergeSort(a1)));
        System.out.println(Arrays.toString(mergeSort(a2)));
        System.out.println(Arrays.toString(mergeSort(a3)));
        System.out.println(Arrays.toString(mergeSort(a4)));
	}

	public static int[] mergeSort(int[] a) {
		
		
		if(a.length <= 1) return a;
		
		else {
			int mid = a.length/2;
			
			int[] leftA = new int[mid];
			int[] rightA = new int[a.length - mid];
			
			for(int i = 0; i < leftA.length; i++) {
				leftA[i] = a[i];
			}
			for(int j = 0; j < rightA.length; j++) {
				rightA[j] = a[mid + j];
			}
			int[] sortedLeft = mergeSort(leftA);
			int[] sortedRight = mergeSort(rightA);
			
			return merge(sortedLeft, sortedRight);
		}
	}
	
	
	public static int[] merge(int[] leftA, int[] rightA) {
		int[] result = new int[leftA.length + rightA.length];
		
		int i = 0;
		int j = 0;
		int k = 0;
		
		while(i < leftA.length && j < rightA.length) {
			
			if(leftA[i] <= rightA[j]) {
				result[k] = leftA[i];
				i++;
			}else {
				result[k] = rightA[j];
				j++;
			}
			k++;
		}
		
			while(i < leftA.length) {
				result[k] = leftA[i];
				i++;
				k++;
			}
			
			while(j < rightA.length) {
				result[k] = rightA[j];
				j++;
				k++;
			}
			return result;
		
	}
}
