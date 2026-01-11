/*
 * Created on Dec 4, 2025
 */
package jam.hobbies.advent.code;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Puzzle2InvalidIds {

	public static final String TEST_DATA = "11-22,95-115,998-1012,1188511880-1188511890,222220-222224,1698522-1698528,446443-446449,38593856-38593862,565653-565659,824824821-824824827,2121212118-2121212124";
	
	public static void main(String argv[]) throws IOException {
		String input = TEST_DATA;
		if(argv.length > 0) {
			String inputFile = argv[0];
			input = Files.readString(Path.of(inputFile));
		}
		System.out.println("Sum of invalid ids is: " + FindSumOfinvalidIds(input));
	}

	private static long FindSumOfinvalidIds(String input) {
		String[] ranges = input.split(",");
		long sum = 0;
		for(String range : ranges) {
			sum += findSumOfInvalidIdsInRange(range);
		}
		return sum;
	}

	private static long findSumOfInvalidIdsInRange(String range) {
		String[] beginEnd = range.split("-");
		long begin = Long.parseLong(beginEnd[0]);
		long end = Long.parseLong(beginEnd[1]);
		return findSumOfInvalidIdsInRange(begin, end);
	}

	private static long findSumOfInvalidIdsInRange(long begin, long end) {
		long sum = 0;
		for(long i = begin; i <= end; i++) {
			if(isInvalidIdPart2(i)) {
				System.out.println("Invalid: " + i);
				sum += i;
			}
		}
		return sum;
	}

	//Invalid ids have a repeating sequence of digits.
	private static boolean isInvalidId(long id) {
		String idAsString = String.valueOf(id);
		int length = idAsString.length();
		int halfLength = length/2;
		if(length%2 == 1) {
			halfLength += 1;
		}
		return isInvalidIdAtLength(idAsString, length, halfLength);
	}

	
	//Part 2 invalid ids if the .
	//Now, an ID is invalid if it is made only of some sequence of digits repeated at least twice. 
	//So, 12341234 (1234 two times), 123123123 (123 three times), 1212121212 (12 five times), 
	//and 1111111 (1 seven times) are all invalid IDs.
	private static boolean isInvalidIdPart2(long id) {
		String idAsString = String.valueOf(id);
		int length = idAsString.length();
		for(int lengthToCheck = 1; lengthToCheck < length; lengthToCheck ++) {
			if(isInvalidIdAtLength(idAsString, length, lengthToCheck)) {
				return true;
			}
		}
		
		return false;
	}

	private static boolean isInvalidIdAtLength(String idAsString, int length, int lengthToCheck) {
		//Single digit ids are fine.
		if(length == 1) {
			return false;
		}
		//If length is not divisible by length to check, its not invalid;
		if(length % lengthToCheck != 0) {
			return false;
		}
		
		List<String> parts = new ArrayList<>();
      for (int i = 0; i < length; i += lengthToCheck) {
         int endIndex = i+lengthToCheck;
         parts.add(idAsString.substring(i, endIndex));
     }
      for(int i = 1; i < parts.size(); i++) {
      	//If we don't match, it's not invalid
      	if(!parts.get(i).equals(parts.get(i-1))) {
      		return false;
      	}
      }
		
		return true;
	}

	
}
