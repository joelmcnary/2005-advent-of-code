/*
 * Created on Dec 5, 2025
 */
package jam.hobbies.advent.code;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import jam.hobbies.advent.code.util.CombinationsCalculator;

public class Puzzle10MachineStartingViaBifurcation {

	public static final List<String> TEST_DATA = Arrays.asList(new String[] {

				"[#.#..##...] (1,2,4,6,7) (1,3,4) (1,2,5,6,7,8,9) (2,3,8,9) (0,1,3,7,8,9) (0,2,4,6,7,8,9) (0,1,9) (0,1,2,3,4,5,6,7,9) (2,4,5,7,8) (0,7) (5,7) (3,7,9) {48,64,66,40,47,47,51,92,42,82}:114",
//				"[.#.#.###.#] (0,5) (0,1,3,4,6,7,8) (0,1,2,5,6,7,8) (0,1,2,6,7,9) (3,4,6,8) (2,3,4,5,6) (0,1,2,3,4,6,8,9) (3,5,7) (1,3,6) (0,1,5,7,8,9) (2,3,5,6,7,8,9) (1,4) (4,8,9) {61,79,46,93,91,61,86,56,71,37}:129",		
//				"[#.#.#..#..] (0,1,2,5,6,7) (0,1,2,3,5,6,9) (0,3,4,7,8,9) (1,4,5,9) (1,5,8,9) (1,3,6,7,8,9) (0,1,2,3,4,6,7) (0,1,4,5,6,7,8) (3,4,5,7,8,9) (0,5,6,7,8) (2,6,7,9) (0,2,3,4,5,7,8,9) {29,35,24,25,37,48,28,41,24,35}",
//				"[#..##.#..] (0,1,2,3,4,5,7) (0,5,8) (0,5,6,7,8) (2,5,6) (0,1,2,4,6,7,8) (2,4,5,8) (0,1,2,4,7,8) (3,7) (1,2,3,5,6) (1,2,3) (2,4,6,7,8) {212,208,239,25,211,60,222,213,223}",
//				"[#.#..##...] (1,2,4,6,7) (1,3,4) (1,2,5,6,7,8,9) (2,3,8,9) (0,1,3,7,8,9) (0,2,4,6,7,8,9) (0,1,9) (0,1,2,3,4,5,6,7,9) (2,4,5,7,8) (0,7) (5,7) (3,7,9) {48,64,66,40,47,47,51,92,42,82}",
//				"[#..####] (1,3,4,6) (0,1,2,4,5) (0,2,3,4,5) (1,2) (1,2,4,6) (0,2,4,5,6) (0,1,2,3,4,5) (0,1,2,3,4) (0,1,3,4,5,6) {212,236,221,44,222,200,34}",
//				
//				
//				"[..#.#.#..#] (1,3,4,5,6,7,8,9) (0,2,3,4,7) (0,1,2,3,7,8,9) (0,1,2,3,4,9) (1,2,3,4,6,7,8) (0,1,2,3,5,6,7,8,9) (2,3,7) (1,2,5) (0,1,2,3,4,5,6,7,8) (1,4,5,8,9) (0,1,2,3,5,6,8,9) (0,1,3,7,8) (0,2,4,6,8,9) {87,134,107,105,80,83,69,86,116,84}:136",
//				"[.#...] (0) (0,1,3) (4) (1,2,3,4) (0,2) (0,1,3,4) (0,3,4) {36,12,15,28,32}:44",
//				"[#.....] (0,1) (0,3,5) (1,4) (1) (0,2) (1,2,3,4,5) (0,5) (2,3) {135,165,17,18,27,26}:174",
//				"[..#.###.#.] (0,3,4,5) (1,4,6) (2,9) (0,4) (2,4,7,8) (0,2,3,4,5,6,7,8,9) (1,6) (1,2,5,6,7) (0,4,7,8) (0,1,2,3,5,8,9) (0,3,4,5,6,7,8,9) (4,6,9) {56,51,67,27,82,44,70,56,49,58}:132",
//
//				"[.##...#.] (3,5,7) (0,1,3,4,6) (0,7) (1,2,3,5,6,7) (0,1,3,4,6,7) (0,2) (1,5) (0,2,3,5,6) (4,6) {61,49,44,72,45,59,75,41}:119",
//				"[...###] (1,3,4) (1,2) (4) (1,3,4,5) (0,1,2,5) (2,3,4) (0,1,2,3) (1,2,5) {31,60,59,57,54,26}:88",
//				"[#.#...] (1,2,3,4) (1,5) (0,1,3,4) (1,2) (0,1,4) (2,3,5) {1,34,30,15,13,9}:37",
//				"[.##.] (0,1) (0,2) (1,2,3) (1) (0,3) {45,42,28,29}:63",
//				"[.##..####] (0,1,2,3,4,5,8) (3,5) (1,2,5,6,7,8) (0,2,3,6,8) (4,8) (0,1,2,3,4,5,6,7) (4,5,6,7) (3,7) (1,3,5,6) {55,63,63,87,57,94,82,49,45}:115",
//				"[.####.] (1,2,3,4) (1,4,5) (2) (0,1,4,5) {13,28,20,2,28,26}:46",
//				"[..###..] (0,3,4,5,6) (0,5) (2,4,5,6) (1,5) (0,1,2,4,6) (2,3,4) {38,29,23,32,41,49,27}:72",
//
//				"[.##.] (3) (1,3) (2) (2,3) (0,2) (0,1) {3,5,4,7}:10",
//				"[...#.] (0,2,3,4) (2,3) (0,4) (0,1,2) (1,2,3,4) {7,5,12,7,2}:12",
//				"[.###.#] (0,1,2,3,4) (0,3,4) (0,1,2,4,5) (1,2) {10,11,11,5,10,5}:11",

	});

	public static final String INPUT_FILE = "C:/test/AoCPuzzle10Input.txt";
	public static final String OUTPUT_FILE = "C:/test/AoCPuzzle10Output.txt";

	public static class MachineData {
		String originalString;
		int requiredState;
		List<JoltageButton> availableJoltageButtons;
		int[] requiredJoltages;
		Integer expectedSolution;
		public int actualSolution;

		public MachineData(int requiredState, List<JoltageButton> availableJoltageButtons,
				int[] joltages, String original) {
			super();
			this.requiredState = requiredState;
			this.availableJoltageButtons = availableJoltageButtons;
			this.requiredJoltages = joltages;
			this.originalString = original;
		}

		public String toString() {
			return String.format("[%d], %s, {%s}", requiredState,
					availableJoltageButtons,
					Arrays.toString(requiredJoltages));
		}

		public List<MachineData> getJoltageButtonChoices() {
			if (availableJoltageButtons.size() <= requiredJoltages.length) {
				List<JoltageButton> newButtons = new ArrayList<>(availableJoltageButtons);
				Collections.reverse(newButtons);
				MachineData newData = new MachineData(this.requiredState, newButtons,
						requiredJoltages, originalString);

				return List.of(this, newData);
//				return this.buttonPermutations();
			}
			List<MachineData> retVal = new ArrayList<>();
			List<List<JoltageButton>> possibleButtonChoices = CombinationsCalculator.choose(availableJoltageButtons,
					requiredJoltages.length);
			for (List<JoltageButton> possibleButtons : possibleButtonChoices) {
				//ensure all buttons are there, but that the leftovers are at then end
				List<JoltageButton> leftoverButtons = new ArrayList<>(availableJoltageButtons);
				leftoverButtons.removeAll(possibleButtons);
				List<JoltageButton> newButtons = new ArrayList<>(possibleButtons);
				newButtons.addAll(leftoverButtons);
				MachineData newData = new MachineData(this.requiredState, newButtons,
						requiredJoltages, originalString);
				retVal.add(newData);
			}
			return retVal;
		}


		public String getOriginalString() {
			return originalString;
		}

	};

	public static class JoltageButton {
		String name;
		List<Integer> affectedRegisters;
		Integer initializationValue;

		public JoltageButton(List<Integer> registers, int buttonNumber, Integer initializationValue) {
			this.affectedRegisters = registers;
			this.name = String.valueOf((char) ('a' + buttonNumber));
			this.initializationValue = initializationValue;
		}

		public boolean isValidForRegister(int register) {
			return affectedRegisters.contains(Integer.valueOf(register));
		}

		public String toString() {
			return String.format("(%s)",
					String.join(",", affectedRegisters.stream().map(s -> s.toString()).collect(Collectors.toList())));
		}
		
		public String getName() {
			return name;
		}

		public int getImpactfulness() {
			return affectedRegisters.size();
		}
	}


	public static class MachineInitializationState {
		List<JoltageButton> buttonPushHistory;
		int currentState;

		public MachineInitializationState() {
			this.buttonPushHistory = new ArrayList<>();
			currentState = 0;
		}

		public MachineInitializationState(MachineInitializationState that) {
			if (that.buttonPushHistory != null) {
				this.buttonPushHistory = new ArrayList<>(that.buttonPushHistory);
			}
			this.currentState = that.currentState;
		}

		public List<MachineInitializationState> generateNextStates(List<JoltageButton> availableButtons) {
			List<MachineInitializationState> retVal = new ArrayList<>();
			for (JoltageButton button : availableButtons) {
				if (!buttonPushHistory.contains(button)) {
					MachineInitializationState newState = new MachineInitializationState(this);
					newState.applyButton(button);
					retVal.add(newState);
				}
			}
			return retVal;
		}

		private void applyButton(JoltageButton button) {
			this.buttonPushHistory.add(button);
			currentState ^= button.initializationValue.intValue();
		}
	}

	public static void main(String argv[]) throws IOException {
		List<String> input = TEST_DATA;
		if (argv.length > 0) {
			String inputFile = argv[0];
			input = Files.readAllLines(Path.of(inputFile));
		} else if (new File(INPUT_FILE).exists() && input.size() == 0) {
			String inputFile = INPUT_FILE;
			input = Files.readAllLines(Path.of(inputFile));
		}
		process(input);
	}

	private static void process(List<String> input) throws IOException {
		List<MachineData> machineData = readInput(input);
		// initializeMachines(machineData);
		setJoltageOnMachines(machineData);
	}

	private static void initializeMachines(List<MachineData> machineData) {
		int totalButtonPushes = 0;
		for (MachineData machine : machineData) {
			totalButtonPushes += initializeMachine(machine);
		}
		//System.out.println("Total button pushes to initialize all machines: " + totalButtonPushes);
	}

	private static int initializeMachine(MachineData machine) {
		//System.out.println("Machine: " + machine);
		List<MachineInitializationState> currentGeneration = List.of(new MachineInitializationState());
		List<JoltageButton> availableButtons = machine.availableJoltageButtons;

		MachineInitializationState desiredState = findDesiredStateInGeneration(currentGeneration, machine.requiredState);
		while (desiredState == null) {
			currentGeneration = getNextGeneration(currentGeneration, availableButtons);
			desiredState = findDesiredStateInGeneration(currentGeneration, machine.requiredState);
		}

		return desiredState.buttonPushHistory.size();
	}

	private static MachineInitializationState findDesiredStateInGeneration(
			List<MachineInitializationState> currentGeneration, int requiredState) {
		for (MachineInitializationState state : currentGeneration) {
			if (state.currentState == requiredState) {
				return state;
			}
		}
		return null;
	}

	private static List<MachineInitializationState> getNextGeneration(List<MachineInitializationState> currentGeneration,
			List<JoltageButton> availableButtons) {
		List<MachineInitializationState> nextGeneration = new ArrayList<>();
		for (MachineInitializationState currentState : currentGeneration) {
			nextGeneration.addAll(currentState.generateNextStates(availableButtons));
		}
		return nextGeneration;
	}

	private static void setJoltageOnMachines(List<MachineData> machineData) throws IOException {
		int totalButtonPushes = 0;
		List<MachineData> noSolution = new ArrayList<>();
		List<MachineData> unexpectedAnswer = new ArrayList<>();
		List<String> allSolutions = new ArrayList<>();
		for (MachineData machine : machineData) {
			int machineButtonPushes = setJoltageOnMachine(machine);
			machine.actualSolution = machineButtonPushes;
			System.out.printf("Pushes For Machine %s: %d%n", machine, machineButtonPushes);
			if (machineButtonPushes == 0) {
				noSolution.add(machine);
			}
			if(machine.expectedSolution != null && machine.expectedSolution.intValue() != machineButtonPushes) {
				unexpectedAnswer.add(machine);
			}
			allSolutions.add(String.format("%s:%d", machine.getOriginalString(), machineButtonPushes));
			totalButtonPushes += machineButtonPushes;
		}
		if (!noSolution.isEmpty()) {
			System.out.println("No Solutions: ");
			noSolution.forEach(md -> System.out.printf("%s%n", md.getOriginalString()));
		}
		
		if(!unexpectedAnswer.isEmpty()){
			System.out.println("Unexpected Solutions: ");
			unexpectedAnswer.forEach(md -> System.out.printf("%s:%d vs %d%n", md.getOriginalString(), md.expectedSolution, md.actualSolution));
		}
		
		System.out.println("Total button pushes to set joltage on all machines: " + totalButtonPushes);
		Files.write(Path.of(OUTPUT_FILE), allSolutions, StandardOpenOption.CREATE, StandardOpenOption.WRITE, StandardOpenOption.TRUNCATE_EXISTING);
	}

	
	private static class MachineJoltageState{
		MachineData rootData;
		List<List<JoltageButton>> buttons;
		int[] joltages;
		int[] solution;
		Map<String, List<List<JoltageButton>>> cache = new HashMap<>();
		
		public int getTotalSum() {
			int total = 0;
			for(int i : solution) {
				total += i;
			}
			return total;
		}

		public String getSolutionText() {
			List<String> registerSolutions = new ArrayList<>();
			for(int index = 0; index < solution.length;index++) {
				StringBuilder b = new StringBuilder();
				b.append((char)('a' + index));
				b.append("=");
				b.append(solution[index]);
				registerSolutions.add(b.toString());
			}
			return String.join(",", registerSolutions);
		}
		
	}
	
	private static int setJoltageOnMachine(MachineData machine) {
		System.out.println("Machine: " + machine);
		MachineJoltageState initialState = new MachineJoltageState();
		initialState.buttons = new ArrayList<>();
		initialState.rootData = machine;
		initialState.joltages = machine.requiredJoltages;
		
		List<MachineJoltageState> finalStates = setJoltages(initialState, 0);
		for(MachineJoltageState finalState : finalStates) {
			calculatePushes(finalState);
		}
		Collections.sort(finalStates, Comparator.comparing(MachineJoltageState::getTotalSum));
		System.out.printf("Minimal solution: %s%n", finalStates.get(0).getSolutionText());
		return finalStates.get(0).getTotalSum();
	}
	
	private static void calculatePushes(MachineJoltageState state) {
		int[] buttonPushes = new int[state.rootData.availableJoltageButtons.size()];
		for(int index = 0; index < state.buttons.size(); index++) {
			for(JoltageButton b : state.buttons.get(index)) {
				int buttonIndex = b.name.charAt(0) - 'a';
				buttonPushes[buttonIndex] = buttonPushes[buttonIndex] + (int)Math.pow(2, index);
			}
		}
		state.solution = buttonPushes;
		
	}

	private static List<MachineJoltageState> setJoltages(MachineJoltageState state, int depth){
//		List<String> joltages = new ArrayList<>();
//		for(int val : state.joltages) {
//			joltages.add(String.valueOf(val));
//		}
		String modalPattern = getModalJoltagePattern(state.joltages);
		List<List<JoltageButton>> buttonPushesThatReachTarget;
		if(state.cache.containsKey(modalPattern)) {
			buttonPushesThatReachTarget = state.cache.get(modalPattern);
		} else {
//			System.out.printf("Looking for state %s for Joltages %s at depth %d%n", modalPattern, String.join(",", joltages), depth);
			int targetState = readTargetState(modalPattern);
			List<List<JoltageButton>> possibleButtonPushes = CombinationsCalculator.allSubsets(state.rootData.availableJoltageButtons);
			
			buttonPushesThatReachTarget = findButtonPushesThatReachTarget(possibleButtonPushes, targetState);
			state.cache.put(modalPattern, buttonPushesThatReachTarget);
		}
		List<List<JoltageButton>> buttonPushesThatDoNotOvershootTarget = findButtonPushesThatDonotOvershootTarget(buttonPushesThatReachTarget, state.joltages);
//		for(List<JoltageButton> possibility : buttonPushesThatDoNotOvershootTarget) {
//			System.out.printf("Possible pushes: %s%n", String.join(",", possibility.stream().map(b->b.getName()).collect(Collectors.toList())));
//		}
		List<MachineJoltageState> retVal = new ArrayList<>();
		for(List<JoltageButton> pushes : buttonPushesThatDoNotOvershootTarget) {
			int[] newJoltageState = getNewJoltageState(pushes, state.joltages);
			MachineJoltageState nextState = new MachineJoltageState();
			nextState.rootData = state.rootData;
			nextState.buttons = new ArrayList<>();
			nextState.buttons.addAll(state.buttons);
			nextState.buttons.add(pushes);
			nextState.joltages = newJoltageState;
			nextState.cache = state.cache;
			if(allZeros(newJoltageState)) {
				retVal.add(nextState);
			} else {
			retVal.addAll(setJoltages(nextState, depth+1));
			}
		}
		
		return retVal;		
	}

	private static boolean allZeros(int[] joltages) {
		for(int index = 0; index < joltages.length; index++) {
			if(joltages[index] != 0) {
				return false;
			}
		}
		return true;
	}

	private static int[] getNewJoltageState(List<JoltageButton> buttons, int[] joltages) {
		int[] joltageIncrements = getJoltageIncrements(buttons, joltages.length);
		int[] retVal = new int[joltages.length];
		for(int index = 0; index < joltages.length; index++) {
			retVal[index] = (joltages[index]-joltageIncrements[index])/2;
		}
		return retVal;
	}

	private static List<List<JoltageButton>> findButtonPushesThatDonotOvershootTarget(
			List<List<JoltageButton>> buttonPushes, int[] joltages) {
		List<List<JoltageButton>> retVal = new ArrayList<>();
		for(List<JoltageButton> buttons : buttonPushes) {
			boolean valid = true;
			int[] joltageIncrements = getJoltageIncrements(buttons, joltages.length);
			for(int index = 0; index < joltages.length; index++) {
				if(joltageIncrements[index] > joltages[index]) {
					valid = false;
				}
			}
			if(valid) {
				retVal.add(buttons);
			}
		}
		return retVal;
	}

	private static int[] getJoltageIncrements(List<JoltageButton> buttons, int length) {
		int[] retVal = new int[length];
		for(JoltageButton button : buttons) {
			for(Integer register : button.affectedRegisters) {
				retVal[register] = retVal[register] +1;
			}			
		}
		return retVal;
	}

	private static List<List<JoltageButton>> findButtonPushesThatReachTarget(List<List<JoltageButton>> possibleButtonPushes,
			int targetState) {
		List<List<JoltageButton>> retVal = new ArrayList<>();
		for(List<JoltageButton> buttonPushes : possibleButtonPushes) {
			int result = getResultOfButtonPushes(buttonPushes);
			if(result == targetState) {
				retVal.add(buttonPushes);
			}
		}
		return retVal;
	}

	private static int getResultOfButtonPushes(List<JoltageButton> buttonPushes) {
		int total = 0;
		for(JoltageButton button : buttonPushes) {
			total ^= button.initializationValue.intValue();
		}
		return total;
	}

	private static String getModalJoltagePattern(int[] joltages) {
		StringBuilder b = new StringBuilder();
		for(int joltage : joltages) {
			b.append(joltage%2==1?"#":".");
		}
		return b.toString();
	}

	private static List<MachineData> readInput(List<String> input) {
		List<MachineData> retVal = new ArrayList<>();
		for (String aStr : input) {
			retVal.add(readMachineData(aStr));
		}
		return retVal;
	}

	private static MachineData readMachineData(String aStr) {
		String machineDataStr = aStr;
		Integer expectedSolution = null;
		if(aStr.contains(":")) {
			String[] split = aStr.split(":");
			machineDataStr = split[0];
			expectedSolution = Integer.valueOf(split[1].strip());
		}
		
		int stateStart = machineDataStr.indexOf('[');
		int stateEnd = machineDataStr.indexOf(']');
		int joltageStart = machineDataStr.indexOf('{');
		int joltageEnd = machineDataStr.indexOf('}');

		String state = machineDataStr.substring(stateStart + 1, stateEnd);
		String joltage = machineDataStr.substring(joltageStart + 1, joltageEnd);
		String buttons = machineDataStr.substring(stateEnd + 1, joltageStart - 1);

		int targetState = readTargetState(state);
		int[] joltages = readJoltages(joltage);
		List<JoltageButton> availableButtons = readButtons(buttons);
		MachineData retVal = new MachineData(targetState, availableButtons, joltages, machineDataStr);
		retVal.expectedSolution = expectedSolution;
		return retVal;
	}

	private static List<JoltageButton> readButtons(String buttons) {
		buttons = buttons.strip();
		List<JoltageButton> retVal = new ArrayList<>();
		String[] splat = buttons.split("\\)");
		int joltageButtonNumber = 0;
		for (String buttonStr : splat) {
			if (buttonStr.length() > 0) {
				String[] parsedButtons = buttonStr.split("\\(");
				for (String buttonData : parsedButtons) {
					if (buttonData.strip().length() > 0) {
						buttonData = buttonData.strip();
						int val = 0;
						List<Integer> affectedJoltageRegister = new ArrayList<>();
						String[] flippingValues = buttonData.split(",");
						for (String flipValue : flippingValues) {
							if (flipValue.strip().length() > 0) {
								int parsedVal = Integer.parseInt(flipValue);
								int pow = (int) Math.pow(2.0, parsedVal);
								val |= pow;
								affectedJoltageRegister.add(Integer.valueOf(parsedVal));
							}
						}
						JoltageButton button = new JoltageButton(affectedJoltageRegister, joltageButtonNumber, Integer.valueOf(val));
						joltageButtonNumber++;
						retVal.add(button);
					}
				}
			}
		}
		return retVal;
	}

	private static int[] readJoltages(String joltage) {
		List<Integer> retVal = new ArrayList<>();
		String[] splat = joltage.strip().split(",");
		for (String value : splat) {
			retVal.add(Integer.valueOf(value));
		}
		return retVal.stream().mapToInt(Integer::intValue).toArray();
	}

	private static int readTargetState(String state) {
		state = state.strip();
		int targetState = 0;
		for (int index = 0; index < state.length(); index++) {
			char ch = state.charAt(index);
			if (ch == '#') {
				int pow = (int) Math.pow(2.0, index);
				targetState |= pow;
			}
		}
		return targetState;
	}
}
