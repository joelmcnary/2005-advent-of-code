/*
 * Created on Dec 5, 2025
 */
package jam.hobbies.advent.code;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.stream.Collectors;

import jam.hobbies.advent.code.util.AugmentedMatrix;
import jam.hobbies.advent.code.util.CombinationsCalculator;
import jam.hobbies.advent.code.util.Partition;
import jam.hobbies.advent.code.util.PartitionCalculator;
import jam.hobbies.advent.code.util.RationalNumber;

public class Puzzle10MachineStarting {

	public static final List<String> TEST_DATA = Arrays.asList(new String[] {

//				"[.#.#.###.#] (0,5) (0,1,3,4,6,7,8) (0,1,2,5,6,7,8) (0,1,2,6,7,9) (3,4,6,8) (2,3,4,5,6) (0,1,2,3,4,6,8,9) (3,5,7) (1,3,6) (0,1,5,7,8,9) (2,3,5,6,7,8,9) (1,4) (4,8,9) {61,79,46,93,91,61,86,56,71,37}:129",		
//				"[#.#.#..#..] (0,1,2,5,6,7) (0,1,2,3,5,6,9) (0,3,4,7,8,9) (1,4,5,9) (1,5,8,9) (1,3,6,7,8,9) (0,1,2,3,4,6,7) (0,1,4,5,6,7,8) (3,4,5,7,8,9) (0,5,6,7,8) (2,6,7,9) (0,2,3,4,5,7,8,9) {29,35,24,25,37,48,28,41,24,35}",
//				"[#..##.#..] (0,1,2,3,4,5,7) (0,5,8) (0,5,6,7,8) (2,5,6) (0,1,2,4,6,7,8) (2,4,5,8) (0,1,2,4,7,8) (3,7) (1,2,3,5,6) (1,2,3) (2,4,6,7,8) {212,208,239,25,211,60,222,213,223}",
//				"[#.#..##...] (1,2,4,6,7) (1,3,4) (1,2,5,6,7,8,9) (2,3,8,9) (0,1,3,7,8,9) (0,2,4,6,7,8,9) (0,1,9) (0,1,2,3,4,5,6,7,9) (2,4,5,7,8) (0,7) (5,7) (3,7,9) {48,64,66,40,47,47,51,92,42,82}",
//				"[#..####] (1,3,4,6) (0,1,2,4,5) (0,2,3,4,5) (1,2) (1,2,4,6) (0,2,4,5,6) (0,1,2,3,4,5) (0,1,2,3,4) (0,1,3,4,5,6) {212,236,221,44,222,200,34}",
				
				
//				"[.#...] (0) (0,1,3) (4) (1,2,3,4) (0,2) (0,1,3,4) (0,3,4) {36,12,15,28,32}:44",
//				"[#.....] (0,1) (0,3,5) (1,4) (1) (0,2) (1,2,3,4,5) (0,5) (2,3) {135,165,17,18,27,26}:174",
//				"[..#.#.#..#] (1,3,4,5,6,7,8,9) (0,2,3,4,7) (0,1,2,3,7,8,9) (0,1,2,3,4,9) (1,2,3,4,6,7,8) (0,1,2,3,5,6,7,8,9) (2,3,7) (1,2,5) (0,1,2,3,4,5,6,7,8) (1,4,5,8,9) (0,1,2,3,5,6,8,9) (0,1,3,7,8) (0,2,4,6,8,9) {87,134,107,105,80,83,69,86,116,84}:136",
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
				
				"[#.#..##...] (1,2,4,6,7) (1,3,4) (1,2,5,6,7,8,9) (2,3,8,9) (0,1,3,7,8,9) (0,2,4,6,7,8,9) (0,1,9) (0,1,2,3,4,5,6,7,9) (2,4,5,7,8) (0,7) (5,7) (3,7,9) {48,64,66,40,47,47,51,92,42,82}:114",

	});

//	public static final String INPUT_FILE = "C:/test/AoCPuzzle10Input.txt";

	public static final String INPUT_FILE = "C:/test/AoCPuzzle10Output.txt";
	public static class RegisterPartitionSummary {
		int name;
		int n;
		List<JoltageButton> validButtons;
		List<Partition> partitions;
		Integer partitionAnagramCount;

		public RegisterPartitionSummary(int name, int n, List<JoltageButton> buttons) {
			this.name = name;
			this.n = n;
			this.validButtons = buttons;
		}

		public String toString() {
			return String.format("Register %d: %d  (valid button count: %d, partition count: %d)",
					this.name, this.n,
					this.validButtons.size(),
					this.getPartitionCount());
		}

		public int getPartitionCount() {
			return PartitionCalculator.numberOfPartitionsOfAtMostPartCount(n, validButtons.size());
		}

		public int getPartitionAnagramCount() {
			if (partitionAnagramCount == null) {

				List<Partition> partitions = this.getPartitions();
				int totalAnagrams = 0;
				for (Partition partition : partitions) {
					totalAnagrams += partition.getNumberOfAnagrams();
				}
				partitionAnagramCount = Integer.valueOf(totalAnagrams);
			}
			return partitionAnagramCount.intValue();
		}

		private List<Partition> getPartitions() {
			if (partitions == null) {
				partitions = PartitionCalculator.partitionWithMaxPartCount(n, validButtons.size(), true);
			}
			return partitions;
		}

		public List<List<Integer>> getPartitionAnagrams() {
			List<List<Integer>> retVal = new ArrayList<>();
			for (Partition partition : this.getPartitions()) {
				retVal.addAll(partition.getAllAnagrams());
			}
			return retVal;
		}

		public int getValueButtonOptions() {
			return n * validButtons.size();
		}

	}

	private static class WeightedColumnVector {
		private RationalNumber vectorSum;
		private RationalNumber totalWeight;
		private Integer columnIndex;

		public RationalNumber getVectorSum() {
			return vectorSum;
		}

		public RationalNumber getColumnWeight() {
			return totalWeight;
		}

		public Integer getColumnIndex() {
			return columnIndex;
		}

		public WeightedColumnVector(AugmentedMatrix.Variable var, AugmentedMatrix m) {
			List<AugmentedMatrix.Entry> columnVector = m.getColumnVector(var.getColumnIndex());
			List<AugmentedMatrix.Row> rows = m.getRows();
			RationalNumber vectorSumL = RationalNumber.of(0);
			RationalNumber totalWeightL = RationalNumber.of(0);
			for (int index = 0; index < columnVector.size(); index++) {
				AugmentedMatrix.Entry e = columnVector.get(index);
				AugmentedMatrix.Row r = rows.get(index);
				vectorSumL = vectorSumL.add(e.getValue());
				totalWeightL = totalWeightL.add(e.getValue().multiply(r.getSum()));
			}
			this.columnIndex = var.getColumnIndex();
			this.totalWeight = totalWeightL;
			this.vectorSum = vectorSumL;
		}
	}

	public static class MachineData {
		String originalString;
		int requiredState;
		List<Integer> availableInitializationButtons;
		List<JoltageButton> availableJoltageButtons;
		int[] requiredJoltages;
		Integer expectedSolution;
		public int actualSolution;

		public MachineData(int requiredState, List<Integer> availableButtons, List<JoltageButton> availableJoltageButtons,
				int[] joltages, String original) {
			super();
			this.requiredState = requiredState;
			this.availableInitializationButtons = availableButtons;
			this.availableJoltageButtons = availableJoltageButtons;
			this.requiredJoltages = joltages;
			this.originalString = original;
		}

		public String toString() {
			return String.format("[%d], %s, %s, {%s}", requiredState, availableInitializationButtons,
					availableJoltageButtons,
					Arrays.toString(requiredJoltages));
		}

		public List<MachineData> getJoltageButtonChoices() {
			if (availableJoltageButtons.size() <= requiredJoltages.length) {
				List<JoltageButton> newButtons = new ArrayList<>(availableJoltageButtons);
				Collections.reverse(newButtons);
				MachineData newData = new MachineData(this.requiredState, this.availableInitializationButtons, newButtons,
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
				MachineData newData = new MachineData(this.requiredState, this.availableInitializationButtons, newButtons,
						requiredJoltages, originalString);
				retVal.add(newData);
			}
			return retVal;
		}

		public AugmentedMatrix getDescriptionMatrix() {

			List<JoltageButton> buttonPool = new ArrayList<>(availableJoltageButtons);
//			List<JoltageButton> buttonsInOrder = new ArrayList<>();
//
//			for (int index = 0; index < requiredJoltages.length; index++) {
//				for(JoltageButton button : buttonPool) {
//					if (button.isValidForRegister(Integer.valueOf(index))) {
//						buttonsInOrder.add(button);
//					}
//				}
//				buttonPool.removeAll(buttonsInOrder);
//			}

			List<JoltageButton> buttonsInOrder = new ArrayList<>(availableJoltageButtons);

			AugmentedMatrix retVal = new AugmentedMatrix(
					buttonsInOrder.stream().map(b -> b.name).collect(Collectors.toList()));

			for (int index = 0; index < requiredJoltages.length; index++) {
				List<JoltageButton> buttons = new ArrayList<>();
				for (JoltageButton button : buttonsInOrder) {
					if (button.isValidForRegister(Integer.valueOf(index))) {
						buttons.add(button);
					}
				}
				retVal.addRow(buttons.stream().map(b -> b.name).collect(Collectors.toList()),
						RationalNumber.of(requiredJoltages[index]));
			}

			return retVal;
		}

		private AugmentedMatrix sortColumns(final AugmentedMatrix m) {
			List<WeightedColumnVector> columnList = m.getVariables().stream().map(v -> new WeightedColumnVector(v, m))
					.collect(Collectors.toList());
			columnList.sort(Comparator.comparing(WeightedColumnVector::getVectorSum).reversed()
					.thenComparing(WeightedColumnVector::getColumnWeight).reversed());
			return m.reorderColumns(columnList.stream().map(v -> v.getColumnIndex()).collect(Collectors.toList()));
		}

		public static MachineData of(AugmentedMatrix m) {
			int requiredState = 0;
			List<Integer> availableButtons = null;
			List<JoltageButton> availableJoltageButtons = new ArrayList<>();

			List<AugmentedMatrix.Row> rows = m.getRows();
			// Rows are Joltage Registers
			int[] requiredJoltages = new int[rows.size()];
			for (int index = 0; index < rows.size(); index++) {
				requiredJoltages[index] = rows.get(index).getSum().intValue();
			}
			// The buttons are the columns in the matrix.
			List<AugmentedMatrix.Variable> standardVariables = m.getVariables();
			for (int buttonNumber = 0; buttonNumber < standardVariables.size(); buttonNumber++) {
				List<Integer> affectedRegisters = new ArrayList<>();
				for (int rowNumber = 0; rowNumber < rows.size(); rowNumber++) {
					AugmentedMatrix.Entry cell = m.getEntry(rowNumber, buttonNumber);
					if (cell.getValue().intValue() > 0) {
						affectedRegisters.add(Integer.valueOf(rowNumber));
					}
				}
				JoltageButton joltageButton = new JoltageButton(affectedRegisters, buttonNumber);
				availableJoltageButtons.add(joltageButton);
			}

			return new MachineData(requiredState, availableButtons, availableJoltageButtons, requiredJoltages, null);

		}

		public void printAnalysis() {
			System.out.printf("%s%n", this.getDescriptionMatrix());
		}

		public String getOriginalString() {
			return originalString;
		}

		public List<MachineData> buttonPermutations() {
			List<MachineData> retVal = new ArrayList<>();
			for (List<JoltageButton> newButtons : CombinationsCalculator.permutations(availableJoltageButtons)) {
				retVal.add(new MachineData(this.requiredState, this.availableInitializationButtons, newButtons,
						requiredJoltages, originalString));
			}
			return retVal;
		}

		public MachineData reverseButtons() {
			List<JoltageButton> newButtons = new ArrayList<>(this.availableJoltageButtons);
			Collections.reverse(newButtons);
			return new MachineData(this.requiredState, this.availableInitializationButtons, newButtons, requiredJoltages,
					originalString);

		}

		public List<MachineData> eachButtonFirst() {

			List<MachineData> retVal = new ArrayList<>();
			for (JoltageButton button : availableJoltageButtons) {
				List<JoltageButton> newButtons = new ArrayList<>(this.availableJoltageButtons);
				newButtons.remove(button);
				newButtons.add(0, button);
				retVal.add(new MachineData(this.requiredState, this.availableInitializationButtons, newButtons,
						requiredJoltages, originalString));
			}
			return retVal;
		}

		public MachineData withButtonOrder(List<String> buttonOrder) {
			List<JoltageButton> newButtons = new ArrayList<>();
			for (String name : buttonOrder) {
				for (JoltageButton b : this.availableJoltageButtons) {
					if (b.name.equals(name)) {
						newButtons.add(b);
					}
				}
			}
			return new MachineData(this.requiredState, this.availableInitializationButtons, newButtons, requiredJoltages,
					originalString);
		}

	};

	public static class JoltageButton {
		String name;
		List<Integer> affectedRegisters;

		public JoltageButton(List<Integer> registers, int buttonNumber) {
			this.affectedRegisters = registers;
			this.name = String.valueOf((char) ('a' + buttonNumber));
		}

		public boolean isValidForRegister(int register) {
			return affectedRegisters.contains(Integer.valueOf(register));
		}

		public String toString() {
			return String.format("(%s)",
					String.join(",", affectedRegisters.stream().map(s -> s.toString()).collect(Collectors.toList())));
		}

		public int getImpactfulness() {
			return affectedRegisters.size();
		}
	}

	public static class JoltageButtonPush {
		JoltageButton button;
		int pushCount;

		public JoltageButtonPush(JoltageButton b, int count) {
			this.button = b;
			this.pushCount = count;
		}

		public String toString() {
			return String.format("%s x %d", button, pushCount);
		}

	}

	public static class JoltageRegister {
		int name;
		int value;

		public JoltageRegister(int name, int value) {
			super();
			this.name = name;
			this.value = value;
		}

		public Integer getValue() {
			return Integer.valueOf(value);
		}

		public Integer getIndex() {
			return Integer.valueOf(name);
		}

		public String toString() {
			return String.format("%d:%d", name, value);
		}
	}

	public static class MachineJoltageState {
		List<JoltageButton> availableButtons;
		List<JoltageButtonPush> pushHistory;

		List<JoltageRegister> complexCurrentState = new ArrayList<>();

		public MachineJoltageState(int[] joltageStates, List<JoltageButton> buttons) {
			this.pushHistory = new ArrayList<>();
			this.availableButtons = buttons;

			// Treat the target joltage state as number of button pushed remaining
			// Target is not to get to all zeros from the starting point.
			for (int index = 0; index < joltageStates.length; index++) {
				complexCurrentState.add(new JoltageRegister(index, joltageStates[index]));
			}
		}

		public MachineJoltageState(MachineJoltageState that) {
			this.pushHistory = new ArrayList<>();
			this.availableButtons = new ArrayList<>();
			this.complexCurrentState = new ArrayList<>();
			pushHistory.addAll(that.pushHistory);

			for (JoltageButton button : that.availableButtons) {
				availableButtons.add(button);
			}

			for (JoltageRegister state : that.complexCurrentState) {
				complexCurrentState.add(new JoltageRegister(state.name, state.value));
			}
		}

		public boolean allRegistersZero() {
			for (JoltageRegister register : complexCurrentState) {
				if (register.value != 0) {
					return false;
				}
			}
			return true;
		}

		public RegisterPartitionSummary getRegisterWithLLowetRemainingNonZeroJoltage() {
			Collections.sort(this.complexCurrentState, Comparator.comparing(JoltageRegister::getValue));

			List<RegisterPartitionSummary> partitionSummaries = new ArrayList<>();
			for (JoltageRegister evRegister : complexCurrentState) {
				final int registerNumber = evRegister.name;
				int registerValue = evRegister.value;

				List<JoltageButton> validButtons = availableButtons.stream()
						.filter(b -> b.isValidForRegister(registerNumber)).collect(Collectors.toList());
				RegisterPartitionSummary summary = new RegisterPartitionSummary(registerNumber, registerValue,
						validButtons);
				partitionSummaries.add(summary);

			}

			for (RegisterPartitionSummary summary : partitionSummaries) {
				if (summary.n > 0) {
					return summary;
				}
			}
			return null;
		}

		public MachineJoltageState applyButtonPushPlan(List<JoltageButton> buttons, List<Integer> pushes) {
			MachineJoltageState that = new MachineJoltageState(this);
			for (int index = 0; index < buttons.size(); index++) {
				JoltageButton b = buttons.get(index);
				Integer pushCount = pushes.get(index);
				that.pushButtonXTimes(b, pushCount);
			}
			that.availableButtons.removeAll(buttons);
			return that;
		}

		public void pushButtonXTimes(JoltageButton b, int count) {
			for (Integer register : b.affectedRegisters) {
				for (JoltageRegister r : complexCurrentState) {
					if (r.name == register.intValue()) {
						r.value -= count;
					}
				}
			}
			this.pushHistory.add(new JoltageButtonPush(b, count));
		}

		public int getTotalButtonPushes() {
			int total = 0;
			for (JoltageButtonPush push : this.pushHistory) {
				total += push.pushCount;
			}
			return total;
		}

		public int getTotalRemainingJoltages() {
			int total = 0;
			for (JoltageRegister r : this.complexCurrentState) {
				total += r.value;
			}
			return total;

		}

		public String toString() {
			return String.format("%s: %s", this.pushHistory, this.complexCurrentState);
		}

		public boolean hasNegativeRegisters() {
			for (JoltageRegister register : complexCurrentState) {
				if (register.value < 0) {
					return true;
				}
			}
			return false;
		}

	}

	public static class MachineInitializationState {
		List<Integer> buttonPushHistory;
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

		public List<MachineInitializationState> generateNextStates(List<Integer> availableButtons) {
			List<MachineInitializationState> retVal = new ArrayList<>();
			for (Integer button : availableButtons) {
				if (!buttonPushHistory.contains(button)) {
					MachineInitializationState newState = new MachineInitializationState(this);
					newState.applyButton(button);
					retVal.add(newState);
				}
			}
			return retVal;
		}

		private void applyButton(Integer button) {
			this.buttonPushHistory.add(button);
			currentState ^= button.intValue();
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

	private static void process(List<String> input) {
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
		List<Integer> availableButtons = machine.availableInitializationButtons;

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
			List<Integer> availableButtons) {
		List<MachineInitializationState> nextGeneration = new ArrayList<>();
		for (MachineInitializationState currentState : currentGeneration) {
			nextGeneration.addAll(currentState.generateNextStates(availableButtons));
		}
		return nextGeneration;
	}

	private static void setJoltageOnMachines(List<MachineData> machineData) {
		int totalButtonPushes = 0;
		List<MachineData> noSolution = new ArrayList<>();
		List<MachineData> unexpectedAnswer = new ArrayList<>();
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
	}

	private static int setJoltageOnMachine(MachineData machine) {
		System.out.println("Machine: " + machine);
		machine.printAnalysis();

		List<MachineData> combosToExamine = machine.getJoltageButtonChoices();
//		List<MachineData> combosToExamine = List.of(machine);
		AugmentedMatrix minimalSolution = null;
		for (MachineData combo : combosToExamine) {
			AugmentedMatrix rref = combo.getDescriptionMatrix().toReducedRowEchelonForm2();
//			System.out.printf("Default Solution: %n%s%n", rref);
			AugmentedMatrix machineSolution = getMinimalSolution(rref);

			if (machineSolution != null && isValidSolution(machineSolution)) {
//				System.out.printf("Possible Solution: %n%s%n", machineSolution);

				minimalSolution = minimalSolution(minimalSolution, machineSolution);
			}
		}
//		if(minimalSolution != null) {
		System.out.printf("Minimal Solution: %n%s%n", minimalSolution);
//		}
		return minimalSolution == null ? 0 : totalSums(minimalSolution).intValue();
	}

	private static AugmentedMatrix minimalSolution(AugmentedMatrix m1, AugmentedMatrix m2) {
		if (m1 == null && m2 == null) {
			return null;
		}
		if (m1 == null) {
			return m2;
		}
		if (m2 == null) {
			return m1;
		}
		RationalNumber m1Sum = totalSums(m1);
		RationalNumber m2Sum = totalSums(m2);
		if (m1Sum.lessThan(m2Sum)) {
			return m1;
		}
		return m2;
	}

	//Set freevars with netagive impact to 0
	//Set freevars with positive impact according to highest impact
	private static AugmentedMatrix getMinimalSolution(AugmentedMatrix rref) {
		AugmentedMatrix nnsaic = rref.toNnsaic();
		System.out.printf("Non-negative solution and integer coefficients: %n%s%n", nnsaic);
		AugmentedMatrix minimalSolution = null;

		List<AugmentedMatrix.Variable> freeVariables = nnsaic.getFreeVariables();
		if(freeVariables.isEmpty()) {
			minimalSolution = new AugmentedMatrix(nnsaic);
			minimalSolution.readSolution();
		}
		List<List<AugmentedMatrix.Variable>> permutations = CombinationsCalculator.permutations(freeVariables);
		
		for(List<AugmentedMatrix.Variable> permutation : permutations) {
			AugmentedMatrix permutationSolution = getMinimalSolution(nnsaic, permutation, true);
			if(permutationSolution != null && isValidSolution(permutationSolution)) {
			minimalSolution = minimalSolution(minimalSolution, permutationSolution);
			}
			permutationSolution = getMinimalSolution(nnsaic, permutation, false);
			if(permutationSolution != null && isValidSolution(permutationSolution)) {
			minimalSolution = minimalSolution(minimalSolution, permutationSolution);
			}
		}
		
		return minimalSolution;
	}

	private static AugmentedMatrix getMinimalSolution(AugmentedMatrix minimalSolution, List<AugmentedMatrix.Variable> freeVars, boolean onlyPositiveImpactRows) {
		for(AugmentedMatrix.Variable var : freeVars) {
			RationalNumber assumedValue = getAssumedValue(minimalSolution, var, onlyPositiveImpactRows);
			if (assumedValue == null || !assumedValue.isInteger() || assumedValue.isNegative()) {
				return null;
			}
//			System.out.printf("Assuming variable %s has a value of %s%n", var.getName(), assumedValue);
			minimalSolution = minimalSolution.assumeValue(var, assumedValue);
//			System.out.printf("Solution is now: %n%s%n", minimalSolution);
			if (!minimalSolution.hasSolution()) {
				return null;
			}
		}

		if (minimalSolution != null) {
			minimalSolution = new AugmentedMatrix(minimalSolution);
			minimalSolution.readSolution();
		}
		return minimalSolution;
	}

	private static RationalNumber getAssumedValue(AugmentedMatrix minimalSolution, AugmentedMatrix.Variable freeVar, boolean onlyPositiveImpactRows) {
		RationalNumber assumedValue = RationalNumber.of(0);

		AugmentedMatrix.Row solution = findSolutionRowFor(minimalSolution, freeVar);
		if (solution != null) {
			assumedValue = solution.getSum()
					.divideBy(solution.getEntries().get(freeVar.getColumnIndex()).getValue());
		} else {
			List<AugmentedMatrix.Variable> freeVars = minimalSolution.getFreeVariables();
			RationalNumber columnSum = minimalSolution.sumColumnVector(freeVar.getColumnIndex());
			RationalNumber columnImpact = calculateColumnImpact(minimalSolution, freeVar, freeVars);
			
//			RationalNumber otherColumnsSums = RationalNumber.of(0);
//			for(AugmentedMatrix.Variable var : minimalSolution.getVariables()) {
//				if(!var.equals(freeVar)) {
//					otherColumnsSums = otherColumnsSums.add(minimalSolution.sumColumnVector(var.getColumnIndex()));
//				}
//			}			
			
//			if (columnSum.isPositive()) {
			boolean searchForward = !columnImpact.isNegative();
			if(columnSum.isPositive() && !columnImpact.isNegative()) {
//				AugmentedMatrix.Row targetRow = findMaximalValueWithoutOvershooting(minimalSolution, freeVar);
				AugmentedMatrix.Row targetRow = findMinimalRowSolution(minimalSolution, freeVar, onlyPositiveImpactRows);
				
				if(targetRow == null) {
					return null;
				}
				
				RationalNumber coefficientsSum = rowCoefficientSum(targetRow, List.of(freeVar));
				searchForward = coefficientsSum.isNegative();

				AugmentedMatrix.Entry entry = targetRow.getEntries().get(freeVar.getColumnIndex());
				RationalNumber q = targetRow.getSum().divideBy(entry.getValue());
				if (q.isInteger()) {
					assumedValue = q;
				} else {
					List<AugmentedMatrix.Entry> nonZeroCoefficients = targetRow.getNonZeroEntries();
					RationalNumber sum = targetRow.getSum();

					List<RationalNumber> coefficients = nonZeroCoefficients.stream().map(e -> e.getValue())
							.collect(Collectors.toList());
					List<RationalNumber> solutions = detangle(sum, coefficients);

					Integer foundIndex = null;
					for (int searchIndex = 0; searchIndex < nonZeroCoefficients.size(); searchIndex++) {
						if (nonZeroCoefficients.get(searchIndex).getVariable().equals(freeVar)) {
							foundIndex = Integer.valueOf(searchIndex);
						}
					}

					if (solutions == null) {
						return null;
					}
					assumedValue = solutions.get(foundIndex);
				}
			}
			
			assumedValue = adjustedMinimumSolution(assumedValue, freeVar, minimalSolution, searchForward);
		}
		
		return assumedValue;
	}

	private static RationalNumber adjustedMinimumSolution(RationalNumber minimumSolution,
			AugmentedMatrix.Variable variable, AugmentedMatrix m, boolean searchForward) {
//		System.out.printf("Adjusting Solution %s starting from %s and going %s%n", variable.getName(), minimumSolution, searchForward?"forward":"backward");
		RationalNumber retVal = minimumSolution;
		List<AugmentedMatrix.Row> subjectRows = getRowsWithNonOneGCD(m, variable);
		List<RationalNumber> mods = getMods(subjectRows, variable, retVal);
		while (!mods.isEmpty() && retVal.lessThan(RationalNumber.of(1000) )&& !retVal.isNegative() && retVal.isInteger()) {
			RationalNumber maxMod = RationalNumber.max(mods);
			if(searchForward) {
				retVal = retVal.add(maxMod);
//				System.out.printf("Val is now %s%n", retVal);
				} else {
//					System.out.printf("Val is now %s%n", retVal);
					retVal = retVal.subtract(maxMod);				
			}
			mods = getMods(subjectRows, variable, retVal);
		}
		return retVal;
	}

	private static List<RationalNumber> getMods(List<AugmentedMatrix.Row> subjectRows, AugmentedMatrix.Variable variable,
			RationalNumber assumedSolution) {

		List<RationalNumber> retVal = new ArrayList<>();
		for (AugmentedMatrix.Row row : subjectRows) {
			RationalNumber mod = getMod(row, variable, assumedSolution);
			if (mod.isNotZero()) {
				retVal.add(mod);
			}
		}
		return retVal;
	}

	private static RationalNumber getMod(AugmentedMatrix.Row row, AugmentedMatrix.Variable variable,
			RationalNumber assumedSolution) {
		RationalNumber gcd = rowGCD(row, List.of(variable));
		RationalNumber sum = row.getSum();
		RationalNumber subtrahend = row.getEntries().get(variable.getColumnIndex()).getValue().multiply(assumedSolution);
		RationalNumber sumAfterCancellation = sum.subtract(subtrahend);

		return sumAfterCancellation.abs().mod(gcd.abs());
	}

	private static List<AugmentedMatrix.Row> getRowsWithNonOneGCD(AugmentedMatrix m, AugmentedMatrix.Variable var) {
		List<AugmentedMatrix.Row> retVal = new ArrayList<>();
		List<AugmentedMatrix.Variable> exceptions = List.of(var);
		for (AugmentedMatrix.Row row : m.getRows()) {
			RationalNumber rowGCD = rowGCD(row, exceptions);
			if (rowGCD.isNotZero() && !rowGCD.equals(1)) {
				retVal.add(row);
			}
		}
		return retVal;
	}

	private static RationalNumber rowGCD(AugmentedMatrix.Row row, List<AugmentedMatrix.Variable> exceptions) {
		List<RationalNumber> coeffs = new ArrayList<>();
		for (AugmentedMatrix.Entry e : row.getEntries()) {
			if (!exceptions.contains(e.getVariable())) {
				coeffs.add(e.getValue());
			}
		}
		return RationalNumber.gcd(coeffs);
	}

	private static RationalNumber calculateColumnImpact(AugmentedMatrix m, AugmentedMatrix.Variable var, List<AugmentedMatrix.Variable> exceptions) {
		RationalNumber impact = RationalNumber.of(0);
		for(AugmentedMatrix.Row row : m.getRows()) {
			RationalNumber columnCoefficient = row.getEntries().get(var.getColumnIndex()).getValue();
			RationalNumber otherCoefficients = rowCoefficientSum(row, exceptions);
			if(otherCoefficients.isNotZero() && !otherCoefficients.additiveInverse().equals(columnCoefficient)) {
				impact = impact.add(columnCoefficient.divideBy(otherCoefficients.abs()));
			}
		}
		return impact.subtract(RationalNumber.of(1));
	}
	
	private static RationalNumber rowCoefficientSum(AugmentedMatrix.Row row, List<AugmentedMatrix.Variable> exceptions) {
		RationalNumber coeffSum = RationalNumber.of(0);
		for (AugmentedMatrix.Entry e : row.getEntries()) {
			if (!exceptions.contains(e.getVariable())) {
				coeffSum = coeffSum.add(e.getValue());
			}
		}
		return coeffSum;
	}

	
	private static AugmentedMatrix.Row findSolutionRowFor(AugmentedMatrix m, AugmentedMatrix.Variable v) {
		for (AugmentedMatrix.Row r : m.getRows()) {
			boolean solutionRow = true;
			for (AugmentedMatrix.Entry e : r.getEntries()) {
				if ((e.getValue().isZero() && e.getVariable().equals(v)) ||
						(e.getValue().isNotZero() && !e.getVariable().equals(v))) {
					solutionRow = false;
				}
			}
			if (solutionRow) {
				return r;
			}
		}

		return null;
	}
	
	
	private static RationalNumber calculateRowImpact(AugmentedMatrix.Row row, AugmentedMatrix.Variable var) {
		RationalNumber columnCoefficient = row.getEntries().get(var.getColumnIndex()).getValue();
		RationalNumber otherCoefficients = rowCoefficientSum(row, List.of(var));
		RationalNumber impact = RationalNumber.of(0);
		if(otherCoefficients.isNotZero() && !otherCoefficients.additiveInverse().equals(columnCoefficient)) {
			impact = impact.add(columnCoefficient.divideBy(otherCoefficients.abs()));
		}
		return impact;
	}
	
	private static AugmentedMatrix.Row findMinimalRowSolution(AugmentedMatrix m,
			AugmentedMatrix.Variable var, boolean onlyPositiveImpactRows) {
		List<AugmentedMatrix.Row> rows = m.getRows();
		AugmentedMatrix.Row bestRow = null;
		RationalNumber lowestValue = null;
		RationalNumber minimumRequiredValue = RationalNumber.of(0);

		List<AugmentedMatrix.Row> toProcess = new ArrayList<>();
		
		if(onlyPositiveImpactRows) {
		for (AugmentedMatrix.Row r : rows) {
			RationalNumber rowImpact = calculateRowImpact(r, var);
			if(rowImpact.isPositive()) {
				toProcess.add(r);
			}
		}
	}
		if(toProcess.isEmpty()) {
			toProcess = rows;
		}
		
		for (AugmentedMatrix.Row r : toProcess) {
			AugmentedMatrix.Entry variableEntry = r.getEntries().get(var.getColumnIndex());
			if (variableEntry.getValue().isNotZero()) {

				RationalNumber e = variableEntry.getValue();
				RationalNumber possibleSolution = r.getSum().divideBy(e);

				if (rowRequiresVariableToMeetOrExceedSum(r, var)) {
					RationalNumber rowRequiredValue = r.getSum().divideBy(e);
					if (rowRequiredValue.greaterThan(minimumRequiredValue)) {
						bestRow = r;
						lowestValue = rowRequiredValue;
						minimumRequiredValue = rowRequiredValue;
					}
				}

				if (!possibleSolution.isNegative()) {

					if (lowestValue == null
							|| (possibleSolution.lessThan(lowestValue) && !possibleSolution.lessThan(minimumRequiredValue))) {
						bestRow = r;
						lowestValue = possibleSolution;
					}
				}
			}
		}
		return bestRow;
	}

	private static boolean canOvershoot(AugmentedMatrix.Row r, AugmentedMatrix.Variable var) {
		for(AugmentedMatrix.Entry e : r.getEntries()) {
			if(!e.getVariable().equals(var)) {
				if(e.getValue().isNegative()) {
					return true;
				}
			}
		}
		return false;
	}

	private static boolean rowRequiresVariableToMeetOrExceedSum(AugmentedMatrix.Row r, AugmentedMatrix.Variable v) {
		//If the variable is the only one in the row to match the sign of the sum, then true;
		AugmentedMatrix.Entry e = r.getEntries().get(v.getColumnIndex());
		if (!e.getValue().matchesSign(r.getSum())) {
			return false;
		}
		for (AugmentedMatrix.Entry test : r.getEntries()) {
			if (test.equals(e)) {
				continue;
			}
			RationalNumber q = test.getValue();

			if (q.isNotZero() && q.matchesSign(r.getSum())) {
				return false;
			}
		}
		return true;
	}

	private static AugmentedMatrix.Entry findMaximalSumDivisor(AugmentedMatrix.Row row,
			List<AugmentedMatrix.Variable> possibleVars) {

		if (possibleVars.size() == 1) {
			return row.getEntries().get(possibleVars.get(0).getColumnIndex());
		}

		RationalNumber sum = row.getSum();
		AugmentedMatrix.Entry bestEntry = null;
		RationalNumber greatestDivisor = null;
		List<AugmentedMatrix.Entry> possibleEntries = row.getEntries().stream()
				.filter(e -> possibleVars.contains(e.getVariable())).collect(Collectors.toList());
		for (AugmentedMatrix.Entry e : possibleEntries) {
			if (e.getValue().isPositive()) {
				RationalNumber divisor = sum.divideBy(e.getValue());
				if (divisor.isInteger()) {
					if (greatestDivisor == null || divisor.greaterThan(greatestDivisor)) {
						greatestDivisor = divisor;
						bestEntry = e;
					}
				}
			}
		}
		return bestEntry;
	}

	private static boolean isValidSolution(AugmentedMatrix m) {
		RationalNumber total = RationalNumber.of(0);

		for (AugmentedMatrix.Variable v : m.getVariables()) {
			if (v.getValue().get().isNegative() || !v.getValue().get().isInteger()) {
				return false;
			}
			total = total.add(v.getValue().get());
		}
		return true;
	}

	private static RationalNumber totalSums(AugmentedMatrix m) {
		RationalNumber total = RationalNumber.of(0);
		for (AugmentedMatrix.Variable v : m.getVariables()) {
			total = total.add(v.getValue().get());
		}
		return total;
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
		List<JoltageButton> availableJoltageButtons = new ArrayList<>();
		List<Integer> availableButtons = readButtons(buttons, availableJoltageButtons);
		MachineData retVal = new MachineData(targetState, availableButtons, availableJoltageButtons, joltages, machineDataStr);
		retVal.expectedSolution = expectedSolution;
		return retVal;
	}

	private static List<Integer> readButtons(String buttons, List<JoltageButton> availableJoltageButtons) {
		buttons = buttons.strip();
		List<Integer> retVal = new ArrayList<>();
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
						JoltageButton button = new JoltageButton(affectedJoltageRegister, joltageButtonNumber);
						joltageButtonNumber++;
						availableJoltageButtons.add(button);
						String[] flippingValues = buttonData.split(",");
						for (String flipValue : flippingValues) {
							if (flipValue.strip().length() > 0) {
								int parsedVal = Integer.parseInt(flipValue);
								int pow = (int) Math.pow(2.0, parsedVal);
								val |= pow;
								affectedJoltageRegister.add(Integer.valueOf(parsedVal));
							}
						}
						retVal.add(Integer.valueOf(val));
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

	private static List<RationalNumber> detangle(RationalNumber sum, List<RationalNumber> coefficients) {
		if (coefficients.size() == 1) {
			return List.of(sum.divideBy(coefficients.get(0)));
		}
		SortedSet<RationalNumber> uniqueCoefficients = new TreeSet<>(coefficients);
		RationalNumber max = uniqueCoefficients.last();
		uniqueCoefficients.remove(max);

		RationalNumber min = max;
		if(!uniqueCoefficients.isEmpty()) {
			min = uniqueCoefficients.last();
		}
		RationalNumber[] solutions = minDetanglement(max, min, sum);

		if (solutions == null) {
			return null;
		}

		RationalNumber maxSolution = solutions[0];
		RationalNumber minSolution = solutions[1];

		List<RationalNumber> retVal = new ArrayList<>();
		for (RationalNumber coefficient : coefficients) {
			if (coefficient.equals(max)) {
				retVal.add(maxSolution);
				maxSolution = RationalNumber.of(0);
			}
			if (coefficient.equals(min)) {
				retVal.add(minSolution);
				minSolution = RationalNumber.of(0);
			} else {
				retVal.add(RationalNumber.of(0));
			}
		}
		return retVal;
	}

	// (S - y.coeff * ((x.coeff - S m1d (x.coeff) / ((S - y.coeff) m1d (x.coeff) - S m1d (x.coeff )))) / x.coeff = x.solution
	// Note that the term
	// ((x.coeff - S m1d (x.coeff) / ((S - y.coeff) m1d (x.coeff) - S m1d (x.coeff )))
	// is the y.solution

	private static RationalNumber[] minDetanglement(RationalNumber coefficient1, RationalNumber coefficient2,
			RationalNumber sum) {
		if (coefficient1.equals(coefficient2)) {
			return null;
		}
		RationalNumber max = RationalNumber.max(coefficient1, coefficient2);
		RationalNumber min = RationalNumber.min(coefficient1, coefficient2);
		boolean minIsNegative = min.isNegative();
		if (minIsNegative) {
			min = min.additiveInverse();
		}

		RationalNumber sumModMax = sum.m1d(max);
		RationalNumber top = max.subtract(sumModMax);
		RationalNumber bottom = sum.subtract(min).m1d(max).subtract(sumModMax);
		if (bottom.isZero()) {
			return null;
		}

		RationalNumber minSolution = top.divideBy(bottom);
		if (!minSolution.isInteger()) {
			return null;
		}
		if (minIsNegative) {
			minSolution = max.subtract(minSolution);
			min = min.additiveInverse();
		}
		RationalNumber toSubtract = min.multiply(minSolution);
		RationalNumber maxMultiple = sum.subtract(toSubtract);
		RationalNumber maxSolution = maxMultiple.divideBy(max);

		if (max.equals(coefficient1)) {
			return new RationalNumber[] { maxSolution, minSolution };
		} else {
			return new RationalNumber[] { minSolution, maxSolution };
		}
	}

	public static class DetanglementTester {
		public static void main(String argv[]) {
			RationalNumber[] result = minDetanglement(RationalNumber.of(3), RationalNumber.of(2), RationalNumber.of(29));
			System.out.println(Arrays.asList(result));

			result = minDetanglement(RationalNumber.of(2), RationalNumber.of(3), RationalNumber.of(29));
			System.out.println(Arrays.asList(result));

			result = minDetanglement(RationalNumber.of(3), RationalNumber.of(-2), RationalNumber.of(29));
			System.out.println(Arrays.asList(result));

			result = minDetanglement(RationalNumber.of(7), RationalNumber.of(5), RationalNumber.of(29));
			System.out.println(Arrays.asList(result));

			result = minDetanglement(RationalNumber.of(7), RationalNumber.of(-5), RationalNumber.of(29));
			System.out.println(Arrays.asList(result));
		}
	}

}
