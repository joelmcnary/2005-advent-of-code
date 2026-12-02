/*
 * Created on Dec 2, 2026
 */
package jam.hobbies.advent.code.year2026ai;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jam.hobbies.advent.code.util.AOCPuzzleSolver;

public class Puzzle02FulminatingFarmland {
	public static final AOCPuzzleSolver.PuzzleMode MODE = AOCPuzzleSolver.PuzzleMode.SOLUTION;

	private static final String WAYPOINT_COLORS = "roygbv";
	private static final int CYCLE_LENGTH = WAYPOINT_COLORS.length();
	private static final int START_COLOR_INDEX = 0; // red ('r')

	public static void main(String argv[]) throws IOException {
		AOCPuzzleSolver.PuzzleMode mode = MODE;
		if (argv.length > 0) {
			mode = AOCPuzzleSolver.PuzzleMode.valueOf(argv[0].toUpperCase());
		}
		new FulminatingFarmlandSolver().prepare(mode).process();
	}

	private static class FulminatingFarmlandData {
		List<String> programs;
	}

	private static class FulminatingFarmlandSolver extends AOCPuzzleSolver<FulminatingFarmlandData> {

		@Override
		protected FulminatingFarmlandData parseData(List<String> input) throws IOException {
			FulminatingFarmlandData data = new FulminatingFarmlandData();
			data.programs = new ArrayList<>();
			for (String line : input) {
				String trimmed = line.trim();
				if (!trimmed.isEmpty()) {
					for (int i = 0; i < trimmed.length(); i++) {
						char c = trimmed.charAt(i);
						if (WAYPOINT_COLORS.indexOf(c) < 0) {
							throw new IOException("Invalid waypoint color '" + c + "' in program: " + trimmed);
						}
					}
					data.programs.add(trimmed);
				}
			}
			return data;
		}

		private long calculateDistance(String program) {
			int current = START_COLOR_INDEX;
			long totalDistance = 0L;
			for (int i = 0; i < program.length(); i++) {
				int target = WAYPOINT_COLORS.indexOf(program.charAt(i));
				int stepDistance = ((target - current + CYCLE_LENGTH - 1) % CYCLE_LENGTH) + 1;
				totalDistance += stepDistance;
				current = target;
			}
			return totalDistance;
		}

		private long calculateRearrangedDistance(String program, StringBuilder rearrangedOut) {
			int[] counts = new int[CYCLE_LENGTH];
			for (int i = 0; i < program.length(); i++) {
				int colorIndex = WAYPOINT_COLORS.indexOf(program.charAt(i));
				counts[colorIndex]++;
			}

			int current = START_COLOR_INDEX;
			long totalDistance = 0L;
			int remaining = program.length();

			while (remaining > 0) {
				for (int dist = CYCLE_LENGTH; dist >= 1; dist--) {
					int candidate = (current + dist) % CYCLE_LENGTH;
					if (counts[candidate] > 0) {
						counts[candidate]--;
						totalDistance += dist;
						current = candidate;
						remaining--;
						if (rearrangedOut != null) {
							rearrangedOut.append(WAYPOINT_COLORS.charAt(candidate));
						}
						break;
					}
				}
			}
			return totalDistance;
		}

		@Override
		protected void processPart1(FulminatingFarmlandData parsedData) {
			for (String program : parsedData.programs) {
				long distance = calculateDistance(program);
				if (this.isTest()) {
					this.outputMessage("Part 1 - Program '%s' distance: %d", program, distance);
				} else {
					this.outputMessage("Part 1 - Total distance (program length %d): %d", program.length(), distance);
				}
			}
		}

		@Override
		protected void processPart2(FulminatingFarmlandData parsedData) {
			for (String program : parsedData.programs) {
				StringBuilder rearranged = this.isTest() ? new StringBuilder(program.length()) : null;
				long distance = calculateRearrangedDistance(program, rearranged);
				if (this.isTest()) {
					this.outputMessage("Part 2 - Program '%s' -> '%s' distance: %d", program, rearranged, distance);
				} else {
					this.outputMessage("Part 2 - Rearranged total distance (program length %d): %d",
							program.length(), distance);
				}
			}
		}
	}

}
