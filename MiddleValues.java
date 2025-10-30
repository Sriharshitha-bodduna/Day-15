package com.codegnan.arrays;

import java.util.Arrays;

public class MiddleValues { 
		    public static int[] middleValues(int[] a, int[] b) {
		        // Assuming both arrays have at least 3 elements
		        int[] result = new int[2];

		        // Get the middle element from each array (index 1 for 3 elements)
		        result[0] = a[1];
		        result[1] = b[1];

		        return result;
		    }

		    public static void main(String[] args) {
		        int[] a1 = {1, 2, 3};
		        int[] b1 = {4, 5, 6};
		        System.out.println(Arrays.toString(middleValues(a1, b1)));  // [2, 5]

		        int[] a2 = {7, 7, 7};
		        int[] b2 = {3, 8, 0};
		        System.out.println(Arrays.toString(middleValues(a2, b2)));  // [7, 8]

		        int[] a3 = {5, 2, 9};
		        int[] b3 = {1, 4, 5};
		        System.out.println(Arrays.toString(middleValues(a3, b3)));  // [2, 4]
		    }

	}