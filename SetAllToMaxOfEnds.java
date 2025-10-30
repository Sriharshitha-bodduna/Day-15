package com.codegnan.arrays;

import java.util.Arrays;

public class SetAllToMaxOfEnds {
	
		    public static int[] setAllToMax(int[] marks) {
		        // Handle edge cases
		        if (marks == null || marks.length == 0) {
		            return marks;
		        }

		        // Find the maximum between the first and last element
		        int max = Math.max(marks[0], marks[marks.length - 1]);

		        // Set all elements to this maximum value
		        for (int i = 0; i < marks.length; i++) {
		            marks[i] = max;
		        }

		        return marks;
		    }

		    public static void main(String[] args) {
		        int[] a1 = {1, 2, 3};
		        System.out.println(Arrays.toString(setAllToMax(a1)));  // [3, 3, 3]

		        int[] a2 = {11, 5, 9};
		        System.out.println(Arrays.toString(setAllToMax(a2)));  // [11, 11, 11]

		        int[] a3 = {2, 11, 20};
		        System.out.println(Arrays.toString(setAllToMax(a3)));  // [20, 20, 20]
		    }

	}