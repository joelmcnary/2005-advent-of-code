/*
 * Created on Jan 20, 2026
 */
package jam.hobbies.advent.code.util;

public class Pair<T> {
	private T first;
	private T second;
	
	public Pair(T f, T s) {
		first = f;
		second = s;
	}
	
	public T getFirst() {
		return first;
	}
	
	public T getSecond() {
		return second;
	}
}
