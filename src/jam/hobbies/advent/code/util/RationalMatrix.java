/*
 * Created on Jan 14, 2026
 */
package jam.hobbies.advent.code.util;

import java.util.Set;

public class RationalMatrix {

	//Row. column
	private RationalNumber[][] matrix;
	
	public RationalNumber getEntry(int row, int column) {
		return matrix[row][column];
	}

	public void setEntry(int row, int column, RationalNumber newValue) {
		matrix[row][column] = newValue;
	}
	
	public RationalNumber[] getRow(int row){
		return matrix[row];
	}
	
	public RationalNumber[] getColumnVector(int column){
		RationalNumber[] retVal = new RationalNumber[matrix.length];
		for(int index = 0; index < matrix.length; index++) {
			retVal[index] = matrix[index][column];
		}
		return retVal;
	}
	
	public RationalMatrix multiplyBy(RationalMatrix that) {
		RationalNumber[][] result = new RationalNumber[this.matrix.length][that.matrix[0].length];
		for(int i = 0; i < result.length; i++) {
			for(int j = 0; j < result[0].length; j++) {
				RationalNumber[] thisRow = this.getRow(i);
				RationalNumber[] thatColumn = that.getColumnVector(j);
				RationalNumber entry = dotProduct(thisRow, thatColumn);
				result[i][j] = entry;
			}
		}
		RationalMatrix r = new RationalMatrix();
		r.matrix = result;
		return r;		
	}

	private RationalNumber dotProduct(RationalNumber[] a, RationalNumber[] b) {
		RationalNumber retVal = RationalNumber.of(0);
		for(int index = 0; index < a.length; index++) {
			retVal = retVal.add(a[index].multiply(b[index]));
		}
		return retVal;
	}

	public static RationalMatrix matrix(int rows, int column) {
		return matrix(rows, column, RationalNumber.of(0));
	}
	
	public static RationalMatrix matrix(int rows, int columns, RationalNumber defaultValue) {
		RationalMatrix m = new RationalMatrix();
		m.matrix = new RationalNumber[rows][columns];
		for(int i = 0; i < rows; i++) {
			for(int j = 0; j < columns; j++) {
				m.matrix[i][j] = defaultValue;
			}
		}
		return m;
	}

	public static RationalMatrix squareMatrix(int size, RationalNumber defaultValue) {
		RationalMatrix m = new RationalMatrix();
		m.matrix = new RationalNumber[size][size];
		for(int i = 0; i < size; i++) {
			for(int j = 0; j < size; j++) {
				m.matrix[i][j] = defaultValue;
			}
		}
		return m;
	}

	public static RationalMatrix identity(int size) {
		RationalMatrix m = squareMatrix(size, RationalNumber.of(0));
		for(int i = 0; i < size; i++) {
			m.setEntry(i, i, RationalNumber.of(1));
		}
		return m;
	}
	
	
	public boolean zeroMatrix() {
		for(int i = 0; i < matrix.length; i++) {
			for(int j = 0; j < matrix[0].length; j++) {
				if(matrix[i][j].isNotZero()) {
					return false;
				}
			}
		}
		
		return true;		
	}
	
	public String toString() {
		StringBuilder b = new StringBuilder();
		for(RationalNumber[] row : matrix) {
			StringBuilder r = new StringBuilder();
			for(RationalNumber entry : row) {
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

	public RationalNumber coefficientSum() {
		RationalNumber total = RationalNumber.of(0);
		for(int i = 0; i < matrix.length; i++) {
			for(int j = 0; j < matrix[0].length; j++) {
				total = total.add(matrix[i][j]);
			}
		}
		return total;
	}

	public boolean coefficientsIn(Set<RationalNumber> validCoefficients) {
		for(int i = 0; i < matrix.length; i++) {
			for(int j = 0; j < matrix[0].length; j++) {
				if(!validCoefficients.contains(matrix[i][j])) {
					return false;
				}
			}
		}
		return true;
	}

	public boolean matches(RationalMatrix that) {
		if(this.getRowCount() != that.getRowCount()) {
			return false;
		}
		if(this.getColumnCount() != that.getColumnCount()) {
			return false;
		}
		for(int i = 0; i < matrix.length; i++) {
			for(int j = 0; j < matrix[0].length; j++) {
				if(!this.matrix[i][j].equals(that.matrix[i][j])) {
					return false;
				}
			}
		}
		return true;
	}

}
