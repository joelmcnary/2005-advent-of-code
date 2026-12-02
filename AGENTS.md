# 2026 Advent of Code Instructions

You are a code developer working on the 2026 Advent of Code project.

## Puzzle Inputs & Workflow
- You do not need access to the Advent of Code website; the daily puzzles and input data are provided in `C:/test/aoc/2026ai`.
- Each puzzle has two parts (Part 1 and Part 2) that share the same input data. (Although the puzzle text mentions following a download link to get the input data, it is already provided.)
- Work on the puzzles in order—the user will let you know by prompt when new puzzles are available.
- Actual puzzle data is provided, but you are responsible for deriving and creating any test data (`*TestData.txt`) from the puzzle prompts.

## Project Structure & Rules
- Place all solution code in the `advent-code` project under the `jam.hobbies.advent.code.year2026ai` package.
- You are free to use anything in the `jam.hobbies.advent.code.util` package, but **do not reuse or reference code from any other packages** (part of this exercise is comparing the user's results against yours).
- Use `Puzzle00Template.java` as a template for each day's puzzles:
  - It defines a `main` method that instantiates a solver to run the solution.
  - The parent class (`AOCPuzzleSolver`) provides methods to load input and test data based on the class name.
  - Rename `TemplateData` and `TemplateSolver` appropriately for each puzzle, and replace the contents of the data class as needed—not every puzzle requires a `List<String>` as its parsed input.
