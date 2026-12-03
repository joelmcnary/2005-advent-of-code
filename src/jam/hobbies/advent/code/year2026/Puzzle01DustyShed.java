/*
 * Created on May 30, 2026
 */
package jam.hobbies.advent.code.year2026;

import java.io.IOException;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jam.hobbies.advent.code.util.AOCPuzzleSolver;

public class Puzzle01DustyShed {
	public static final AOCPuzzleSolver.PuzzleMode MODE = AOCPuzzleSolver.PuzzleMode.SOLUTION;

	public static void main(String argv[]) throws IOException {
		new DustyShedSolver().prepare(MODE).process();
	}

	private static class DustyShedData {
		Map<Long, Long> idCountMap = new HashMap<>();
		List<String> input;
	}

	private static class DustyShedSolver extends AOCPuzzleSolver<DustyShedData> {

		@Override
		protected DustyShedData parseData(List<String> input) throws IOException {
			DustyShedData data = new DustyShedData();
			data.input = input;
			for (String line : input) {
				Long val = Long.valueOf(line);
				Long count = data.idCountMap.getOrDefault(val, Long.valueOf(0));
				data.idCountMap.put(val, Long.valueOf(count.longValue() + 1));
			}
			this.outputMessage("Parsed %d lines", data.input.size());
			return data;
		}

		@Override
		protected void processPart1(DustyShedData parsedData) {
			List<Map.Entry<Long, Long>> entryList = parsedData.idCountMap.entrySet().stream()
					.sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
					.toList();
			Long top1 = entryList.get(0).getKey();
			Long top2 = entryList.get(1).getKey();
			Long top3 = entryList.get(2).getKey();

			Long top1Count = entryList.get(0).getValue();
			Long top2Count = entryList.get(1).getValue();
			Long top3Count = entryList.get(2).getValue();

			this.outputMessage("Top ids are: %d (%d), %d (%d), and %d (%d).  Total value = %d", top1, top1Count, top2,
					top2Count, top3, top3Count, top1 * top2 * top3);
		}

		@Override
		protected void processPart2(DustyShedData parsedData) {
			List<Map.Entry<Long, Long>> entryList = parsedData.idCountMap.entrySet().stream()
					.sorted(Map.Entry.comparingByValue())
					.toList();
			Long bottom1 = entryList.get(0).getKey();
			Long bottom2 = entryList.get(1).getKey();
			Long bottom3 = entryList.get(2).getKey();

			Long bottom1Count = entryList.get(0).getValue();
			Long bottom2Count = entryList.get(1).getValue();
			Long bottom3Count = entryList.get(2).getValue();

			this.outputMessage("Top ids are: %d (%d), %d (%d), and %d (%d).  Total value = %d", bottom1, bottom1Count, bottom2,
					bottom2Count, bottom3, bottom3Count, bottom1 * bottom2 * bottom3);
		}
	}

}
