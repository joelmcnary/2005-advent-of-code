/*
 * Created on Jan 15, 2026
 */
package jam.hobbies.advent.code.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PolyominoTester {
	
	private static List<String> TETRA_1 = Arrays.asList(new String[] {
				"####",
	}); 
	private static List<String> TETRA_2 = Arrays.asList(new String[] {
				"##",
				"##",
	}); 
	private static List<String> TETRA_3 = Arrays.asList(new String[] {
				"##.",
				".##",
	}); 
	private static List<String> TETRA_4 = Arrays.asList(new String[] {
				"###",
				"..#",
	}); 
	private static List<String> TETRA_5 = Arrays.asList(new String[] {
				"###",
				".#.",
	});
	
	public static void main(String[] argv) {
		List<Polyomino> tetroids = new ArrayList<>();
		tetroids.addAll(Polyomino.of(TETRA_1).getSymmetryGroup());
		tetroids.addAll(Polyomino.of(TETRA_2).getSymmetryGroup());
		tetroids.addAll(Polyomino.of(TETRA_3).getSymmetryGroup());
		tetroids.addAll(Polyomino.of(TETRA_4).getSymmetryGroup());
		tetroids.addAll(Polyomino.of(TETRA_5).getSymmetryGroup());
		
		System.out.printf("Total Fixed Tetroids: %d%n", tetroids.size());
		System.out.println();
		for(Polyomino tetroid : tetroids) {
			System.out.printf("%s%n%n", tetroid);
		}
	}

}
