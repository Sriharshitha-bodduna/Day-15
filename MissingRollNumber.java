package com.codegnan.arrays;

public class MissingRollNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        // Test cases
		        int[] arr1 = {1, 2, 4, 5};
		        int[] arr2 = {2, 3, 5, 6};
		        int[] arr3 = {10, 11, 13, 14};

		        System.out.println("Missing number: " + findMissingNumber(arr1));
		        System.out.println("Missing number: " + findMissingNumber(arr2));
		        System.out.println("Missing number: " + findMissingNumber(arr3));
		    }

		    public static int findMissingNumber(int[] arr) {
		        int n = arr.length;
		        
		        // Since roll numbers are consecutive, find the expected sum
		        int first = arr[0];
		        int last = arr[n - 1];
		        int expectedSum = (last * (last + 1)) / 2 - ((first - 1) * first) / 2;

		        // Find the actual sum of given numbers
		        int actualSum = 0;
		        for (int num : arr) {
		            actualSum += num;
		        }

		        // The difference gives the missing number
		        return expectedSum - actualSum;
		    }

	}