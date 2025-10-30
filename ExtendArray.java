package com.codegnan.arrays;

import java.util.Arrays;

public class ExtendArray {
		    public static int[] extendAndKeepLast(int[] arr) {
		        // Handle edge cases
		        if (arr == null || arr.length == 0) {
		            return new int[0];
		        }

		        // Create a new array double the size
		        int[] result = new int[arr.length * 2];

		        // Set the last element to match the last element of the original array
		        result[result.length - 1] = arr[arr.length - 1];

		        return result;
		    }

		    public static void main(String[] args) {
		        int[] a1 = {4, 5, 6};
		        System.out.println(Arrays.toString(extendAndKeepLast(a1)));  
		        // [0, 0, 0, 0, 0, 6]

		        int[] a2 = {1, 2};
		        System.out.println(Arrays.toString(extendAndKeepLast(a2)));  
		        // [0, 0, 0, 2]

		        int[] a3 = {3};
		        System.out.println(Arrays.toString(extendAndKeepLast(a3)));  
		        // [0, 3]
		    }

	}