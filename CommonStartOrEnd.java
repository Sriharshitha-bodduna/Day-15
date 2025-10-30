package com.codegnan.arrays;

public class CommonStartOrEnd {
		    public static boolean commonStartOrEnd(int[] a, int[] b) {
		        // Check if either array is empty
		        if (a == null || b == null || a.length == 0 || b.length == 0) {
		            return false;
		        }

		        // Check if they start or end at the same stop
		        return (a[0] == b[0]) || (a[a.length - 1] == b[b.length - 1]);
		    }

		    public static void main(String[] args) {
		        int[] a1 = {1, 2, 3};
		        int[] b1 = {7, 3};
		        System.out.println(commonStartOrEnd(a1, b1));  // true

		        int[] a2 = {1, 2, 3};
		        int[] b2 = {7, 3, 2};
		        System.out.println(commonStartOrEnd(a2, b2));  // false

		        int[] a3 = {1, 2, 3};
		        int[] b3 = {1, 3};
		        System.out.println(commonStartOrEnd(a3, b3));  // true
		    }
	}