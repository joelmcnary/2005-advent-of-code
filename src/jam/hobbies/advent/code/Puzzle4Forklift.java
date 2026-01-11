/*
 * Created on Dec 5, 2025
 */
package jam.hobbies.advent.code;

import java.awt.Point;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Puzzle4Forklift {

	public static final List<String> TEST_DATA = Arrays.asList(new String[] {
				"..@@.@@@@.",
				"@@@.@.@.@@",
				"@@@@@.@.@@",
				"@.@@@@..@.",
				"@@.@@@@.@@",
				".@@@@@@@.@",
				".@.@.@.@@@",
				"@.@@@.@@@@",
				".@@@@@@@@.",
				"@.@.@@@.@.",
	});

	public static final String INPUT_FILE = "C:/test/AoCPuzzle4Input.txt";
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
		System.out.println("Number of accessible paper bales: " + getRecursivelyRemovedBales(input));
	}

	
	private static int getRecursivelyRemovedBales(List<String> input) {
		int totalBalesRemoved = 0;
		char[][] floor = parseFloorPlan(input);
		Set<Point> balesToRemove = getAccessiblePaperBales(floor);
		while(balesToRemove.size() > 0) {
		removeBales(floor, balesToRemove);
		totalBalesRemoved += balesToRemove.size();
		balesToRemove = getAccessiblePaperBales(floor);
		}
		return totalBalesRemoved;
	}
	
	private static void removeBales(char[][] floor, Set<Point> balesToRemove) {
		for(Point p : balesToRemove) {
			floor[p.x][p.y] = '.';
		}
	}


	private static Set<Point> getAccessiblePaperBales(char[][] floor) {
		Set<Point> accessiblePoints = new HashSet<>();
		
		for(int y = 0; y < floor.length; y++) {
			for(int x = 0; x < floor[y].length; x++) {
				char item = floor[x][y];
				if(item == '@') {
					int sumSurrounding = 0;
					for(int xMod = -1; xMod < 2; xMod++) {
						for(int yMod = -1; yMod < 2; yMod++) {
							if(xMod != 0 || yMod != 0) {
								char testItem = floor[x+xMod][y+yMod];
								if(testItem == '@') {
									++sumSurrounding;
								}
							}
						}
					}
					if(sumSurrounding < 4) {
						accessiblePoints.add(new Point(x, y));
					}
				}
			}
		}

		return accessiblePoints;
	}

	private static char[][] parseFloorPlan(List<String> input) {
		int floorWidth = input.get(0).length() + 2;
		int floorHeight = input.size() + 2;
		char[][] floor = new char[floorWidth][floorHeight];
		for (int y = 0; y < floorHeight; y++) {
			String line = null;
			if (y > 0 && y < floorHeight - 1) {
				line = input.get(y-1);
			}
			for (int x = 0; x < floorWidth; x++) {
				if (x == 0 || x == floorWidth - 1 || y == 0 || y == floorHeight - 1) {
					floor[x][y] = '.';
				} else {
					floor[x][y] = line.charAt(x - 1);
				}
			}
		}
		return floor;
	}

}
