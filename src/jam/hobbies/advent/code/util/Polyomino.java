/*
 * Created on Jan 15, 2026
 */
package jam.hobbies.advent.code.util;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class Polyomino {
	private IntMatrix coverageArea;
	
	public int getBoundingWidth() {
		return coverageArea.getColumnCount();
	}
	
	public int getBoundingHeight() {
		return coverageArea.getRowCount();
	}
	
	public int getOccupiedArea() {
		return coverageArea.coefficientSum();
	}
	
	public boolean validCoverageArea() {
		return coverageArea.coefficientsIn(Set.of(0, 1));
	}
	
	public boolean matches(Polyomino that) {
		return coverageArea.matches(that.coverageArea);
	}
	
	public List<Polyomino> getSymmetryGroup(){
		List<Polyomino> retVal = new ArrayList<>();
		
		Polyomino test = this;
		while(!containsMatch(retVal, test)) {
			retVal.add(test);
			test = test.rotate90();
		}
		
		test = this.flipHorizontal();
		while(!containsMatch(retVal, test)) {
			retVal.add(test);
			test = test.rotate90();
		}
		
		return retVal;
	}

	public static boolean containsMatch(List<Polyomino> retVal, Polyomino matchAgainst) {
		for(Polyomino test : retVal) {
			if(test.matches(matchAgainst)) {
				return true;
			}
		}
		return false;
	}

	public Polyomino flipHorizontal() {
		int rows = coverageArea.getRowCount();
		int columns = this.coverageArea.getColumnCount();
		IntMatrix newMatrix = IntMatrix.matrix(rows, columns);
		for(int i = 0; i < rows; i++) {
			for(int j = 0; j < columns; j++) {
				newMatrix.setEntry(i, (columns-1)-j, coverageArea.getEntry(i, j));
			}
		}
		Polyomino retVal = new Polyomino();
		retVal.coverageArea = newMatrix;
		return retVal;
	}
	
	public Polyomino rotate90() {
		int rows = coverageArea.getRowCount();
		int columns = this.coverageArea.getColumnCount();
		//switch rows and columns
		IntMatrix newMatrix = IntMatrix.matrix(columns, rows);
		for(int j = 0; j < columns; j++) {
			int[] columnVector = coverageArea.getColumnVector(j);
			for(int i = 0; i < columnVector.length; i++){
				newMatrix.setEntry((columns-1)-j, i, columnVector[i]);
				
			}
		}
		Polyomino retVal = new Polyomino();
		retVal.coverageArea = newMatrix;
		return retVal;
	}
	
	public static Polyomino of(List<String> specification) {
		int rows = specification.size();
		int columns = specification.get(0).length();
		IntMatrix matrix = IntMatrix.matrix(rows, columns);
		for(int i = 0; i < rows; i++) {
			String row = specification.get(i);
			for(int j = 0; j < columns; j++) {
				if(row.charAt(j) == '#') {
					matrix.setEntry(i,  j,  1);
				}
			}
		}
		Polyomino retVal = new Polyomino();
		retVal.coverageArea = matrix;
		return retVal;
	}
	
	public String toString() {
		StringBuilder b = new StringBuilder();
		for(int i = 0; i < coverageArea.getRowCount(); i++) {
			int[] row = coverageArea.getRow(i);
			StringBuilder r = new StringBuilder();
			for(int entry : row) {
				if(entry == 1) {
					r.append("#");
				} else {
					r.append(" ");
				}
			}
			if(b.length() > 0) {
				b.append(String.format("%n"));
			}
			b.append(r.toString());
		}
		return b.toString();
	}
}
