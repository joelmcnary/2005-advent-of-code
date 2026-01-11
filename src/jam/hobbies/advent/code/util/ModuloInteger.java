/*
 * Created on Dec 4, 2025
 */
package jam.hobbies.advent.code.util;

public class ModuloInteger {

	private int modulus;
	private int currentValue;
	
	public ModuloInteger(int value, int modulus) {
		this.modulus = modulus;
		this.addValue(value);
	}
	
	public int addValue(int value) {

		System.out.println("Adding " + value + " to " + currentValue);
		int absValue = Math.abs(value);
		int crosses = absValue / modulus;
		int modulo = absValue % modulus;
		int oldValue = currentValue;
		if(modulo == 0) {
			--crosses;
		}
		if(value < 0) {
			modulo = -1*modulo;
		}
		currentValue += modulo;
		while(currentValue < 0) {			
			currentValue += modulus;
			if(oldValue != 0 && currentValue != 0) {
			System.out.println("Crossing threshold L");
			++crosses;
			}
		}
		while(currentValue >= modulus) {
			currentValue -= modulus;
			if(oldValue != 0 && currentValue != 0) {
			System.out.println("Crossing threshold R");
			++crosses;
			}
		}
		System.out.println("Threshold Crosses: " + crosses);
		System.out.println("New Value:" + currentValue);
		return crosses;
		
	}

	public int getCurrentValue() {
		return currentValue;
	}

}
;
