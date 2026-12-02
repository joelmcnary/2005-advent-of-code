/*
 * Created on Jan 14, 2026
 */
package jam.hobbies.advent.code.util;

import java.util.Set;

public class LongMatrix {

	//Row. column
	private long[][] matrix;
	
	public long getEntry(int row, int column) {
		return matrix[row][column];
	}

	public void setEntry(int row, int column, long newValue) {
		matrix[row][column] = newValue;
	}
	
	public long[] getRow(int row){
		return matrix[row];
	}
	
	public long[] getColumnVector(int column){
		long[] retVal = new long[matrix.length];
		for(int index = 0; index < matrix.length; index++) {
			retVal[index] = matrix[index][column];
		}
		return retVal;
	}
	
	public LongMatrix multiplyBy(LongMatrix that) {
		long[][] result = new long[this.matrix.length][that.matrix[0].length];
		for(int i = 0; i < result.length; i++) {
			for(int j = 0; j < result[0].length; j++) {
				long[] thisRow = this.getRow(i);
				long[] thatColumn = that.getColumnVector(j);
				long entry = dotProduct(thisRow, thatColumn);
				result[i][j] = entry;
			}
		}
		LongMatrix r = new LongMatrix();
		r.matrix = result;
		return r;		
	}

	private long dotProduct(long[] a, long[] b) {
		long retVal = 0;
		for(int index = 0; index < a.length; index++) {
			retVal += a[index] * b[index];
		}
		return retVal;
	}

	public static LongMatrix matrix(int rows, int column) {
		return matrix(rows, column, 0L);
	}
	
	public static LongMatrix matrix(int rows, int columns, long defaultValue) {
		LongMatrix m = new LongMatrix();
		m.matrix = new long[rows][columns];
		for(int i = 0; i < rows; i++) {
			for(int j = 0; j < columns; j++) {
				m.matrix[i][j] = defaultValue;
			}
		}
		return m;
	}
	
	public static LongMatrix squareMatrix(int size, long defaultValue) {
		LongMatrix m = new LongMatrix();
		m.matrix = new long[size][size];
		for(int i = 0; i < size; i++) {
			for(int j = 0; j < size; j++) {
				m.matrix[i][j] = defaultValue;
			}
		}
		return m;
	}

	public static LongMatrix identity(int size) {
		LongMatrix m = squareMatrix(size, 0);
		for(int i = 0; i < size; i++) {
			m.setEntry(i, i, 1);
		}
		return m;
	}
	
	
	public boolean zeroMatrix() {
		for(int i = 0; i < matrix.length; i++) {
			for(int j = 0; j < matrix[0].length; j++) {
				if(matrix[i][j] != 0L) {
					return false;
				}
			}
		}
		
		return true;		
	}
	
	public String toString() {
		StringBuilder b = new StringBuilder();
		for(long[] row : matrix) {
			StringBuilder r = new StringBuilder();
			for(long entry : row) {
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

	public long coefficientSum() {
		long total = 0;
		for(int i = 0; i < matrix.length; i++) {
			for(int j = 0; j < matrix[0].length; j++) {
				total += matrix[i][j];
			}
		}
		return total;
	}

	public boolean coefficientsIn(Set<Long> validCoefficients) {
		for(int i = 0; i < matrix.length; i++) {
			for(int j = 0; j < matrix[0].length; j++) {
				if(!validCoefficients.contains(matrix[i][j])) {
					return false;
				}
			}
		}
		return true;
	}

	public boolean matches(LongMatrix that) {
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
