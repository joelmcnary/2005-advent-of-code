/*
 * Created on Jan 13, 2026
 */
package jam.hobbies.advent.code.util;

import java.util.Arrays;
import java.util.List;

public class SubsetTester {

	public static void main(String[] args) {
		List<String> input = Arrays.asList(new String[] {"a", "b","c","d","e"});
		List<List<String>> allSubsets = CombinationsCalculator.allSubsets(input);
		for(List<String> subset : allSubsets) {
			System.out.printf("Subset: %s%n", String.join(",", subset));
		}
	}

}
