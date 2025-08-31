package com.all;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

public class DuplicateCharMap {
	public static void main(String[] args) {

		String n = "durgaprasad";
		n = n.toLowerCase();

		Map<Character, Integer> map1 = new LinkedHashMap<>();
		for (char c : n.toCharArray()) {
			map1.put(c, map1.getOrDefault(c, 0) + 1);

		}

		for (Entry<Character, Integer> entry : map1.entrySet()) {

			if (entry.getValue() > 1) {
				System.out.println(entry.getKey() + " " + entry.getValue());
			}

		}

		String name = "durga prasad k katakatla pra sai mani naveen akhil";

		String arr[] = name.split("\\s+");
		int count = 0;

		for (String one : arr) {
			count++;

		}
		System.out.println(count);

	}

}
