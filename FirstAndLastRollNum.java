package com.codegnan.arrays;

import java.util.Arrays;

public class FirstAndLastRollNum {
		    public static int[] firstAndLast(int[] rolls) {
		        // Handle edge cases
		        if (rolls == null || rolls.length == 0) {
		            return new int[0];
		        }

		        // If only one element, return it twice
		        if (rolls.length == 1) {
		            return new int[]{rolls[0], rolls[0]};
		        }

		        // Create a new array with the first and last roll numbers
		        int[] result = {rolls[0], rolls[rolls.length - 1]};
		        return result;
		    }

		    public static void main(String[] args) {
		        int[] a1 = {1, 2, 3};
		        System.out.println(Arrays.toString(firstAndLast(a1)));  // [1, 3]

		        int[] a2 = {1, 2, 3, 4};
		        System.out.println(Arrays.toString(firstAndLast(a2)));  // [1, 4]

		        int[] a3 = {7, 4, 6, 2};
		        System.out.println(Arrays.toString(firstAndLast(a3)));  // [7, 2]
		    }

	}