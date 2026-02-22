package com.codegynan.Day25.program;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.TreeSet;
import java.util.Vector;

public class MainProgram {
	public static void main(String[] args) {
		HashSet hashSet = new HashSet();
		hashSet.add("Hello All");
		hashSet.add(20);
		hashSet.add(11.13);
		hashSet.add("Hi All");
		hashSet.add(44);
		hashSet.add('r');
		hashSet.add(true);
		hashSet.add("Hello");
		System.out.println("HashSet Elements: " + hashSet);
		
		LinkedHashSet linkedHashSet = new LinkedHashSet();
		linkedHashSet.add("Hello All");
		linkedHashSet.add(20);
		linkedHashSet.add(11.13);
		linkedHashSet.add("Hi All");
		linkedHashSet.add(44);
		linkedHashSet.add('r');
		linkedHashSet.add(true);
		linkedHashSet.add("Hello");
		System.out.println("LinkedHashSet Elements: " + linkedHashSet);
		
		TreeSet treeSet = new TreeSet();
		treeSet.add("A");
		treeSet.add("C");
		treeSet.add("B");
		treeSet.add("c");
		treeSet.add("b");
		treeSet.add("a");		
		System.out.println("TreeSet Elements: " + treeSet);
		
		ArrayList arrayList = new ArrayList(); 
		arrayList.add("Hello All");
		arrayList.add(20);
		arrayList.add(11.13);
		arrayList.add("Hi All");
		arrayList.add(44);
		arrayList.add('r');
		arrayList.add(true);
		arrayList.add("Hello");
		System.out.println("ArrayList Elements: " + arrayList);
		
		LinkedList linkedList = new LinkedList(); 
		linkedList.add("Hello All");
		linkedList.add(20);
		linkedList.add(11.13);
		linkedList.add("Hi All");
		linkedList.add(44);
		linkedList.add('r');
		linkedList.add(true);
		linkedList.add("Hello");
		System.out.println("LinkedList Elements: " + linkedList);
		
		Vector vector = new Vector(); 
		vector.add("Hello All");
		vector.add(20);
		vector.add(11.13);
		vector.add("Hi All");
		vector.add(44);
		vector.add('r');
		vector.add(true);
		vector.add("Hello");
		System.out.println("Vector Elements: " + vector);
	}
}
