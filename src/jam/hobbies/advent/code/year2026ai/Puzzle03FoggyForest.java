/*
 * Created on Dec 3, 2026
 */
package jam.hobbies.advent.code.year2026ai;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jam.hobbies.advent.code.util.AOCPuzzleSolver;

public class Puzzle03FoggyForest {
	public static final AOCPuzzleSolver.PuzzleMode MODE = AOCPuzzleSolver.PuzzleMode.SOLUTION;

	public static void main(String argv[]) throws IOException {
		AOCPuzzleSolver.PuzzleMode mode = MODE;
		if (argv.length > 0) {
			mode = AOCPuzzleSolver.PuzzleMode.valueOf(argv[0].toUpperCase());
		}
		new FoggyForestSolver().prepare(mode).process();
	}

	private static class ForestMap {
		final int rows;
		final int cols;
		final boolean[][] grid;
		final int[] treeRows;
		final int[] treeCols;
		final int treeCount;

		ForestMap(List<String> lines) throws IOException {
			this.rows = lines.size();
			this.cols = lines.get(0).length();
			this.grid = new boolean[rows][cols];

			int count = 0;
			for (int r = 0; r < rows; r++) {
				String line = lines.get(r);
				if (line.length() != cols) {
					throw new IOException(
							"Inconsistent row length at row " + r + ": expected " + cols + ", got " + line.length());
				}
				for (int c = 0; c < cols; c++) {
					char ch = line.charAt(c);
					if (ch == '#') {
						grid[r][c] = true;
						count++;
					} else if (ch != '.') {
						throw new IOException("Unexpected character '" + ch + "' at (" + r + ", " + c + ")");
					}
				}
			}

			this.treeCount = count;
			this.treeRows = new int[count];
			this.treeCols = new int[count];
			int idx = 0;
			for (int r = 0; r < rows; r++) {
				for (int c = 0; c < cols; c++) {
					if (grid[r][c]) {
						treeRows[idx] = r;
						treeCols[idx] = c;
						idx++;
					}
				}
			}
		}
	}

	private static class FoggyForestData {
		List<ForestMap> maps;
	}

	private static class FoggyForestSolver extends AOCPuzzleSolver<FoggyForestData> {

		@Override
		protected FoggyForestData parseData(List<String> input) throws IOException {
			FoggyForestData data = new FoggyForestData();
			data.maps = new ArrayList<>();

			List<String> currentLines = new ArrayList<>();
			for (String line : input) {
				String trimmed = line.trim();
				if (trimmed.isEmpty()) {
					if (!currentLines.isEmpty()) {
						data.maps.add(new ForestMap(currentLines));
						currentLines = new ArrayList<>();
					}
				} else {
					currentLines.add(trimmed);
				}
			}
			if (!currentLines.isEmpty()) {
				data.maps.add(new ForestMap(currentLines));
			}

			if (data.maps.isEmpty()) {
				throw new IOException("No forest map data found in input");
			}
			return data;
		}

		/**
		 * Counts grid-aligned squares whose four corners all contain trees.
		 * Each grid-aligned square is uniquely identified by its top-left corner (r0, c0)
		 * and bottom-left corner (r1, c0) with r1 > r0, giving side length s = r1 - r0.
		 */
		private long countAxisAlignedSquares(ForestMap map) {
			long count = 0L;
			boolean[][] grid = map.grid;
			int rows = map.rows;
			int cols = map.cols;

			for (int i = 0; i < map.treeCount; i++) {
				int r0 = map.treeRows[i];
				int c0 = map.treeCols[i];
				int maxSide = Math.min(rows - 1 - r0, cols - 1 - c0);
				for (int s = 1; s <= maxSide; s++) {
					if (grid[r0 + s][c0] && grid[r0][c0 + s] && grid[r0 + s][c0 + s]) {
						count++;
					}
				}
			}
			return count;
		}

		/**
		 * Counts squares at any rotation whose four corners all contain trees.
		 *
		 * Orienting every square's boundary with positive determinant (+s^2) produces
		 * four directed edge vectors: (dr, dc), (-dc, dr), (-dr, -dc), (dc, -dr).
		 * Exactly one of those four vectors lies in Quadrant I (dr > 0, dc >= 0),
		 * giving a 1-to-1 bijection between squares and tree pairs (P0, P1) where
		 * dr = r1 - r0 > 0, dc = c1 - c0 >= 0, and P2 = (r1 - dc, c1 + dr) and
		 * P3 = (r0 - dc, c0 + dr) are also trees inside the grid.
		 */
		private long countAllSquares(ForestMap map) {
			long count = 0L;
			boolean[][] grid = map.grid;
			int cols = map.cols;
			int treeCount = map.treeCount;
			int[] treeRows = map.treeRows;
			int[] treeCols = map.treeCols;

			for (int i = 0; i < treeCount; i++) {
				int r0 = treeRows[i];
				int c0 = treeCols[i];
				for (int j = i + 1; j < treeCount; j++) {
					int r1 = treeRows[j];
					int dr = r1 - r0;
					if (dr <= 0) {
						continue;
					}
					int c1 = treeCols[j];
					int dc = c1 - c0;
					if (dc < 0) {
						continue;
					}
					int r3 = r0 - dc;
					int c2 = c1 + dr;
					if (r3 >= 0 && c2 < cols && grid[r3][c0 + dr] && grid[r1 - dc][c2]) {
						count++;
					}
				}
			}
			return count;
		}

		@Override
		protected void processPart1(FoggyForestData parsedData) {
			for (int idx = 0; idx < parsedData.maps.size(); idx++) {
				ForestMap map = parsedData.maps.get(idx);
				long squares = countAxisAlignedSquares(map);
				if (this.isTest()) {
					this.outputMessage("Part 1 - Test map #%d (%dx%d, %d trees): %d squares",
							idx + 1, map.rows, map.cols, map.treeCount, squares);
				} else {
					this.outputMessage("Part 1 - Grid-aligned squares (%dx%d, %d trees): %d",
							map.rows, map.cols, map.treeCount, squares);
				}
			}
		}

		@Override
		protected void processPart2(FoggyForestData parsedData) {
			for (int idx = 0; idx < parsedData.maps.size(); idx++) {
				ForestMap map = parsedData.maps.get(idx);
				long squares = countAllSquares(map);
				if (this.isTest()) {
					this.outputMessage("Part 2 - Test map #%d (%dx%d, %d trees): %d squares",
							idx + 1, map.rows, map.cols, map.treeCount, squares);
				} else {
					this.outputMessage("Part 2 - All squares including rotated (%dx%d, %d trees): %d",
							map.rows, map.cols, map.treeCount, squares);
				}
			}
		}
	}

}
