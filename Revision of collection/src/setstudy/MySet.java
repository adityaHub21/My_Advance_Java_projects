package setstudy;

import java.util.Set;
import java.util.TreeSet;

public class MySet {
	
	public static void main(String[] args) {

		// List - I : ArrayList C , LinkedList C , vector

		Set<Integer> nums = new TreeSet<>();

		nums.add(3);
		//nums.add(null);
		nums.add(1);
		nums.add(4);
		//nums.add(null);
		nums.add(2);
		nums.add(5);
		nums.add(4);

		System.out.println("***** TreeSet iteration ***********");

		for (Integer i : nums) {
			System.out.println(i);
		}
		
	}	

}
