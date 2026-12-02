/*
 * Created on Jan 14, 2026
 */
package jam.hobbies.advent.code.util;

import java.util.Set;

public class IntMatrix {

	//Row. column
	private int[][] matrix;
	
	public int getEntry(int row, int column) {
		return matrix[row][column];
	}

	public void setEntry(int row, int column, int newValue) {
		matrix[row][column] = newValue;
	}
	
	public int[] getRow(int row){
		return matrix[row];
	}
	
	public int[] getColumnVector(int column){
		int[] retVal = new int[matrix.length];
		for(int index = 0; index < matrix.length; index++) {
			retVal[index] = matrix[index][column];
		}
		return retVal;
	}
	
	public IntMatrix multiplyBy(IntMatrix that) {
		int[][] result = new int[this.matrix.length][that.matrix[0].length];
		for(int i = 0; i < result.length; i++) {
			for(int j = 0; j < result[0].length; j++) {
				int[] thisRow = this.getRow(i);
				int[] thatColumn = that.getColumnVector(j);
				int entry = dotProduct(thisRow, thatColumn);
				result[i][j] = entry;
			}
		}
		IntMatrix r = new IntMatrix();
		r.matrix = result;
		return r;		
	}

	private int dotProduct(int[] a, int[] b) {
		int retVal = 0;
		for(int index = 0; index < a.length; index++) {
			retVal += a[index] * b[index];
		}
		return retVal;
	}

	public static IntMatrix matrix(int rows, int column) {
		return matrix(rows, column, 0);
	}
	
	public static IntMatrix matrix(int rows, int columns, int defaultValue) {
		IntMatrix m = new IntMatrix();
		m.matrix = new int[rows][columns];
		for(int i = 0; i < rows; i++) {
			for(int j = 0; j < columns; j++) {
				m.matrix[i][j] = defaultValue;
			}
		}
		return m;
	}
	
	public static IntMatrix squareMatrix(int size, int defaultValue) {
		IntMatrix m = new IntMatrix();
		m.matrix = new int[size][size];
		for(int i = 0; i < size; i++) {
			for(int j = 0; j < size; j++) {
				m.matrix[i][j] = defaultValue;
			}
		}
		return m;
	}

	public static IntMatrix identity(int size) {
		IntMatrix m = squareMatrix(size, 0);
		for(int i = 0; i < size; i++) {
			m.setEntry(i, i, 1);
		}
		return m;
	}
	
	
	public boolean zeroMatrix() {
		for(int i = 0; i < matrix.length; i++) {
			for(int j = 0; j < matrix[0].length; j++) {
				if(matrix[i][j] != 0) {
					return false;
				}
			}
		}
		
		return true;		
	}
	
	public String toString() {
		StringBuilder b = new StringBuilder();
		for(int[] row : matrix) {
			StringBuilder r = new StringBuilder();
			for(int entry : row) {
				if(r.length() > 0) {
					r.append(" ");
				}
				r.append(entry);
			}
			if(b.length() > 0) {
				b.append(String.format("%n"));
			}
			b.append(r.toString());
		}
		return b.toString();
	}
	
	public int getColumnCount() {
		return matrix[0].length;		
	}
	
	public int getRowCount() {
		return matrix.length;
	}

	public int coefficientSum() {
		int total = 0;
		for(int i = 0; i < matrix.length; i++) {
			for(int j = 0; j < matrix[0].length; j++) {
				total += matrix[i][j];
			}
		}
		return total;
	}

	public boolean coefficientsIn(Set<Integer> validCoefficients) {
		for(int i = 0; i < matrix.length; i++) {
			for(int j = 0; j < matrix[0].length; j++) {
				if(!validCoefficients.contains(matrix[i][j])) {
					return false;
				}
			}
		}
		return true;
	}

	public boolean matches(IntMatrix that) {
		if(this.getRowCount() != that.getRowCount()) {
			return false;
		}
		if(this.getColumnCount() != that.getColumnCount()) {
			return false;
		}
		for(int i = 0; i < matrix.length; i++) {
			for(int j = 0; j < matrix[0].length; j++) {
				if(this.matrix[i][j] != that.matrix[i][j]) {
					return false;
				}
			}
		}
		return true;
	}
}
