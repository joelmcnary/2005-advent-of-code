/*
 * Created on Dec 5, 2025
 */
package jam.hobbies.advent.code;

import java.awt.Point;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Puzzle6CephalapodMath {

	public static final List<String> TEST_DATA = Arrays.asList(new String[] {
				"123 328  51 64 ", 
				" 45 64  387 23 ", 
				"  6 98  215 314",
				"*   +   *   +  "
				});

	
	
	
	public static final String INPUT_FILE = "C:/test/AoCPuzzle6Input.txt";

	public static void main(String argv[]) throws IOException {
		List<String> input = TEST_DATA;
		if (argv.length > 0) {
			String inputFile = argv[0];
			input = Files.readAllLines(Path.of(inputFile));
		} else if (new File(INPUT_FILE).exists()) {
			String inputFile = INPUT_FILE;
			input = Files.readAllLines(Path.of(inputFile));
		}
		process(input);
	}

	private static void process(List<String> input) {
		
		List<List<Long>> operands = readOperandsPartTwo(input);
		List<String> operations = readOperations(input.get(input.size()-1));
				
		long total = 0;
		for(int index = 0; index < operations.size(); index++) {
			total += performCalculation(operations.get(index), operands.get(index));
		}
		
		System.out.println("Total solutions: " + total);
	}

	
	
	private static List<List<Long>> readOperandsPartTwo(List<String> input){
		List<String> operands = flipFile(input);
		for(String line:operands) {
			System.out.println(line);
		}
		List<List<Long>> retVal = new ArrayList<>();		
		List<Long> currentOperandList = new ArrayList<>();
		retVal.add(currentOperandList);
		for(String str : operands) {
			String lineValue = str.strip();
			if(lineValue.length() == 0) {
				currentOperandList = new ArrayList<>();
				retVal.add(currentOperandList);
			} else {
				currentOperandList.add(Long.valueOf(lineValue));
			}
		}
		
		return retVal;
	}

	
	private static List<String> flipFile(List<String> input) {
		List<String> retVal = new ArrayList<>();
		int width = input.get(0).length();
		Map<Point, Character> charMap = new HashMap<>();
		for(int y = 0; y < input.size()-1; y++) {
			String line = input.get(y);
			for(int x = 0; x < width; x++) {
				charMap.put(new Point(x, -y), line.charAt(x));
			}
		}
		
		for(int newY = 0; newY < width; newY++) {
			StringBuilder b = new StringBuilder("");
			for(int newX = 0; newX < input.size()-1; newX++) {
				Point mappedPoint = getTargetPoint(newX, newY);
				System.out.println(String.format("%s,%s mapped to %s", newX, newY, mappedPoint));
				Character ch = charMap.get(mappedPoint);
				b.append(ch.charValue());
			}
			retVal.add(b.toString());
		}
		return retVal;
	}

	private static Point getTargetPoint(int newX, int newY) {
		//Transformation Matrix for clockwize rotation 90 deg (270 CCW)
		//[a b] [x] - [ax + by]
		//[c d] [y] - [cx + dy]
		//a = cos(theta)  b=-sin(theta)
		//c = sin(theta) d= cos(theta)
		//a = 0  b = 1
		//c = -1 d = 0
		//ax + by = y
		//cx + dy = -x
		//new point = (y, -x)
				
		return new Point(newY, -newX);
	}

	private static List<List<Long>> readOperands(List<String> input){		
		List<List<Long>> inputs = new ArrayList<>();
		for(int index = 0; index < input.size()-1; index++) {
			inputs.add(readOperands(input.get(index)));
		}
		List<List<Long>> flippedOperands = flipOperands(inputs);
		return flippedOperands;

	}

	private static List<Long> readOperands(String string) {
		List<String> operandStrings = readStrings(string);
		List<Long> retVal = new ArrayList<>();
		for(String str : operandStrings) {
			retVal.add(Long.parseLong(str));
		}
		return retVal;
	}

	private static List<String> readOperations(String string) {
		return readStrings(string);
	}

	private static List<String> readStrings(String string) {
		List<String> retVal = new ArrayList<>();
		for(String str : List.of(string.strip().split(" "))){
			if(str.length() > 0) {
				retVal.add(str);
			}
		}
		return retVal;
	}

	private static long performCalculation(String operation, List<Long> operands) {
		if(operation.equals("*")) {
			return performMultiplication(operands);
		} else {
		return performAddition(operands);
		}
	}

	private static long performAddition(List<Long> operands) {
		long total = 0;
		for(Long operand : operands) {
			total += operand.longValue();
		}
		return total;
	}

	private static long performMultiplication(List<Long> operands) {
		long total = 1;
		for(Long operand : operands) {
			total *= operand.longValue();
		}
		return total;
	}

	private static List<List<Long>> flipOperands(List<List<Long>> inputs) {
		List<List<Long>> retVal = new ArrayList<>();
		int numProblems = inputs.get(0).size();
		for(int problemNumber = 0; problemNumber < numProblems; problemNumber++) {
			retVal.add(new ArrayList<>());
		}
		for(List<Long> operandList : inputs) {
			for(int problemNumber = 0; problemNumber < numProblems; problemNumber++) {
				retVal.get(problemNumber).add(operandList.get(problemNumber));
			}			
		}
		
		return retVal;
	}
}
