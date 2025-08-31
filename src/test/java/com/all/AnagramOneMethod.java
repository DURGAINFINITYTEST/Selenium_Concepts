package com.all;

public class AnagramOneMethod {

	public static void main(String[] args) {

		int arra[] = { 10, 20, 50, 6, 80, 90, 50, 56 };

		int firstHighest = Integer.MIN_VALUE;

		int secondHighest = Integer.MIN_VALUE;

		for (int one : arra) {

			if (one > firstHighest) {
				secondHighest = firstHighest;
				firstHighest = one;
			} else if (one > secondHighest && one != firstHighest) {
				secondHighest = one;
			}

		}

		System.out.println(secondHighest);

		int arr[] = { 11, 20, 50, 6, 80, 90, 50, 56 };

		int high = Integer.MIN_VALUE;

		int lowest = Integer.MAX_VALUE;

		for (int one : arr) {
			if (one > high) {
				high = one;
			}

			if (one < lowest) {
				lowest = one;
			}
		}

		System.out.println(lowest);

	}
}
