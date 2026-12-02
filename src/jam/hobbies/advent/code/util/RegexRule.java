/*
 * Created on Jun 17, 2026
 */
package jam.hobbies.advent.code.util;

public class RegexRule {
	private String pattern;
	private boolean valid;
	
	public static RegexRule of(String pattern, boolean valid) {
		RegexRule retVal = new RegexRule();
		retVal.pattern = pattern;
		retVal.valid = valid;
		return retVal;
	}
	
	public boolean meetsRule(String str) {
		return str.matches(pattern) == valid;
	}
	
	public String toString() {
		return valid?pattern:"NOT("+pattern+")";
	}			
}