/*
 * Created on Dec 4, 2025
 */
package jam.hobbies.advent.code;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

import jam.hobbies.advent.code.util.ModuloInteger;

public class Puzzle1Password {

	public final static List<String> TEST_LINES = Arrays.asList(new  String[] {
				"L68",
				"L30",
				"R48",
				"L5",
				"R60",
				"L55",
				"L1",
				"L99",
				"R14",
				"L82"
	});

	
	public final static List<String> TEST_LINES2 = Arrays.asList(new  String[] {
				"L50",
				"L300",
				"R100",
				"R50",
				"L50",
				"L500",
	});

	
	public static void main(String argv[]) throws IOException {
		List<String> input = TEST_LINES2;
		if(argv.length > 0) {
			String inputFile = argv[0];
			input = Files.readAllLines(Path.of(inputFile));
		}
		System.out.println("Password is: " + analyzeInput(input));
		System.out.println("Password following protocol 0x434C49434B is: " + analyze434C49434BInput(input));
	}


	private static int analyze434C49434BInput(List<String> input) {
		int passwordCounter = 0;
		ModuloInteger modInt = new ModuloInteger(50, 100);
		for(String instruction : input) {
			char direction = instruction.charAt(0);
			int magnitude = Integer.parseInt(instruction.substring(1));
			if(direction == 'L') {
				magnitude *= -1;
			}
			passwordCounter += modInt.addValue(magnitude);
			if(modInt.getCurrentValue() == 0) {
				++passwordCounter;
			}
		}
		return passwordCounter;
	}


	private static int analyzeInput(List<String> input) {
		int passwordCounter = 0;
		ModuloInteger modInt = new ModuloInteger(50, 100);
		for(String instruction : input) {
			char direction = instruction.charAt(0);
			int magnitude = Integer.parseInt(instruction.substring(1));
			if(direction == 'L') {
				magnitude *= -1;
			}
			modInt.addValue(magnitude);
			if(modInt.getCurrentValue() == 0) {
				++passwordCounter;
			}
		}
		return passwordCounter;
	}
	

}
