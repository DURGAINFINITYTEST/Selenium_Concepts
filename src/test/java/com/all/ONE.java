package com.all;

import java.util.LinkedHashMap;
import java.util.Map;

public class ONE {

	public static void main(String[] args) {

		String report = "Test automation is fun. Automation with Java is powerful! Fun fun test.";

		report = report.replaceAll("[^a-zA-Z ]", "  ").toLowerCase();

		String[] listOfWords = report.split("\\s+");

		Map<String, Integer> map = new LinkedHashMap<>();

		for (String one : listOfWords) {
			map.put(one, map.getOrDefault(one, 0) + 1);

		}

		for (Map.Entry<String, Integer> list : map.entrySet()) {
			if (list.getValue() > 1) {

				System.out.println(list.getKey() + "  " + list.getValue());

			}
		}

	}

}
