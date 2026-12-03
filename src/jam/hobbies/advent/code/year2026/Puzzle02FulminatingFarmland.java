/*
 * Created on May 30, 2026
 */
package jam.hobbies.advent.code.year2026;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jam.hobbies.advent.code.util.AOCPuzzleSolver;

public class Puzzle02FulminatingFarmland {
	public static final AOCPuzzleSolver.PuzzleMode MODE = AOCPuzzleSolver.PuzzleMode.SOLUTION;

	public static void main(String argv[]) throws IOException {
		new FulminatingFarmlandSolver().prepare(MODE).process();
	}

	private static class FulminatingFarmlandData {
		List<String> input;
	}

	private static class FulminatingFarmlandSolver extends AOCPuzzleSolver<FulminatingFarmlandData> {

		@Override
		protected FulminatingFarmlandData parseData(List<String> input) throws IOException {
			FulminatingFarmlandData data = new FulminatingFarmlandData();
			data.input = input;
			return data;
		}

		@Override
		protected void processPart1(FulminatingFarmlandData parsedData) {
			for(String program : parsedData.input) {
				this.solvePart1ForProgram(program);
			}
		}

		private String ORDER = "roygbv";

		private void solvePart1ForProgram(String program){
			long totalMotion = 0L;
			int spaces = ORDER.length();
			int currentPos = 0;
			for(int pos = 0; pos < program.length(); pos++){
				char next = program.charAt(pos);
				int nextPos = ORDER.indexOf(next);

				if(nextPos <= currentPos){
					totalMotion += spaces;
				}

				totalMotion += (nextPos - currentPos);
				currentPos = nextPos;
			}
			this.outputMessage("Part 1: Total Number of spaces traversed: %s", totalMotion);
		}

		@Override
		protected void processPart2(FulminatingFarmlandData parsedData) {
			for(String program : parsedData.input) {
				this.solvePart2ForProgram(program);
			}
		}

		private void solvePart2ForProgram(String program){
			Map<Character, Integer> countMap = new HashMap<>();
			for(int pos = 0; pos < program.length(); pos++){
				Character next = Character.valueOf(program.charAt(pos));
				Integer count = countMap.getOrDefault(next, Integer.valueOf(0));
				countMap.put(next, Integer.valueOf(count.intValue() + 1));
			}
			long totalMotion = 0L;
			int spaces = ORDER.length();
			int currentPos = spaces;
			for(int index = spaces; index > 0; index--){
				int pos = index == spaces?0:index;
				char aChar = ORDER.charAt(pos);
				Integer occurrances = countMap.get(Character.valueOf(aChar));
				int occurranceCount = occurrances == null?0:occurrances.intValue();
				long motionFromChar = spaces * occurranceCount;
				if(pos > 0 && motionFromChar > 0){
					motionFromChar -= (currentPos - pos);
				}
				totalMotion += motionFromChar;
				if(occurranceCount > 0 && pos > 0){
					currentPos = pos;
				}
			}
			this.outputMessage("Part 2: Total Number of spaces traversed: %s", totalMotion);
		}

	}

}
