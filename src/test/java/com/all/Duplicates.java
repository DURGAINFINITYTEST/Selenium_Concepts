package com.all;

import java.util.LinkedHashMap;
import java.util.Map;

public class Duplicates {

	public static void main(String[] args) {

		String line = "durga prasad k prasad mani babu durga k";

		String[] list = line.split("\\s+");
		System.out.println(list.length);

		Map<String, Integer> map = new LinkedHashMap<>();

		for (String oneByOne : list) {

			map.put(oneByOne, map.getOrDefault(oneByOne, 0) + 1);
		}

		for (Map.Entry<String, Integer> v : map.entrySet()) {
			if (v.getValue() > 1) {
				System.out.println(v.getKey() + " " + v.getValue());
			}

		}
	}

}
