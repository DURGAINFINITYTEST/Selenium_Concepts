package com.all;

import java.io.BufferedReader;
import java.io.FileReader;

public class ReadFileExample {
	public static void main(String[] arg) throws Exception {
		String file = "C:\\Users\\katak\\OneDrive\\Desktop\\new.txt";

		BufferedReader bf = new BufferedReader(new FileReader(file));

		while (bf.readLine() != null) {
			System.out.println(bf.readLine());
		}

		int[] numbers = { 10, 50, 60, 12, 85, 74, 45, 95, 56 };

		int first = Integer.MAX_VALUE;
		int second = Integer.MAX_VALUE;

		for (int num : numbers) {

			if (num < first) {
				second = first;
				first = num;
			} else if (num < second && num != first) {
				second = num;
			}

		}

		System.out.println(first + " " + second);
		System.out.println("product value " + first * second);

		int[] num = { 10, 50, 60, 12, 85, 74, 45, 95, 56 };

		int max = Integer.MIN_VALUE;
		int min = Integer.MAX_VALUE;

		for (int oneByOne : num) {
			if (oneByOne > max) {
				max = oneByOne;
			}

			if (oneByOne < min) {
				min = oneByOne;

			}
		}

		System.out.println(min);
		System.out.println(max);

	}

}
