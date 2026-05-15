package mapstudy;

import java.util.Map;
import java.util.TreeMap;

public class MyMap {
	
	public static void main(String[] args) {

		// duplicates keys are not allowed

		Map<String, Integer> pls = new TreeMap<>();

		pls.put("virat", 12);
		pls.put("rohit", 45);

		pls.put("virat", 18);
		pls.put("sachin", 10);
		pls.put("dhoni", 7);

		pls.put("sehwag", null);
		pls.put("raina", null);

         for (String key : pls.keySet()) {
			System.out.println("Key = "+key+"     values = "+pls.get(key));
		}
         
         System.out.println("\n***** by entryset() ****************");
         for (Map.Entry<String, Integer> p : pls.entrySet()) {
 			System.out.println("Key = "+p.getKey()+"     values = "+p.getValue());
		}
         
         System.out.println("\n***** by lamda exp ****************");

         pls.forEach((k,v) -> System.out.println("Key = "+k+"     values = "+v));

	}

}
