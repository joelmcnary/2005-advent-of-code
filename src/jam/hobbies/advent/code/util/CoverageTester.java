/*
 * Created on Jan 15, 2026
 */
package jam.hobbies.advent.code.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CoverageTester {

	private static List<String> TETRA_2 = Arrays.asList(new String[] {
				"##",
				"##",
	}); 

	
	private static List<String> PENTA_1 = Arrays.asList(new String[] {
				"#####",
	}); 
	private static List<String> PENTA_2 = Arrays.asList(new String[] {
				"####",
				"#...",
	}); 
	private static List<String> PENTA_3 = Arrays.asList(new String[] {
				"####",
				".#..",
	}); 
	private static List<String> PENTA_4 = Arrays.asList(new String[] {
				".#.",
				"###",
				".#.",
	}); 
	private static List<String> PENTA_5 = Arrays.asList(new String[] {
				".##",
				"##.",
				"#..",
	}); 
	
	private static List<String> PENTA_6 = Arrays.asList(new String[] {
				"###",
				".##",
	});

	private static List<String> PENTA_7 = Arrays.asList(new String[] {
				"###",
				"#.#",
	});

	private static List<String> PENTA_8 = Arrays.asList(new String[] {
				"##..",
				".###",
	});
	
	private static List<String> PENTA_9 = Arrays.asList(new String[] {
				"#..",
				"###",
				"#..",
	});

	private static List<String> PENTA_10 = Arrays.asList(new String[] {
				".#.",
				"###",
				"#..",
	});

	private static List<String> PENTA_11 = Arrays.asList(new String[] {
				"..#",
				"###",
				"#..",
	});

	private static List<String> PENTA_12 = Arrays.asList(new String[] {
				"###",
				"#..",
				"#..",
	});

	public static void main(String[] argv) {
	List<Polyomino> pentoids = new ArrayList<>();
	pentoids.addAll(Polyomino.of(PENTA_1).getSymmetryGroup());
	pentoids.addAll(Polyomino.of(PENTA_2).getSymmetryGroup());
	pentoids.addAll(Polyomino.of(PENTA_3).getSymmetryGroup());
	pentoids.addAll(Polyomino.of(PENTA_4).getSymmetryGroup());
	pentoids.addAll(Polyomino.of(PENTA_5).getSymmetryGroup());
	pentoids.addAll(Polyomino.of(PENTA_6).getSymmetryGroup());
	pentoids.addAll(Polyomino.of(PENTA_7).getSymmetryGroup());
	pentoids.addAll(Polyomino.of(PENTA_8).getSymmetryGroup());
	pentoids.addAll(Polyomino.of(PENTA_9).getSymmetryGroup());
	pentoids.addAll(Polyomino.of(PENTA_10).getSymmetryGroup());
	pentoids.addAll(Polyomino.of(PENTA_11).getSymmetryGroup());
	pentoids.addAll(Polyomino.of(PENTA_12).getSymmetryGroup());
	
	System.out.printf("Total Fixed Pentoids: %d%n", pentoids.size());
	}
}
