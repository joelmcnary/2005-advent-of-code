/*
 * Created on May 30, 2026
 */
package jam.hobbies.advent.code.year2026;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jam.hobbies.advent.code.util.AOCPuzzleSolver;

public class Puzzle03FoggyForest {
	public static final AOCPuzzleSolver.PuzzleMode MODE = AOCPuzzleSolver.PuzzleMode.SOLUTION;

	private static char TREE = '#';

	public static void main(String argv[]) throws IOException {
		new FoggyForestSolver().prepare(MODE).process();
	}

	private static class FoggyForestData {
		List<char[][]> input = new ArrayList<>();
	}

	private static class FoggyForestSolver extends AOCPuzzleSolver<FoggyForestData> {

		@Override
		protected FoggyForestData parseData(List<String> input) throws IOException {
			FoggyForestData data = new FoggyForestData();
			char[][] currentMap = null;
			int currentRow = 0;
			for (String line : input) {
				if (line == null || line.strip().length() == 0) {
					if (currentMap != null) {
						data.input.add(currentMap);
					}
					currentMap = null;
					currentRow = 0;
				} else {
					//Assume maps are square.  Seems to be a valid assumption
					if (currentMap == null) {
						currentMap = new char[line.length()][line.length()];
						currentRow = 0;
					}
					currentMap[currentRow] = line.toCharArray();
					++currentRow;
				}
			}
			if (currentMap != null) {
				data.input.add(currentMap);
			}
			return data;
		}

		@Override
		protected void processPart1(FoggyForestData parsedData) {
			for (char[][] map : parsedData.input) {
				this.processPart1Map(map);
			}
		}

		//Squares are orthogonal to the grid
		private long processPart1Map(char[][] map) {
			long squaresFound = 0L;
			for (int topRow = 0; topRow < map.length; topRow++) {
				for (int leftEdge = 0; leftEdge < map[topRow].length; leftEdge++) {
					char upperLeft = map[topRow][leftEdge];
					if (upperLeft == TREE) {
						for (int rightEdge = leftEdge + 1; rightEdge < map[topRow].length; rightEdge++) {
							char upperRight = map[topRow][rightEdge];
							if (upperRight == TREE) {
								int dimension = rightEdge - leftEdge;
								int bottomRow = topRow + dimension;
								if (bottomRow < map.length) {
									char lowerLeft = map[bottomRow][leftEdge];
									char lowerRight = map[bottomRow][rightEdge];
									if (lowerLeft == TREE && lowerRight == TREE) {
										++squaresFound;
									}
								}
							}
						}
					}
				}
			}
			this.outputMessage("Found %d squares in the map", squaresFound);
			return squaresFound;
		}

		@Override
		protected void processPart2(FoggyForestData parsedData) {
			for (char[][] map : parsedData.input) {
				this.processPart2Map(map);
			}
		}

		//Squares do not have to orthogonal to the grid.
		private void processPart2Map(char[][] map) {
			long squaresFound = 0;
			for (int topY = 0; topY < map.length; topY++) {
				//The search space is 
				for (int topX = 0; topX < map[topY].length; topX++) {
					char topPoint = map[topY][topX];
					if (topPoint == TREE) {
						for (int rightX = topX + 1; rightX < map[topY].length; rightX++) {
							for (int rightY = topY; rightY <= (topY + topX) && rightY < map.length; rightY++) {
								char rightPoint = map[rightY][rightX];
								if (rightPoint == TREE) {
									int wDiff = rightX - topX;
									int hDiff = rightY - topY;

									int bottomY = rightY + wDiff;
									int bottomX = rightX - hDiff;

									int leftY = bottomY - hDiff;
									int leftX = bottomX - wDiff;

									if (validPoint(bottomY, bottomX, map.length)
											&& validPoint(leftY, leftX, map.length)) {

										char bottomPoint = map[bottomY][bottomX];
										char leftPoint = map[leftY][leftX];
										if (bottomPoint == TREE && leftPoint == TREE) {
											++squaresFound;
										}
									}
								}
							}
						}
					}
				}
			}
			this.outputMessage("Found %d squares in the map", squaresFound);
		}

		public boolean validPoint(int y, int x, int length) {
			return y >= 0 && y < length && x >= 0 && x < length;
		}

	}

}
