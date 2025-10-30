package com.codegnan.arrays;

public class SecondHighestScore {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        // Test cases
		        int[] scores1 = {50, 75, 100, 25};
		        int[] scores2 = {120, 80, 90, 60};
		        int[] scores3 = {33, 45, 67, 67, 21};

		        System.out.println("Second highest score: " + findSecondHighest(scores1));
		        System.out.println("Second highest score: " + findSecondHighest(scores2));
		        System.out.println("Second highest score: " + findSecondHighest(scores3));
		    }

		    public static int findSecondHighest(int[] arr) {
		        // Initialize highest and second highest
		        int highest = Integer.MIN_VALUE;
		        int secondHighest = Integer.MIN_VALUE;

		        for (int num : arr) {
		            if (num > highest) {
		                // Update both highest and second highest
		                secondHighest = highest;
		                highest = num;
		            } else if (num > secondHighest && num < highest) {
		                // Update only second highest if less than highest
		                secondHighest = num;
		            }
		        }

		        // Handle case where all numbers are the same
		        if (secondHighest == Integer.MIN_VALUE) {
		            System.out.println("No distinct second highest score found.");
		            return -1;
		        }

		        return secondHighest;
		    }

	}