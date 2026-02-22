package com.codegynan.Day25.program;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.ListIterator;

	public class MainProgram4 {
		public static void main(String[] args) {
			HashMap hashMap = new HashMap();
			hashMap.put(101, "Hello All");
			hashMap.put(102, 'r');
			hashMap.put(true, "Hello All");
			hashMap.put('e', true);
			hashMap.put(101, "Hello All");
			hashMap.put("Hello All", 88.88);
			System.out.println("HashMap Elements: " + hashMap);
		}
	}
