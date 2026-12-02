/*
 * Created on May 30, 2026
 */
package jam.hobbies.advent.code.year2026ai;

import java.io.IOException;
import java.util.List;

import jam.hobbies.advent.code.util.AOCPuzzleSolver;

public class Puzzle00Template {
	public static final AOCPuzzleSolver.PuzzleMode MODE = AOCPuzzleSolver.PuzzleMode.TEST;

	public static void main(String argv[]) throws IOException {
		new TemplateSolver().prepare(MODE).process();
	}

	private static class TemplateData {
		List<String> input;
	}

	private static class TemplateSolver extends AOCPuzzleSolver<TemplateData> {

		@Override
		protected TemplateData parseData(List<String> input) throws IOException {
			TemplateData data = new TemplateData();
			data.input = input;
			return data;
		}

		@Override
		protected void processPart1(TemplateData parsedData) {
			this.outputMessage("Part 1 not yet implemented.  Input consists of %d lines", parsedData.input.size());
		}

		@Override
		protected void processPart2(TemplateData parsedData) {
			this.outputMessage("Part 2 not yet implemented");
		}
	}

}
