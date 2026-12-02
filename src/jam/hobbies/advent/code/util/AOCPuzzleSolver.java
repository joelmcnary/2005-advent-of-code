/*
 * Created on May 30, 2026
 */
package jam.hobbies.advent.code.util;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public abstract class AOCPuzzleSolver<T> {

	private static final String DATA_LOCATION = "C:/test/aoc/";
	
	public static enum PuzzleMode {
		TEST,
		SOLUTION
	}

	private PuzzleMode mode;
	private List<String> input;
	private List<PrintStream> outs;
	
	public AOCPuzzleSolver() {
		super();
		outs = new ArrayList<>();
		outs.add(System.out);
	}
	
	
	private static String getYearPackage(Class<?> clazz) {
		String className = clazz.getName();
		int lastIndex = className.lastIndexOf('.');
		int penultimateIndex = className.substring(0, lastIndex).lastIndexOf('.');
		return className.substring(penultimateIndex + 1, lastIndex);		
	}

	private static String getSolutionClassName(Class<?> clazz) {
		String className = clazz.getName();
		String solutionClassName = className.substring(className.lastIndexOf('.') + 1);
		if(solutionClassName.contains("$")) {
			solutionClassName = solutionClassName.substring(0, solutionClassName.indexOf('$'));
		}
		return solutionClassName;
	}

	
	public AOCPuzzleSolver<T> prepare(PuzzleMode mode) throws IOException {
		String basicClassName = AOCPuzzleSolver.getSolutionClassName(this.getClass());
		String yearPackage = AOCPuzzleSolver.getYearPackage(this.getClass());
		if(yearPackage.startsWith("year")) {
			yearPackage = yearPackage.substring("year".length());
		}
		String dataLocation = yearPackage + "/" + basicClassName + "Data.txt";
		String testDataLocation = yearPackage + "/" + basicClassName + "TestData.txt";
		
		return this.prepare(dataLocation, testDataLocation, mode);
	}
	
	public AOCPuzzleSolver<T> prepare(String dataLocation, String testDataLocation, PuzzleMode mode) throws IOException {
		this.mode = mode;
		String inputFileName = dataLocation;
		if (mode.equals(PuzzleMode.TEST)) {
			inputFileName = testDataLocation;
		}
		if(inputFileName.startsWith("/")) {
			inputFileName = inputFileName.substring(1);
		}
		inputFileName =  DATA_LOCATION + inputFileName;
		this.outputMessage("Loading from location %s%n", inputFileName);

		this.input = Files.readAllLines(Path.of(inputFileName));
		return this;
	}

	public void process() {
		long start = System.currentTimeMillis();
		long originalStart = start;
		T parsedData;
		try {
			parsedData = this.parseData(input);
		} catch (IOException e) {
			this.outputMessage("Unable to parse input data.");
			e.printStackTrace();
			throw new IllegalArgumentException("Bad data input!");
		}
		long end = System.currentTimeMillis();
		this.outputMessage("Data parsed in %d millis%n", (end-start));
		
		start = end;
		processPart1(parsedData);
		end = System.currentTimeMillis();
		this.outputMessage("Part 1 processed in %d millis%n", (end-start));
		
		start = end;
		processPart2(parsedData);
		end = System.currentTimeMillis();
		this.outputMessage("Part 2 processed in %d millis%n", (end-start));
		this.outputMessage("total Processing Time: %d millis%n", (end-originalStart));
	}

	protected abstract T parseData(List<String> input) throws IOException;

	protected abstract void processPart1(T parsedData);

	protected abstract void processPart2(T parsedData);
	
	public void testMessage(String formattedMessage, Object... args) {
		if(this.isTest()) {
			this.outputMessage(formattedMessage, args);
		}
	}
	
	public void outputMessage(String formattedMessage, Object... args) {
		for(PrintStream out : outs) {
			out.printf(formattedMessage+"%n", args);
		}
	}
	
	public void turnOnDefaultOutputLog() throws IOException {
		String basicClassName = AOCPuzzleSolver.getSolutionClassName(this.getClass());
		String yearPackage = AOCPuzzleSolver.getYearPackage(this.getClass());
		if(yearPackage.startsWith("year")) {
			yearPackage = yearPackage.substring("year".length());
		}
		String dataLocation = yearPackage + "/" + basicClassName + ".log";
		String outputFileName = DATA_LOCATION + dataLocation;
		
		this.addOutputLog(outputFileName);
	}
	
	private void addOutputLog(String outputFileName) throws IOException {
		PrintStream ps = new PrintStream(new FileOutputStream(outputFileName));
		this.outs.add(ps);
	}

	protected boolean isTest() {
		return mode.equals(PuzzleMode.TEST);
	}
}
