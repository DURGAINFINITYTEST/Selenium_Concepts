package com.all;

public class another {

	public static void main(String[] args) {

		String name = "infosys";

		for (int i = name.length() - 1; i >= 0; i--) {
			System.out.print(name.charAt(i));
		}

		StringBuffer obj = new StringBuffer(name);
		StringBuffer n = obj.reverse();
		System.out.println();
		System.out.println(n);

		String na = "durga parsad katakatla k";
		String arr[] = na.split("\\s+");
		String reverse = null;

		for (String one : arr) {

			reverse = one + " " + reverse;

		}
		System.out.println(reverse);

		String nl = "durga praad jdjkoj njdj jdhoc";

		System.out.println(nl.indexOf("aad"));

	}

}
