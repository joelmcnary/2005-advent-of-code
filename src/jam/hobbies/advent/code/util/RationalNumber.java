/*
 * Created on Dec 29, 2025
 */
package jam.hobbies.advent.code.util;

import java.util.List;

public class RationalNumber extends Number implements Comparable<RationalNumber> {

	public static class ProperForm {
		private long wholePart;
		private RationalNumber fraction;

		public long getWholePart() {
			return this.wholePart;
		}

		public RationalNumber getFraction() {
			return this.fraction;
		}
	}

	private static final long serialVersionUID = 542718053118948458L;

	private long numerator;
	private long denominator = 1L;

	private RationalNumber(long n, long d) {
		if (d < 0) {
			this.numerator = -n;
			this.denominator = -d;
		} else if (d > 0) {
			this.numerator = n;
			this.denominator = d;
		}
		if (d == 0) {
			throw new IllegalArgumentException("Divide By Zero!");
		}

		if (n == 0) {
			this.denominator = 1;
		}
	}

	public long getNumerator() {
		return this.numerator;
	}

	public long getDenominator() {
		return this.denominator;
	}

	public static RationalNumber of(int that) {
		return new RationalNumber(that, 1);
	}

	public static RationalNumber of(long that) {
		return new RationalNumber(that, 1);
	}

	@Override
	public int intValue() {
		return (int) (numerator / denominator);
	}

	@Override
	public long longValue() {
		return (numerator / denominator);
	}

	@Override
	public float floatValue() {
		return (float) ((float) numerator / (float) denominator);
	}

	@Override
	public double doubleValue() {
		return (double) ((double) numerator / (double) denominator);
	}

	public RationalNumber multiply(RationalNumber that) {
		return new RationalNumber(this.numerator * that.numerator, this.denominator * that.denominator).simplify();
	}

	public RationalNumber divideBy(RationalNumber that) {
		return this.multiply(that.multiplicativeInverse());
	}

	public RationalNumber subtract(RationalNumber that) {
		return this.add(new RationalNumber(-1 * that.numerator, that.denominator));
	}

	public RationalNumber add(RationalNumber that) {
		if (that.denominator == this.denominator) {
			return new RationalNumber(this.numerator + that.numerator, this.denominator).simplify();
		} else {
			long newDenom = lcm(this.denominator, that.denominator);
			long thisScalar = newDenom / this.denominator;
			long thatScalar = newDenom / that.denominator;

			long scaledThis = thisScalar * this.numerator;
			long scaledThat = thatScalar * that.numerator;

			return new RationalNumber(scaledThis + scaledThat, newDenom).simplify();
		}
	}

	public RationalNumber simplify() {
		if(denominator == 1) {
			return this;
		}
		long scale = gcd(numerator, denominator);
		return new RationalNumber(this.numerator / scale, this.denominator / scale);
	}

	private static long lcm(long l1, long l2) {
		if (l1 % l2 == 0) {
			return l1;
		}
		if (l2 % l1 == 0) {
			return l2;
		}
		return (l1 * l2) / gcd(l1, l2);
	}

	private static long gcd(long l1, long l2) {
		if (l2 == 0) {
			return l1;
		}
		return gcd(l2, l1 % l2);
	}

	public String toString() {
		if (denominator == 1) {
			return String.valueOf(numerator);
		} else {
			return String.format("%d/%d", numerator, denominator);
		}
	}

	public int compareTo(RationalNumber that) {
		if (that == null) {
			return 1;
		}
		return (int) this.subtract(that).numerator;
	}

	public boolean greaterThan(RationalNumber that) {
		return this.compareTo(that) > 0;
	}

	public RationalNumber multiplicativeInverse() {
		return new RationalNumber(this.denominator, this.numerator);
	}

	public RationalNumber additiveInverse() {
		return new RationalNumber(-1 * this.numerator, this.denominator);
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + (int) (this.denominator ^ (this.denominator >>> 32));
		result = prime * result + (int) (this.numerator ^ (this.numerator >>> 32));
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
		RationalNumber that = (RationalNumber) obj;
		return this.compareTo(that) == 0;
	}

	public boolean equals(int that) {
		return this.equals(RationalNumber.of(that));
	}

	public boolean notEquals(int that) {
		return !this.equals(RationalNumber.of(that));
	}

	public boolean lessThan(RationalNumber that) {
		return this.compareTo(that) < 0;
	}

	public ProperForm toProperForm() {
		long multiplier = 1;
		long workingN = numerator;
		if (this.isNegative()) {
			multiplier = -1;
			workingN *= multiplier;
		}
		ProperForm retVal = new ProperForm();
		retVal.wholePart = multiplier * (workingN / denominator);
		if (retVal.wholePart == 0) {
			workingN = numerator;
		}
		retVal.fraction = new RationalNumber(workingN % denominator, denominator);
		return retVal;
	}

	public boolean isInteger() {
		return this.simplify().denominator == 1L;
	}

	public boolean isNatural() {
		return this.isInteger() && this.isPositive();
	}

	public boolean isPositive() {
		return this.numerator > 0;
	}

	public boolean isWhole() {
		return this.isInteger() && !this.isNegative();
	}

	public boolean isNegative() {
		return this.numerator < 0;
	}

	public boolean isZero() {
		return this.numerator == 0;
	}

	public static RationalNumber ceil(RationalNumber q1) {
		ProperForm properForm = q1.toProperForm();
		if (properForm.getFraction().isZero()) {
			return q1;
		} else {
			return RationalNumber.of(properForm.wholePart + 1);
		}
	}

	public static RationalNumber floor(RationalNumber q1) {
		ProperForm properForm = q1.toProperForm();
		if (properForm.getFraction().isZero()) {
			return q1;
		} else {
			return RationalNumber.of(properForm.wholePart);
		}
	}

	public RationalNumber mod(RationalNumber that) {
		if(this.denominator == 1L && that.denominator == 1L) {
			return RationalNumber.of(this.numerator % that.numerator);
		}

		RationalNumber q = this.divideBy(that);
		ProperForm p = q.toProperForm();
		return RationalNumber.of(p.fraction.numerator);
	}

	//m1d is mod with offset 1
	public RationalNumber m1d(RationalNumber that) {
		RationalNumber m0d = this.mod(that);
		if (m0d.isZero()) {
			return that;
		} else {
			return m0d;
		}
	}

	public static RationalNumber min(RationalNumber q1, RationalNumber q2) {
		if (q1 == null && q2 == null) {
			return null;
		}
		if (q1 == null) {
			return q1;
		}
		if (q2 == null) {
			return q2;
		}
		if (q1.greaterThan(q2)) {
			return q2;
		}
		return q1;
	}

	public static RationalNumber max(RationalNumber q1, RationalNumber q2) {
		if (q1 == null && q2 == null) {
			return null;
		}
		if (q1 == null) {
			return q2;
		}
		if (q2 == null) {
			return q1;
		}
		if (q1.greaterThan(q2)) {
			return q1;
		}
		return q2;
	}

	public static RationalNumber abs(RationalNumber q) {
		if (q.numerator < 0) {
			return new RationalNumber(-1 * q.numerator, q.denominator);
		} else {
			return q;
		}
	}

	public boolean isNotZero() {
		return !this.isZero();
	}

	public RationalNumber abs() {
		return RationalNumber.abs(this);
	}

	public boolean matchesSign(RationalNumber that) {
		return (this.isNegative() && that.isNegative()) ||
				(this.isPositive() && that.isPositive());
	}

	public static RationalNumber gcd(List<RationalNumber> qs) {
		if (qs == null || qs.isEmpty()) {
			return null;
		}
		if (qs.size() == 1) {
			return qs.get(0);
		}
		RationalNumber gcd = qs.get(0).gcdWith(qs.get(1));
		for (int index = 2; index < qs.size(); index++) {
			gcd = gcd.gcdWith(qs.get(index));
		}

		return gcd;
	}

	public static RationalNumber lcm(List<RationalNumber> qs) {
		if (qs == null || qs.isEmpty()) {
			return null;
		}
		if (qs.size() == 1) {
			return qs.get(0);
		}
		RationalNumber min = RationalNumber.min(qs.get(0), qs.get(1));
		RationalNumber max = RationalNumber.max(qs.get(0), qs.get(1));
		RationalNumber lcm = max.lcmWith(min);
		
		for (int index = 2; index < qs.size(); index++) {
			max = RationalNumber.max(lcm, qs.get(index));
			min = RationalNumber.min(lcm, qs.get(index));
			lcm = max.lcmWith(min);
		}

		return lcm;
	}


	public RationalNumber gcdWith(RationalNumber that) {
		if (that.isZero()) {
			return this;
		}
		return that.gcdWith(this.mod(that));
	}
	
	public RationalNumber lcmWith(RationalNumber that) {
		RationalNumber gcd = this.gcdWith(that);
		RationalNumber lcm = this.multiply(that).divideBy(gcd);
		return lcm;
	}

	public static RationalNumber max(List<RationalNumber> qs) {
		if(qs == null || qs.isEmpty()) {
			return null;
		}
		RationalNumber max = qs.get(0);
		for(int index = 1; index < qs.size(); index++) {
			max = RationalNumber.max(max, qs.get(index));			
		}
		return max;
	}

	public static RationalNumber of(int i, int j) {
		return new RationalNumber(i, j);
	}
	
	public static RationalNumber of(long i, long j) {
		return new RationalNumber(i, j);
	}

}
