/*
 * Created on Dec 15, 2025
 */
package jam.hobbies.advent.code.util;

public final class Range {
	private long start;
	private long end;

	public static Range ofLength(long begin, long length) {
		return new Range(begin, begin + (length-1));
	}
	
	public Range(long begin, long end2) {
		this.start = begin;
		this.end = end2;
	}

	public boolean isInRange(long id) {
		return id >= start && id <= end;
	}
	
	public Long getStart() {
		return start;
	}
	
	public Long getEnd() {
		return end;
	}

	public boolean overlaps(Range that) {
		Range minStart = that.start < this.start?that:this;
		Range maxStart = that.start < this.start?this:that;
		
		return minStart.end >= maxStart.start;
	}

	public Range mergeIn(Range that) {
		return new Range(Math.min(this.start,  that.start), Math.max(this.end, that.end));
	}
	
	public String toString() {
		return "" + start + "-" + end;
	}

	public long getNumValueInRange() {
		return (end-start)+1;
	}
	
	public boolean contains(long value) {
		long min = Math.min(start, end);
		long max = Math.max(start, end);
		
		return value >= min && value <= max;
	}
}