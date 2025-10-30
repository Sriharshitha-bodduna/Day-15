package com.codegnan.arrays;

import java.util.Arrays;

public class RotateLeft {
		    public static int[] rotateLeft(int[] ids) {
		        // Handle edge cases
		        if (ids == null || ids.length == 0) {
		            return ids;
		        }

		        // Store the first element
		        int first = ids[0];

		        // Shift all elements to the left by one
		        for (int i = 0; i < ids.length - 1; i++) {
		            ids[i] = ids[i + 1];
		        }

		        // Move the first element to the end
		        ids[ids.length - 1] = first;

		        return ids;
		    }

		    public static void main(String[] args) {
		        int[] a1 = {1, 2, 3};
		        System.out.println(Arrays.toString(rotateLeft(a1)));  // [2, 3, 1]
		        int[] a2 = {5, 11, 9};
		        System.out.println(Arrays.toString(rotateLeft(a2)));  // [11, 9, 5]
		        int[] a3 = {7, 0, 0};
		        System.out.println(Arrays.toString(rotateLeft(a3)));  // [0, 0, 7]
		    }

	}