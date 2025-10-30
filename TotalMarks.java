package com.codegnan.arrays;

public class TotalMarks {
		    public static int totalMarks(int[] marks) {
		        // Handle edge cases
		        if (marks == null || marks.length == 0) {
		            return 0;
		        }

		        int sum = 0;
		        // Add up all the marks
		        for (int mark : marks) {
		            sum += mark;
		        }

		        return sum;
		    }

		    public static void main(String[] args) {
		        int[] m1 = {1, 2, 3};
		        System.out.println(totalMarks(m1));  // 6

		        int[] m2 = {5, 11, 2};
		        System.out.println(totalMarks(m2));  // 18

		        int[] m3 = {7, 0, 0};
		        System.out.println(totalMarks(m3));  // 7
		    }

	}