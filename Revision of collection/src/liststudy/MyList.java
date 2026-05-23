package liststudy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MyList {
	
	public static void main(String[] args) {

		// List - I : ArrayList C , LinkedList C , vector

		List<Integer> nums = new ArrayList<>();

		nums.add(3);
		// nums.add(null);
		nums.add(1);
		nums.add(4);
		// nums.add(null);
		nums.add(2);
		nums.add(5);
		nums.add(4);

		System.out.println("***** normal iteration ***********");

		for (Integer i : nums) {
			System.out.println(i);
		}

		System.out.println("***** sorted iteration ***********");

		Collections.sort(nums);

		for (Integer i : nums) {
			System.out.println(i);
		}

	}


}
