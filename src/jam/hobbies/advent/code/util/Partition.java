/*
 * Created on Dec 18, 2025
 */
package jam.hobbies.advent.code.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class Partition {

	private Map<Integer, Integer> rootCounts;
	
	public Partition(List<Integer> roots) {
		rootCounts = new HashMap<>();
		for(Integer root : roots) {
			Integer count = rootCounts.get(root);
			if(count == null) {
				count = Integer.valueOf(0);				
			}
			rootCounts.put(root, Integer.valueOf(count.intValue() + 1));
		}
	}
	
	public List<Integer> getCanonicalForm(){
		List<Integer> retVal = new ArrayList<>();
		List<Integer> keys = new ArrayList<>(rootCounts.keySet());
		Collections.sort(keys);
		Collections.reverse(keys);
		for(Integer root : keys) {
			Integer count = rootCounts.get(root);
			for(int index = 0; index < count.intValue(); index++) {
				retVal.add(root);
			}
		}
		return retVal;
	}
	
	public int getNumberOfAnagrams() {
		Collection<Integer> counts = rootCounts.values();
		int sum = 0;
		for(Integer count : counts) {
			sum += count.intValue();
		}
		int totalAnagrams = CombinationsCalculator.factorial(sum);
		for(Integer count : counts) {
			totalAnagrams /= CombinationsCalculator.factorial(count.intValue());
		}
		return totalAnagrams;
		
	}
		
	//Wrap the Integer so that .equals uses
	//object identity, not integer values
	private static class AnagrammableInteger {
		private final Integer number;
		public AnagrammableInteger(Integer num){
			number = num;
		}
		
		static List<AnagrammableInteger> ofList(List<Integer> input){
			List<AnagrammableInteger> retVal = new ArrayList<>();
			for(Integer i : input) {
				retVal.add(new AnagrammableInteger(i));
			}
			return retVal;
		}
		
		static List<Integer> decompose(List<AnagrammableInteger> input){
			List<Integer> retVal = new ArrayList<>();
			for(AnagrammableInteger i : input) {
				retVal.add(i.number);
			}
			return retVal;
		}
	}
	
	public List<List<Integer>> getAllAnagrams(){
		List<AnagrammableInteger> start = AnagrammableInteger.ofList(this.getCanonicalForm());
		List<List<AnagrammableInteger>> allAnagrams = this.anagramList(start);
		List<List<Integer>> retVal = new ArrayList<>();
		for(List<AnagrammableInteger> anagram : allAnagrams) {
			retVal.add(AnagrammableInteger.decompose(anagram));
		}
		
		return retVal;
	}

	private List<List<AnagrammableInteger>> anagramList(List<AnagrammableInteger> list) {
		Set<Integer> seenValues = new HashSet<>();
		if(list.size() == 1) {
			return List.of(list);
		}
		List<List<AnagrammableInteger>> retVal = new ArrayList<>();
		for(int y = 0; y < list.size(); y++) {
			AnagrammableInteger value = list.get(y);
			if(!seenValues.contains(value.number)) {
				seenValues.add(value.number);
				List<AnagrammableInteger> remaining = new ArrayList<>(list);
				remaining.remove(value);
				List<List<AnagrammableInteger>> remainingAnagrams = this.anagramList(remaining);
				for(List<AnagrammableInteger> subAnagram : remainingAnagrams) {
					List<AnagrammableInteger> anagramPrime = new ArrayList<>();
					anagramPrime.add(value);
					anagramPrime.addAll(subAnagram);
					retVal.add(anagramPrime);
				}				
			}
		}
		return retVal;
	}

	public String getCanonicalPlusString() {
		List<Integer> canonicalForm = this.getCanonicalForm();
		List<String> partitionParts = canonicalForm.stream().map(s -> String.valueOf(s)).collect(Collectors.toList());
		return String.format("(%s)", String.join(" + ", partitionParts));		
	}
	
	public String toString() {
		List<String> formattedRootCounts = new ArrayList<>();
		List<Integer> keys = new ArrayList<>(rootCounts.keySet());
		Collections.sort(keys);
		Collections.reverse(keys);
		for(Integer root : keys) {
			Integer count = rootCounts.get(root);
			formattedRootCounts.add(String.format("%d^%d", root, count));
		}
		return String.format("(%s)", String.join(", ", formattedRootCounts));		
	}
}