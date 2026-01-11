/*
 * Created on Dec 22, 2025
 */
package jam.hobbies.advent.code.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class AugmentedMatrix {

	public static class Variable {
		String varName;
		int columnIndex;
		Optional<RationalNumber> value = Optional.ofNullable(null);

		public Variable(String varName, int columnIndex) {
			super();
			this.varName = varName;
			this.columnIndex = columnIndex;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + ((this.varName == null) ? 0 : this.varName.hashCode());
			return result;
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			Variable other = (Variable) obj;
			if (this.varName == null) {
				if (other.varName != null)
					return false;
			} else if (!this.varName.equals(other.varName))
				return false;
			return true;
		}

		public Variable(Variable v) {
			this.varName = v.varName;
			this.columnIndex = v.columnIndex;
			this.value = Optional.ofNullable(v.value.orElse(null));
		}

		public Integer getColumnIndex() {
			return columnIndex;
		}

		public Optional<RationalNumber> getValue() {
			return value;
		}

		public String getName() {
			return varName;
		}
	}

	public static class Entry {
		public Entry(Variable standardVariable, Integer coefficient) {
			this.coefficient = RationalNumber.of(coefficient.intValue());
			this.variable = standardVariable;
		}

		public Entry(Variable standardVariable, RationalNumber coefficient) {
			this.coefficient = coefficient;
			this.variable = standardVariable;
		}

		public Entry(Entry that) {
			this.coefficient = that.coefficient;
			this.variable = that.variable;
		}

		RationalNumber coefficient;
		Variable variable;

		public Entry add(Entry that) {
			RationalNumber newCoefficient = this.coefficient.add(that.coefficient);
			return new Entry(this.variable, newCoefficient);
		}

		public Entry multiplyByScalar(RationalNumber value) {
			RationalNumber newCoefficient = this.coefficient.multiply(value);
			return new Entry(this.variable, newCoefficient);
		}

		public RationalNumber getValue() {
			return coefficient;
		}

		public Variable getVariable() {
			return variable;
		}

	}

	public static class Row {
		List<Entry> entries = new ArrayList<>();
		RationalNumber sum;

		public Row() {
			super();
		}

		public Row(Row that) {
			this.sum = that.sum;
			for (Entry e : that.entries) {
				this.addEntry(new Entry(e));
			}
		}

		public void addEntry(Entry entry) {
			this.entries.add(entry);
		}

		public Row subtractRow(Row that) {
			Row thatInverse = that.multiplyRowByScalar(RationalNumber.of(-1));
			return this.addRow(thatInverse);
		}

		public Row multiplyRowByScalar(RationalNumber value) {
			Row newRow = new Row();
			newRow.sum = this.sum.multiply(value);
			for (Entry e : this.entries) {
				newRow.entries.add(e.multiplyByScalar(value));
			}
			return newRow;

		}

		public Row addRow(Row that) {
			Row newRow = new Row();
			newRow.sum = this.sum.add(that.sum);
			for (int index = 0; index < entries.size(); index++) {
				Entry thisEntry = this.entries.get(index);
				Entry thatEntry = that.entries.get(index);
				newRow.addEntry(thisEntry.add(thatEntry));
			}
			return newRow;
		}

		public String toString() {
			return String.format("[%s | %s]",
					String.join(" ",
							entries.stream().map(e -> String.format("%s", e.coefficient)).collect(Collectors.toList())),
					String.valueOf(sum));
		}

		public RationalNumber getSum() {
			return sum;
		}

		public boolean isSubsetOf(Row that) {
			if (that.isZeroRow()) {
				return false;
			}
			for (int index = 0; index < this.entries.size(); index++) {
				RationalNumber thisValue = this.entries.get(index).coefficient;
				RationalNumber thatValue = that.entries.get(index).coefficient;
				if (thatValue.greaterThan(thisValue)) {
					return false;
				}
			}
			return true;
		}

		private boolean isZeroRow() {
			for (int index = 0; index < this.entries.size(); index++) {
				RationalNumber thisValue = this.entries.get(index).coefficient;
				if (thisValue.notEquals(0)) {
					return false;
				}
			}
			return true;
		}

		public List<Entry> getEntries() {
			return Collections.unmodifiableList(this.entries);
		}

		public List<Entry> getNonZeroEntries() {
			List<Entry> retVal = new ArrayList<>();
			for (Entry e : entries) {
				if (e.getValue().isNotZero()) {
					retVal.add(e);
				}
			}
			return retVal;
		}

		public int getPivotColumnPosition() {
			for(int index = 0; index < entries.size(); index++) {
				if(entries.get(index).coefficient.isNotZero()) {
					return index;
				}
			}
			return -1;
		}

	}

	List<Variable> columnVariableNames = new ArrayList<>();
	List<Row> rows = new ArrayList<>();

	// Shortcut method for adding a row where all the variables have
	// a coeffcient of 1.
	// Any variables known by the matrix but not included in the list
	// will be set to 0
	public void addRow(List<String> variables, RationalNumber sum) {
		Map<String, Integer> variableValues = new HashMap<>();
		for (String variableName : variables) {
			variableValues.put(variableName, Integer.valueOf(1));
		}
		Row normalizedRow = normalizeVariables(variableValues, sum);
		rows.add(normalizedRow);
	}

	// Adds entries to the variables with the specified name to the row
	// values are at the corresponding index of the name.
	// Any variables known by the matrix but not included in the list
	// will be set to 0
	public void addRow(List<String> variables, List<Integer> values, RationalNumber sum) {
		Map<String, Integer> variableValues = new HashMap<>();
		for (int index = 0; index < variables.size(); index++) {
			variableValues.put(variables.get(index), values.get(index));
		}
		Row normalizedRow = normalizeVariables(variableValues, sum);
		rows.add(normalizedRow);
	}

	public void addRow(Map<String, Integer> variableValues, RationalNumber sum) {
		Row normalizedRow = normalizeVariables(variableValues, sum);
		rows.add(normalizedRow);
	}

	public AugmentedMatrix swapRows(Row r1, Row r2) {
		int r1Index = this.rows.indexOf(r1);
		int r2Index = this.rows.indexOf(r2);
		return this.swapRows(r1Index, r2Index);
	}

	private AugmentedMatrix swapRows(int r1Index, int r2Index) {
		AugmentedMatrix that = new AugmentedMatrix(this);

		Row r1 = that.rows.get(r1Index);
		Row r2 = that.rows.get(r2Index);

		that.rows.set(r2Index, r1);
		that.rows.set(r1Index, r2);

		return that;
	}

	public AugmentedMatrix replaceRow(Row row, Row replacement) {
		AugmentedMatrix that = new AugmentedMatrix(this);

		int rowIndex = this.rows.indexOf(row);
		that.rows.set(rowIndex, replacement);
		return that;
	}

	public AugmentedMatrix(List<String> variableNames) {
		int index = 0;
		for (String variableName : variableNames) {
			columnVariableNames.add(new Variable(variableName, index++));
		}
	}

	public AugmentedMatrix(AugmentedMatrix that) {
		this.columnVariableNames = new ArrayList<>();
		for (Variable v : that.columnVariableNames) {
			columnVariableNames.add(new Variable(v));
		}
		this.rows = new ArrayList<>();
		for (Row r : that.rows) {
			rows.add(new Row(r));
		}
	}

	private Row normalizeVariables(Map<String, Integer> variableValues, RationalNumber sum) {
		Row row = new Row();
		row.sum = sum;

		for (Variable standardVariable : columnVariableNames) {
			Integer value = variableValues.get(standardVariable.varName);
			if (value == null) {
				value = Integer.valueOf(0);
			}
			row.addEntry(new Entry(standardVariable, value));
		}
		return row;
	}

	public AugmentedMatrix subtractAndReplace(Row minuend, Row subtrahend) {
		Row difference = minuend.subtractRow(subtrahend);
		return this.replaceRow(minuend, difference);
	}

	public String toString() {
		String header = this.getHeader();
		String matrix = String.join(String.format("%n"),
				rows.stream().map(r -> r.toString()).collect(Collectors.toList()));
		return String.format("%s%n%s", header, matrix);
	}

	public List<Row> getRows() {
		return Collections.unmodifiableList(rows);
	}

	public List<Variable> getVariables() {
		return Collections.unmodifiableList(this.columnVariableNames);
	}

	public Entry getEntry(int rowNumber, int columnNumber) {
		return rows.get(rowNumber).entries.get(columnNumber);
	}

	private boolean isLinearlyDependant() {
		for (int index = 0; index < rows.size(); index++) {
			Row outerRow = rows.get(index);
			for (int innerIndex = index + 1; innerIndex < rows.size(); innerIndex++) {
				Row innerRow = rows.get(innerIndex);
				if (outerRow.isSubsetOf(innerRow)) {
					return true;
				} else if (innerRow.isSubsetOf(outerRow)) {
					return true;
				}
			}
		}
		return false;

	}

	public AugmentedMatrix simplify() {
		AugmentedMatrix that = new AugmentedMatrix(this);

		int rowCount = that.rows.size();

		for (int rowIndex = 0; rowIndex < rowCount; rowIndex++) {
			for (int subRow = rowIndex + 1; subRow < rowCount; subRow++) {
				Row r1 = that.rows.get(rowIndex);
				Row r2 = that.rows.get(subRow);

				if (r1.isSubsetOf(r2)) {
					that = that.subtractAndReplace(r2, r1);
				} else if (r2.isSubsetOf(r1)) {
					that = that.subtractAndReplace(r1, r2);
				}
			}
		}

		return that;
	}

	public AugmentedMatrix makeLinearlyIndependant() {
		AugmentedMatrix retVal = this;

		while (retVal.isLinearlyDependant()) {
			retVal = retVal.makeFirstReduction();
		}
		return retVal;
	}

	private AugmentedMatrix makeFirstReduction() {
		for (int index = 0; index < rows.size(); index++) {
			Row outerRow = rows.get(index);
			for (int innerIndex = index + 1; innerIndex < rows.size(); innerIndex++) {
				Row innerRow = rows.get(innerIndex);
				if (outerRow.isSubsetOf(innerRow)) {
					return this.subtractAndReplace(outerRow, innerRow);
				} else if (innerRow.isSubsetOf(outerRow)) {
					return this.subtractAndReplace(innerRow, outerRow);
				}
			}
		}
		return this;
	}

	public AugmentedMatrix toReducedRowEchelonForm2() {
		AugmentedMatrix that = new AugmentedMatrix(this);
		//System.out.printf("Starting Matrix:%n%s%n", that);

		int columnCount = that.columnVariableNames.size();
		int rowCount = that.rows.size();

		int columnIndex = -1;
		//First, form the Upper Right traingle
		for (int rowIndex = 0; rowIndex < rowCount && columnIndex < columnCount-1; rowIndex++) {
			columnIndex++;
			Integer targetColumn = that.findNextPivotColumn(rowIndex, columnIndex);
			if (targetColumn.intValue() != columnIndex) {
				List<Integer> allColumns = that.columnVariableNames.stream().map(cvn -> cvn.getColumnIndex())
						.collect(Collectors.toList());
				allColumns.remove(targetColumn);
				allColumns.add(columnIndex, targetColumn);
				that = that.reorderColumns(allColumns);
				//System.out.printf("Reordered columns.  Matrix is now%n%s%n", that);
			}
			Entry value = that.getEntry(rowIndex, columnIndex);
			//System.out.printf("Entry at %d,%d is %s...", rowIndex, columnIndex, String.valueOf(value.coefficient));

			//Ensure that the value along the main diagonal is 1
			while (value != null && value.coefficient.isZero()) {
				int toSwap = that.findHighestCoefficientEntryUnderRow(rowIndex, columnIndex);
				//System.out.printf("...looking for row to swap with...");
				if (toSwap < 0) {
					//System.out.printf("...no row found. Moving to next pivot...");
					++columnIndex;
					if(columnIndex >= this.columnVariableNames.size()) {
						//System.out.printf("No pivot found...");
						value = null;
					} else {
						value = that.getEntry(rowIndex, columnIndex);
						//System.out.printf("Entry at %d,%d is %s...", rowIndex, columnIndex, String.valueOf(value.coefficient));
					}
				} else {
					//System.out.printf("...Swapping rows %d and %d...", rowIndex, toSwap);
					that = that.swapRows(toSwap, rowIndex);
					value = that.getEntry(rowIndex, columnIndex);
					//System.out.printf("Swapped Rows.  Matrix is now%n%s%n", that);
					//System.out.printf("Entry at %d,%d is %s...", rowIndex, columnIndex, String.valueOf(value.coefficient));
				}
			}
			if (value != null && value.coefficient.isNegative()) {
				//System.out.printf("...scaling row by a factor of -1...");
				that = that.scaleRow(rowIndex, RationalNumber.of(-1));				
				//System.out.printf("Scaled Row.  Matrix is now%n%s%n", that);
				value = that.getEntry(rowIndex, columnIndex);
			}
			if (value != null && value.coefficient.isNotZero()) {
				if (value.coefficient.notEquals(1)) {
					RationalNumber inverse = value.coefficient.multiplicativeInverse();
					//System.out.printf("...scaling row by a factor of %s...", inverse);
					that = that.scaleRow(rowIndex, inverse);
					//System.out.printf("Scaled Row.  Matrix is now%n%s%n", that);
					value = that.getEntry(rowIndex, columnIndex);
				}

				List<Integer> rowsWithColumnNotZero = that.getRowsWithColumnNotZero(columnIndex);
				//do not yet subtract out from rows above;
				for (int index = 0; index <= rowIndex; index++) {
					rowsWithColumnNotZero.remove(Integer.valueOf(index));
				}
				for (Integer rowToProcess : rowsWithColumnNotZero) {
					Entry rowValue = that.getEntry(rowToProcess.intValue(), columnIndex);
					RationalNumber coefficientTest = rowValue.coefficient;
					Row minuend = that.getRows().get(rowToProcess.intValue());
					Row subtrahend = that.getRows().get(rowIndex);
					subtrahend = subtrahend.multiplyRowByScalar(coefficientTest);
					//System.out.printf("Subtracting %s x row %d from row %d...", coefficientTest, rowIndex, rowToProcess);
					that = that.subtractAndReplace(minuend, subtrahend);
				}
			}
			//System.out.printf("Column Complete. Matrix is now:%n%n%s%n%n", that);
		}
		//System.out.printf("Upper Right triangle formed:%n%s%n", that);
		//Now, do the pivoting
		for(int row = that.rows.size()-1; row >= 0; row--) {
			Row subtrahend = that.rows.get(row);
			int pivotColumn = subtrahend.getPivotColumnPosition();
			if(pivotColumn >= 0) {
				for(int subRow = row-1; subRow >= 0; subRow--) {
					Entry rowValue = that.getEntry(subRow, pivotColumn);
					RationalNumber coefficientTest = rowValue.coefficient;
					if(coefficientTest.isNotZero()) {
						Row minuend = that.rows.get(subRow);
						subtrahend = that.rows.get(row);
						subtrahend = subtrahend.multiplyRowByScalar(coefficientTest);
						//System.out.printf("Subtracting %s x row %d from row %d...", coefficientTest, row, subRow);
						that = that.subtractAndReplace(minuend, subtrahend);
					}
				}
			}
		}
		//System.out.printf("Final Matrix:%n%s%n", that);

		return that;
	}

	private Integer findNextPivotColumn(int startingRowIndex, int startingColumnIndex) {
		Integer bestColumnIndex = null;
		RationalNumber highestCoefficient = null;
		int greatestZeroCount = -1;
		
//		Row highestSummedRemainingRow = null;
//		for(int rowIndex = startingRowIndex; rowIndex < rows.size(); rowIndex++) {
//			if(highestSummedRemainingRow == null || rows.get(rowIndex).getSum().greaterThan(highestSummedRemainingRow.getSum())) {
//				highestSummedRemainingRow = rows.get(rowIndex);
//			}
//		}
//		List<Integer> columnsToConsider = highestSummedRemainingRow.entries.stream().filter(e->e.getValue().isNotZero()).map(e->e.getVariable().getColumnIndex()).collect(Collectors.toList());		
		
		for(int columnIndex = startingColumnIndex; columnIndex < this.columnVariableNames.size(); columnIndex++) {
//			if(columnsToConsider.contains(Integer.valueOf(columnIndex))) {
			List<Entry> columnVector = this.getColumnVector(columnIndex);
			RationalNumber columnGreatestCoefficient = null;
			int columnZeroCount = 0;
			for(Entry e : columnVector) {
				if(e.coefficient.isZero()) {
					++columnZeroCount;
				} else if(columnGreatestCoefficient == null || e.coefficient.abs().greaterThan(columnGreatestCoefficient)) {
					columnGreatestCoefficient = e.coefficient.abs();
				}
			}
			if(bestColumnIndex == null || columnZeroCount > greatestZeroCount) {
				bestColumnIndex = Integer.valueOf(columnIndex);
				highestCoefficient = columnGreatestCoefficient;
				greatestZeroCount = columnZeroCount;
			} else if(greatestZeroCount == columnZeroCount && columnGreatestCoefficient.greaterThan(highestCoefficient)) {
				bestColumnIndex = Integer.valueOf(columnIndex);
				highestCoefficient = columnGreatestCoefficient;
			}
//			}
		}
		return bestColumnIndex == null?Integer.valueOf(startingColumnIndex):bestColumnIndex;
	}

	public AugmentedMatrix toReducedRowEchelonForm() {
		AugmentedMatrix that = new AugmentedMatrix(this);
		//System.out.printf("Starting Matrix:%n%s%n", that);

		int columnCount = that.columnVariableNames.size();
		int rowCount = that.rows.size();

		for (int rowIndex = 0; rowIndex < rowCount; rowIndex++) {
			for (int pivotColumn = rowIndex; pivotColumn < columnCount; pivotColumn++) {
				Entry value = that.getEntry(rowIndex, pivotColumn);
				//System.out.printf("Entry at %d,%d is %s...", rowIndex, pivotColumn, String.valueOf(value.coefficient));
				if (value.coefficient.notEquals(1)) {
					if (value.coefficient.isNegative()) {
						////System.out.printf("...scaling row by a factor of -1.0...");
						that = that.scaleRow(rowIndex, RationalNumber.of(-1));
						--pivotColumn; // WARNING: ABUSE OF LOOP INDEX. TREAD WITH
											// CAUTION;
					} else if (value.coefficient.isZero()) {
						int toSwap = that.findHighestSumCoefficientRatioEntryUnderRow(rowIndex, pivotColumn);
						//System.out.printf("...looking for row to swap with...");
						if (toSwap < 0) {
							//System.out.printf("...no row found. Moving to next pivot.%n");
						} else {
							//System.out.printf("...Swapping rows %d and %d...", rowIndex, toSwap);
							that = that.swapRows(toSwap, rowIndex);
							--pivotColumn; // WARNING: ABUSE OF LOOP INDEX. TREAD WITH
												// CAUTION;
						}
					} else {
						RationalNumber inverse = value.coefficient.multiplicativeInverse();
						//System.out.printf("...scaling row by a factor of %s...", inverse);
						that = that.scaleRow(rowIndex, inverse);
						--pivotColumn; // WARNING: ABUSE OF LOOP INDEX. TREAD WITH
											// CAUTION;
					}
				} else {
					List<Integer> rowsWithColumnNotZero = that.getRowsWithColumnNotZero(pivotColumn);
					rowsWithColumnNotZero.remove(Integer.valueOf(rowIndex));
					for (Integer rowToProcess : rowsWithColumnNotZero) {
						Entry rowValue = that.getEntry(rowToProcess.intValue(), pivotColumn);
						RationalNumber coefficientTest = rowValue.coefficient;
						Row minuend = that.getRows().get(rowToProcess.intValue());
						Row subtrahend = that.getRows().get(rowIndex);
						subtrahend = subtrahend.multiplyRowByScalar(coefficientTest);
						//System.out.printf("Subtracting %s x row %d from row %d...", coefficientTest, rowIndex, rowToProcess);
						that = that.subtractAndReplace(minuend, subtrahend);
					}
					pivotColumn = columnCount;// WARNING: ABUSE OF LOOP INDEX. TREAD
														// WITH CAUTION;
				}
				//System.out.printf("Column Complete. Matrix is now:%n%n%s%n%n", that);
			}
		}
		//System.out.printf("Final Matrix:%n%s%n", that);

		return that;
	}

	private int findFirstNonZeroEntryUnderRow(int rowIndex, int column) {
		for (int row = rowIndex + 1; row < this.rows.size(); row++) {
			Entry entry = this.getEntry(row, column);
			if (entry.coefficient.notEquals(0)) {
				return row;
			}
		}
		return -1;
	}

	
	private int findHighestSumCoefficientRatioEntryUnderRow(int rowIndex, int column) {
		int bestRow = -1;
		RationalNumber bestValue = null;
		for (int row = rowIndex + 1; row < this.rows.size(); row++) {
			Entry entry = this.getEntry(row, column);
			if (entry.coefficient.notEquals(0)) {
				RationalNumber test = this.rows.get(rowIndex).getSum().divideBy(entry.coefficient);
				
				if (bestValue == null || bestValue.lessThan(test)) {
					bestRow = row;
					bestValue = entry.coefficient;
				}
			}
		}
		return bestRow;
	}

	
	private int findHighestCoefficientEntryUnderRow(int rowIndex, int column) {
		int bestRow = -1;
		RationalNumber highestValue = null;
		for (int row = rowIndex + 1; row < this.rows.size(); row++) {
			Entry entry = this.getEntry(row, column);
			if (entry.coefficient.notEquals(0)) {
				if (highestValue == null || highestValue.lessThan(entry.coefficient)) {
					bestRow = row;
					highestValue = entry.coefficient;
				}
			}
		}
		return bestRow;
	}

	private int findHighestSumNonZeroEntryUnderRow(int rowIndex, int column) {
		int bestRow = -1;
		RationalNumber highestSum = null;
		for (int row = rowIndex + 1; row < this.rows.size(); row++) {
			Entry entry = this.getEntry(row, column);
			if (entry.coefficient.notEquals(0)) {
				RationalNumber rowSum = this.rows.get(rowIndex).sum;
				if (highestSum == null || highestSum.lessThan(rowSum)) {
					bestRow = row;
					highestSum = rowSum;
				}
			}
		}
		return bestRow;
	}

	private List<Integer> getRowsWithColumnNotZero(int column) {
		List<Integer> retVal = new ArrayList<>();
		for (int row = 0; row < this.rows.size(); row++) {
			Entry entry = this.getEntry(row, column);
			if (entry.coefficient.notEquals(0)) {
				retVal.add(Integer.valueOf(row));
			}
		}
		return retVal;
	}

	public AugmentedMatrix scaleRow(int rowIndex, RationalNumber scalar) {
		AugmentedMatrix that = new AugmentedMatrix(this);
		Row aRow = that.getRows().get(rowIndex);
		Row newRow = aRow.multiplyRowByScalar(scalar);
		that.rows.set(rowIndex, newRow);
		return that;
	}

	public List<Entry> getColumnVector(int columnIndex) {
		List<Entry> retVal = new ArrayList<>();
		for (int row = 0; row < this.rows.size(); row++) {
			retVal.add(this.getEntry(row, columnIndex));
		}
		return retVal;
	}

	public List<Variable> getPositiveOnlyFreeVariables() {
		List<Variable> retVal = new ArrayList<>();
		List<Variable> freeVariables = this.getFreeVariables();
		for (Variable var : freeVariables) {
			boolean varIsPositiveOnly = true;
			List<Entry> cVector = this.getColumnVector(var.columnIndex);
			for (Entry e : cVector) {
				if (e.coefficient.lessThan(RationalNumber.of(0))) {
					varIsPositiveOnly = false;
				}
			}
			if (varIsPositiveOnly) {
				retVal.add(var);
			}
		}
		return retVal;
	}

	public List<Variable> getFreeVariables() {
		List<Variable> retVal = new ArrayList<>();
		for (int index = 0; index < this.columnVariableNames.size(); index++) {
			Variable var = this.columnVariableNames.get(index);
			List<Entry> columnVector = this.getColumnVector(index);

			Entry oneEntry = null;
			boolean freeVar = false;
			for (Entry e : columnVector) {
				if (e.coefficient.isNotZero() && oneEntry == null) {
					oneEntry = e;
				} else if (e.coefficient.isNotZero()) {
					freeVar = true;
				}
			}
			if (freeVar) {
				retVal.add(var);
			}
		}
		return retVal;
	}

	public boolean hasSolution() {
		for (Row r : this.rows) {
			if (r.isZeroRow() && r.sum.notEquals(0)) {
				return false;
			}
		}
		return true;
	}

	public AugmentedMatrix reorderColumns(List<Integer> newColumnOrder) {
		List<String> thatVariableNames = new ArrayList<>();
		for (Integer i : newColumnOrder) {
			thatVariableNames.add(this.columnVariableNames.get(i.intValue()).varName);
		}
		AugmentedMatrix that = new AugmentedMatrix(thatVariableNames);
		for (Row r : this.rows) {
			Row newRow = new Row();
			newRow.sum = r.sum;
			for (int newIndex = 0; newIndex < newColumnOrder.size(); newIndex++) {
				Integer oldIndex = newColumnOrder.get(newIndex);
				Variable var = that.columnVariableNames.get(newIndex);
				newRow.addEntry(new Entry(var, r.entries.get(oldIndex.intValue()).coefficient));
			}
			that.rows.add(newRow);
		}
		return that;
	}

	public String getHeader() {
		return String.join(" ", this.columnVariableNames.stream()
				.map(v -> String.format("%s=%s", v.varName, v.value.orElse(null))).collect(Collectors.toList()));
	}

	public void readSolution() {
		for (int index = 0; index < this.columnVariableNames.size(); index++) {
			Variable var = this.columnVariableNames.get(index);
			if (var.getValue().isEmpty()) {
				for (Row r : this.getRows()) {
					Entry e = r.getEntries().get(var.getColumnIndex());
					if (e.coefficient.isNotZero()) {
						RationalNumber solution = r.getSum().divideBy(e.coefficient);
						r.sum = RationalNumber.of(0);
						e.coefficient = RationalNumber.of(0);
						var.value = Optional.of(solution);
					}
				}
			}
		}
	}

	public AugmentedMatrix transformToNonNegativeIntegralSolution() {
		List<Row> newRows = new ArrayList<>();
		for (Row r : this.rows) {
			if (r.sum.isWhole()) {
				newRows.add(new Row(r));
			} else {
				if (r.sum.isNegative()) {
					r = r.multiplyRowByScalar(RationalNumber.of(-1));
				}
				if (!r.sum.isInteger()) {
					r = r.multiplyRowByScalar(RationalNumber.of(r.sum.getDenominator()));
				}
				newRows.add(r);
			}
		}
		AugmentedMatrix that = new AugmentedMatrix(this);
		that.setRows(newRows);
		return that;
	}

	private void setRows(List<Row> newRows) {
		for (Row r : newRows) {
			for (int index = 0; index < r.entries.size(); index++) {
				r.entries.get(index).variable = this.columnVariableNames.get(index);
			}
		}
		this.rows = newRows;
	}

	public AugmentedMatrix assumeValue(Variable var, RationalNumber assumedValue) {
		AugmentedMatrix that = new AugmentedMatrix(this);
		Variable thatVar = that.getVariables().get(var.getColumnIndex());
		thatVar.value = Optional.of(assumedValue);
		for (Row r : that.rows) {
			Entry e = r.entries.get(var.getColumnIndex());
			RationalNumber coefficient = e.coefficient;
			if (coefficient.isNotZero()) {
				RationalNumber value = assumedValue.multiply(coefficient);
				r.sum = r.sum.subtract(value);
				e.coefficient = RationalNumber.of(0);
			}
		}

		//Check for zeros
		Set<Entry> entriesToZero = new HashSet<>();
		for (Row r : that.rows) {
			List<Entry> rowEntriesToZero = new ArrayList<>();
			if (r.getSum().isZero()) {
				boolean allEntriesPositive = true;
				for (Entry e : r.getEntries()) {
					if (e.getValue().isNegative()) {
						allEntriesPositive = false;
					}
					if (e.getValue().isPositive()) {
						rowEntriesToZero.add(e);
					}
				}
				if (allEntriesPositive) {
					entriesToZero.addAll(rowEntriesToZero);
				}
			}
		}
		for (Entry e : entriesToZero) {
			Variable v = e.getVariable();
			v.value = Optional.of(RationalNumber.of(0));
			for (Row r : that.getRows()) {
				Entry toZero = r.entries.get(var.columnIndex);
				toZero.coefficient = RationalNumber.of(0);
			}
		}

		return that;
	}

	public RationalNumber sumColumnVector(Integer columnIndex) {
		RationalNumber sum = RationalNumber.of(0);
		List<Entry> columnVector = this.getColumnVector(columnIndex);
		for (Entry e : columnVector) {
			sum = sum.add(e.coefficient);
		}
		return sum;
	}

	public AugmentedMatrix toNnsaic() {
		AugmentedMatrix that = new AugmentedMatrix(this);
		for (int rowIndex = 0; rowIndex < rows.size(); rowIndex++) {
			Row r = that.rows.get(rowIndex);
			for (int entryIndex = 0; entryIndex < this.columnVariableNames.size(); entryIndex++) {
				RationalNumber q = r.entries.get(entryIndex).coefficient;
				if (!q.isInteger()) {
					r = r.multiplyRowByScalar(RationalNumber.of(q.getDenominator()));
				}
			}
			if (!r.sum.isInteger()) {
				r = r.multiplyRowByScalar(RationalNumber.of(r.sum.getDenominator()));
			}
			if (r.sum.isNegative()) {
				r = r.multiplyRowByScalar(RationalNumber.of(-1));
			}

			that.rows.set(rowIndex, r);
		}
		return that;
	}

}
