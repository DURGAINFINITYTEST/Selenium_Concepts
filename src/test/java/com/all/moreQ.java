package com.all;

public class moreQ {

	public static void main(String[] args) {

		String name = "madam";
		String original = name;

		String reverse = "";
		char[] c = name.toCharArray();

		for (char one : c) {
			reverse = one + reverse;
		}

		if (original.equals(reverse)) {
			System.out.println("this is palindrome number");
		} else {
			System.out.println("this is not palindrome number");
		}

		String nm = "durga prasad";
		nm = nm.toLowerCase();

		int vowel = 0;
		int consonents = 0;
		char[] l = nm.toCharArray();

		for (char k : l) {

			if (k >= 'a' && k <= 'z') {

				if (k == 'a' || k == 'e' || k == 'i' || k == 'o' || k == 'u') {

					vowel++;

				}
			}
		}
		System.out.println(vowel);

		String rev = "";

		String word = "Java is fun";

		String[] a = word.split("\\s+");

		for (String one : a) {
			StringBuffer sb = new StringBuffer(one);
			rev = rev + sb.reverse() + " ";

		}

		System.out.println(rev);

		int[] numbers = { 12, 35, 1, 10, 34, 1 };

		int max = Integer.MIN_VALUE;
		int secondMax = Integer.MIN_VALUE;

		for (int num : numbers) {
			if (num > max) {

				max = num;

			} else if (num > secondMax && num != max) {

				secondMax = num;
			}
		}

		System.out.println(secondMax);

		int[] arr = { 1, 2, 4, 5 };

		for (int i = 1; i <= arr.length; i++) {

		}

	}

}
