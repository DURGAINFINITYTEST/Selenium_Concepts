package com.all;

import java.util.LinkedHashMap;
import java.util.Map;

public class Char {

	public static void main(String[] args) {

		String name = "durga prasad";

		Map<Character, Integer> map = new LinkedHashMap<>();

		for (char c : name.toCharArray()) {
			map.put(c, map.getOrDefault(c, 0) + 1);
		}

		for (Map.Entry<Character, Integer> enrty : map.entrySet()) {
			if (enrty.getValue() == 1) {
				System.out.println(enrty.getKey() + "  this is non repitative character");
			}

		}

	}

}
