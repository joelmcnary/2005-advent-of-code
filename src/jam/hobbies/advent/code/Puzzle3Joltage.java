/*
 * Created on Dec 4, 2025
 */
package jam.hobbies.advent.code;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Puzzle3Joltage {

	public static final List<String> TEST_DATA = Arrays.asList(new String[] {
				"987654321111111",
				"811111111111119",
				"234234234234278",
				"818181911112111"	});
	
	public static final String INPUT_FILE = "C:/test/AoCPuzzle3Input.txt";
	//17412
	
	public static void main(String argv[]) throws IOException {
		List<String> input = TEST_DATA;
		if(argv.length > 0) {
			String inputFile = argv[0];
			input = Files.readAllLines(Path.of(inputFile));
		} else if(new File(INPUT_FILE).exists()) {
			String inputFile = INPUT_FILE;
			input = Files.readAllLines(Path.of(inputFile));
		}
		System.out.println("Sum of joltages: " + getCombinedJoltage(input));
	}

	private static long getCombinedJoltage(List<String> input) {
		long joltage = 0;
		for(String batteryBank : input) {
			joltage += getJoltageForBank(batteryBank, 12);
		}
		return joltage;
	}

	private static long getJoltageForBank(String batteryBank, int batteriesToPower) {
		List<Character> joltageChars = new ArrayList<>();
		fillInJoltageChars(joltageChars, batteryBank, batteriesToPower);
		
		StringBuilder b = new StringBuilder();
		for(Character c : joltageChars) {
			b.append(c);
		}
		return Long.parseLong(b.toString());
	}

	private static void fillInJoltageChars(List<Character> joltageChars, String batteryBank, int batteriesToPower) {		
		if(batteryBank.length() == batteriesToPower) {
			for(int index = 0; index < batteriesToPower; index++) {
				joltageChars.add(batteryBank.charAt(index));
			}
		} else if(batteriesToPower == 0) {
			return;
		} else {
		char maxValue = getMaxValue(batteryBank.substring(0, batteryBank.length() - (batteriesToPower-1)));
		int firstIndex = batteryBank.indexOf(maxValue);
		joltageChars.add(maxValue);
		
		String leftoverBatteries = batteryBank.substring(firstIndex+1);
		fillInJoltageChars(joltageChars, leftoverBatteries, batteriesToPower-1);
		}
	}

	private static char getMaxValue(String substring) {
		char best = 0;
		for(int index = 0; index < substring.length(); index++) {
			char test = substring.charAt(index);
			if(test > best) {
				best = test;
			}
		}
		return best;
	}

	
}
