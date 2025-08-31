package com.all;

public class Extra {

	public static void main(String[] args) {

		int num = 125364;

		int odd = 0;
		int even = 0;

		while (num > 0) {

			int rem = num % 10;

			if (rem % 2 == 0) {
				even++;
				System.out.println(rem);

			} else {
				odd++;
				System.out.println(rem);

			}
			num = num / 10;
		}

		System.out.println(odd);

		System.out.println(even);

	}
}
