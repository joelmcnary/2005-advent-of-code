/*
 * Created on Dec 28, 2025
 */
package jam.hobbies.advent.code.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CombinationsCalculator {

	public static int factorial(int x) {
		if (x == 1) {
			return 1;
		} else {
			return x * factorial(x - 1);
		}
	}

	public static int choose(int x, int y) {
		if (y == x || y == 0) {
			return 1;
		}
		if (y > x) {
			return 0;
		}
		if (y < 0) {
			return 0;
		}

		int num = factorial(x);
		num /= factorial(y);
		num /= factorial(x - y);
		return num;
	}

	
	public static <T> List<List<T>> chooseWithPermuitations(List<T> set, int num) {
		if (num == 0) {
			return Collections.emptyList();
		}
		boolean inversed = num > set.size() / 2;
		if (inversed) {
			num = set.size() - num;
		}

		List<List<T>> retVal = new ArrayList<>();
		for (T object : set) {
			List<T> subset = new ArrayList<>(set);
			subset.remove(object);
			if (num == 1) {
				retVal.add(List.of(object));
			} else {
				for (List<T> choices : choose(subset, num - 1)) {
					List<T> choice = new ArrayList<>();
					choice.add(object);
					choice.addAll(choices);
					retVal.add(choice);
				}
			}
		}

		if (inversed) {
			List<List<T>> keep = new ArrayList<>();
			for (List<T> discard : retVal) {
				List<T> kept = new ArrayList<>(set);
				kept.removeAll(discard);
				keep.add(kept);
			}
			retVal = keep;
		}
		return retVal;

	}

	
	public static <T> List<List<T>> choose(List<T> set, int num) {
		List<List<T>> retVal = new ArrayList<>();
		int subsets = (int)Math.pow(2, set.size()) -1;
		int strLen = Integer.toBinaryString(subsets).length();
		for(int index = 0; index <= subsets; index++) {
			String binString = Integer.toBinaryString(index);
			while(binString.length() < strLen) {
				binString = "0" + binString;
			}
			List<T> test = new ArrayList<>();
			for(int c = 0; c < binString.length(); c++) {
				if(binString.charAt(c) == '1') {
					test.add(set.get(c));
				}
			}
			if(test.size() == num) {
				retVal.add(test);
			}
		}
		return retVal;

	}

	public static <T> List<List<T>> permutations(List<T> set) {
		if(set.isEmpty()) {
			return Collections.emptyList();
		}
		List<List<T>> retVal = new ArrayList<>();
		for (T object : set) {
			List<T> subset = new ArrayList<>(set);
			subset.remove(object);
			if (subset.isEmpty()) {
				retVal.add(List.of(object));
			} else {
				for (List<T> subpermutation : permutations(subset)) {
					List<T> permutation = new ArrayList<>();
					permutation.add(object);
					permutation.addAll(subpermutation);
					retVal.add(permutation);
				}
			}
		}
		
		return retVal;
	}

	public static <T> List<List<T>> allSubsets(List<T> set) {
		List<List<T>> retVal = new ArrayList<>();
		for(int index = 0; index <= set.size(); index++) {
			retVal.addAll(choose(set, index));
		}
		return retVal;
	}
	
}
