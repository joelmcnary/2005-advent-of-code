/*
 * Created on Jan 7, 2026
 */
package jam.hobbies.advent.code;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import jam.hobbies.advent.code.util.AugmentedMatrix;
import jam.hobbies.advent.code.util.RationalNumber;

public class AugmentedMatrixTester {

	public static List<String> M1 = Arrays.asList(new String[] {
				"0 22 0 0 23 | 45",
				"0 0 6 36 0 | 42",
				"0 22 6 0 0 | 28",
				"0 0 6 0 23 | 29",
	});

	public static List<String> M2 = Arrays.asList(new String[] {
				"1 22 0 0 23 | 45",
				"1 0 6 36 0 | 42",
				"0 22 6 0 0 | 28",
				"0 0 6 0 23 | 29",
	});

	public static List<String> M3 = Arrays.asList(new String[] {
				"0 0 1 0 1 0 | 1",
				"1 1 1 1 1 0 | 34",
				"1 0 0 1 0 1 | 30",
				"1 0 1 0 0 1 | 15",
				"1 0 1 0 1 0 | 13",
				"0 1 0 0 0 1 | 9"
	});
	
	public static List<String> M4 = Arrays.asList(new String[] {
				"2 0 -1 -1 | 5",
				"1 1 1 0 | 15",
	});

	
	public static void main(String argv[]) {

		parseMatrix(M3).toReducedRowEchelonForm2();
		
//		AugmentedMatrix m = parseMatrix(M4);
//		m = m.scaleRow(0, RationalNumber.of(2).multiplicativeInverse());
//		m = m.subtractAndReplace(m.getRows().get(1),  m.getRows().get(0));
//		System.out.println(m);
		
//		RationalNumber subtrahend = RationalNumber.of(2).multiplicativeInverse().additiveInverse();
//		RationalNumber test = RationalNumber.of(0).subtract(subtrahend);
//		System.out.println(subtrahend);
//		System.out.println(test);
	}

	
	private static AugmentedMatrix parseMatrix(List<String> input) {
		String firstRow = input.get(0);
		List<Integer> coefficients = new ArrayList<>();
		RationalNumber sum = parseMatrixRow(firstRow, coefficients);
		List<String> varNames = new ArrayList<>();
		for (int index = 0; index < coefficients.size(); index++) {
			varNames.add(String.valueOf((char) ('a' + index)));
		}
		AugmentedMatrix m = new AugmentedMatrix(varNames);
		for (String inputRow : input) {
			sum = parseMatrixRow(inputRow, coefficients);
			Map<String, Integer> rowData = new HashMap<>();
			for (int index = 0; index < varNames.size(); index++) {
				rowData.put(String.valueOf((char) ('a' + index)), coefficients.get(index));
			}
			m.addRow(rowData, sum);
		}
		return m;
	}

	private static RationalNumber parseMatrixRow(String inputRow, List<Integer> coefficients) {
		String[] coefficientValsSum = inputRow.split("\\|");
		String coefficientVals = coefficientValsSum[0];
		RationalNumber sum = RationalNumber.of(Integer.valueOf(coefficientValsSum[1].strip()));

		coefficients.clear();
		coefficients.addAll(Arrays.asList(coefficientVals.split(" ")).stream().map(str -> Integer.valueOf(str))
				.collect(Collectors.toList()));

		return sum;
	}
}
