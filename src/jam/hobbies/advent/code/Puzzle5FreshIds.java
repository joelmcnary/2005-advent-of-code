/*
 * Created on Dec 5, 2025
 */
package jam.hobbies.advent.code;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

import jam.hobbies.advent.code.util.Range;

public class Puzzle5FreshIds {

	public static final List<String> TEST_DATA = Arrays.asList(new String[] {
				"3-5",
				"10-14",
				"16-20",
				"12-18",
				"",
				"1",
				"5",
				"8",
				"11",
				"17",
				"32", });

	public static final String INPUT_FILE = "C:/test/AoCPuzzle5Input.txt";
	// 17412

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
		List<Range> freshRanges = new ArrayList<>();
		int separatorIndex = readRanges(freshRanges, input);
		List<Range> consolidatedRanges = consolidateRanges(freshRanges);
		List<Long> freshIds = new ArrayList<>();
		for (int index = separatorIndex + 1; index < input.size(); index++) {
			String idToCheck = input.get(index);
			long id = Long.parseLong(idToCheck);
			if (isFresh(id, consolidatedRanges)) {
				freshIds.add(id);
			}
		}
		System.out.println("Number of fresh IDs: " + freshIds.size());
		long freshCount = 0L;
		for(Range range : consolidatedRanges) {
			freshCount += range.getNumValueInRange();
		}
		System.out.println("Number of possible fresh IDs: " + freshCount);
	}

	
	
	private static List<Range> consolidateRanges(List<Range> ranges){
		ranges.sort(Comparator.comparing(Range::getStart).thenComparing(Range::getEnd));
		List<Range> retVal = new ArrayList<>();
		
		Range currentRange = ranges.get(0);
		
		for(int index = 1; index < ranges.size(); index++) {
			Range testRange = ranges.get(index);
			if(testRange.overlaps(currentRange)) {
				currentRange = currentRange.mergeIn(testRange);
			} else {
				retVal.add(currentRange);
				currentRange = testRange;
			}
		}
		retVal.add(currentRange);
		
		return retVal;
	}
	
	
	private static int readRanges(List<Range> freshRanges, List<String> input) {
		for (int index = 0; index < input.size(); index++) {
			String aStr = input.get(index);
			if (aStr == null || aStr.strip().length() == 0) {
				return index;
			}
			String[] beginEnd = aStr.split("-");
			long begin = Long.parseLong(beginEnd[0]);
			long end = Long.parseLong(beginEnd[1]);
			freshRanges.add(new Range(begin, end));
		}
		return input.size() + 1;
	}

	private static boolean isFresh(long id, List<Range> freshRanges) {
		for(Range range : freshRanges){
			if(range.isFresh(id)) {
				return true;
			}
		}
		return false;
	}

}
