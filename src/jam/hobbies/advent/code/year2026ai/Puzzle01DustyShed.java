/*
 * Created on Dec 2, 2026
 */
package jam.hobbies.advent.code.year2026ai;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jam.hobbies.advent.code.util.AOCPuzzleSolver;

public class Puzzle01DustyShed {
	public static final AOCPuzzleSolver.PuzzleMode MODE = AOCPuzzleSolver.PuzzleMode.SOLUTION;

	public static void main(String argv[]) throws IOException {
		AOCPuzzleSolver.PuzzleMode mode = MODE;
		if (argv.length > 0) {
			mode = AOCPuzzleSolver.PuzzleMode.valueOf(argv[0].toUpperCase());
		}
		new DustyShedSolver().prepare(mode).process();
	}

	private static class DustyShedData {
		List<Long> ids;
		Map<Long, Long> frequencyById;
	}

	private static class DustyShedSolver extends AOCPuzzleSolver<DustyShedData> {

		@Override
		protected DustyShedData parseData(List<String> input) throws IOException {
			DustyShedData data = new DustyShedData();
			data.ids = new ArrayList<>();
			data.frequencyById = new HashMap<>();

			for (String line : input) {
				String trimmed = line.trim();
				if (trimmed.isEmpty()) {
					continue;
				}
				long id = Long.parseLong(trimmed);
				data.ids.add(id);
				data.frequencyById.merge(id, 1L, Long::sum);
			}
			return data;
		}

		@Override
		protected void processPart1(DustyShedData parsedData) {
			List<Map.Entry<Long, Long>> sortedDesc = new ArrayList<>(parsedData.frequencyById.entrySet());
			sortedDesc.sort(Comparator.comparingLong(Map.Entry<Long, Long>::getValue).reversed()
					.thenComparingLong(Map.Entry::getKey));

			if (sortedDesc.size() < 3) {
				throw new IllegalStateException("Expected at least 3 distinct IDs, found " + sortedDesc.size());
			}
			if (sortedDesc.size() > 3 && sortedDesc.get(2).getValue().equals(sortedDesc.get(3).getValue())) {
				this.outputMessage("WARNING: Tie detected at 3rd/4th most common IDs!");
			}

			long product = 1L;
			for (int i = 0; i < 3; i++) {
				Map.Entry<Long, Long> entry = sortedDesc.get(i);
				this.testMessage("Most common #%d: ID=%d (count=%d)", i + 1, entry.getKey(), entry.getValue());
				product *= entry.getKey();
			}
			this.outputMessage("Part 1 - Product of 3 most common IDs (%d, %d, %d): %d",
					sortedDesc.get(0).getKey(), sortedDesc.get(1).getKey(), sortedDesc.get(2).getKey(), product);
		}

		@Override
		protected void processPart2(DustyShedData parsedData) {
			List<Map.Entry<Long, Long>> sortedAsc = new ArrayList<>(parsedData.frequencyById.entrySet());
			sortedAsc.sort(Comparator.comparingLong(Map.Entry<Long, Long>::getValue)
					.thenComparingLong(Map.Entry::getKey));

			if (sortedAsc.size() < 3) {
				throw new IllegalStateException("Expected at least 3 distinct IDs, found " + sortedAsc.size());
			}
			if (sortedAsc.size() > 3 && sortedAsc.get(2).getValue().equals(sortedAsc.get(3).getValue())) {
				this.outputMessage("WARNING: Tie detected at 3rd/4th least common IDs!");
			}

			long product = 1L;
			for (int i = 0; i < 3; i++) {
				Map.Entry<Long, Long> entry = sortedAsc.get(i);
				this.testMessage("Least common #%d: ID=%d (count=%d)", i + 1, entry.getKey(), entry.getValue());
				product *= entry.getKey();
			}
			this.outputMessage("Part 2 - Product of 3 least common IDs (%d, %d, %d): %d",
					sortedAsc.get(0).getKey(), sortedAsc.get(1).getKey(), sortedAsc.get(2).getKey(), product);
		}
	}

}
