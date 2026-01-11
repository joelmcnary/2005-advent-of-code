/*
 * Created on Dec 5, 2025
 */
package jam.hobbies.advent.code;

import java.awt.Point;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import jam.hobbies.advent.code.util.DefaultEdge;
import jam.hobbies.advent.code.util.Graph;
import jam.hobbies.advent.code.util.Node;

public class Puzzle7TachyonBeams {

	public static final List<String> TEST_DATA = Arrays.asList(new String[] {
				".......S.......",
				"...............",
				".......^.......",
				"...............",
				"......^.^......",
				"...............",
				".....^.^.^.....",
				"...............",
				"....^.^...^....",
				"...............",
				"...^.^...^.^...",
				"...............",
				"..^...^.....^..",
				"...............",
				".^.^.^.^.^...^.",
				"..............."
				});	
	
	public static final String INPUT_FILE = "C:/test/AoCPuzzle7Input.txt";

	public static final class TachyonSplitter implements Node<TachyonSplitter>{
		private Point location;
		private boolean activated;
		private Optional<Long> timelineParticipation = Optional.ofNullable(null);
		
		public TachyonSplitter(Point point) {
			this.location = point;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + ((this.location == null) ? 0 : this.location.hashCode());
			return result;
		}
		
		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			TachyonSplitter other = (TachyonSplitter) obj;
			if (this.location == null) {
				if (other.location != null)
					return false;
			} else if (!this.location.equals(other.location))
				return false;
			return true;
		}
	}
	
	
	public static void main(String argv[]) throws IOException {
		List<String> input = TEST_DATA;
		if (argv.length > 0) {
			String inputFile = argv[0];
			input = Files.readAllLines(Path.of(inputFile));
		} else if (new File(INPUT_FILE).exists()) {
			String inputFile = INPUT_FILE;
			input = Files.readAllLines(Path.of(inputFile));
		}
		process(input);
	}

	private static void process(List<String> input) {
		int width = input.get(0).length();
		int height = input.size() * -1;
		Graph<TachyonSplitter, DefaultEdge<TachyonSplitter>> g = buildTachyonGraph(input);
		Point p = findStartingPoint(input);
		fireTachyonBeam(null, p, g, width, height, new HashMap<>());
		int activatedNodes = 0;
		for(TachyonSplitter s : g.getNodes()) {
			if(s.activated) {
				++activatedNodes;
			}
		}
		
		long totalTimelines = 0;
		Set<TachyonSplitter> sources = g.getSources();
		for(TachyonSplitter s : sources) {
			if(s.activated) {
				countTimelines(s, g);
				totalTimelines += s.timelineParticipation.get();						
			}
		}
				
		System.out.println("Total tachyon splits: " + activatedNodes);
		System.out.println("Total timelines: " + totalTimelines);
	}


	private static void countTimelines(TachyonSplitter s,
			Graph<TachyonSplitter, DefaultEdge<TachyonSplitter>> g) {
		
		if(s.timelineParticipation.isPresent()) {
			return;
		}
		Set<TachyonSplitter> targets = g.getTargets(s);
		long timelines = 2 - targets.size();
		for(TachyonSplitter t : targets) {
			countTimelines(t, g);
			timelines += t.timelineParticipation.get();
		}
		s.timelineParticipation = Optional.of(Long.valueOf(timelines));
	}

	private static void fireTachyonBeam(TachyonSplitter sourceSplitter, Point emittingPoint, Graph<TachyonSplitter, DefaultEdge<TachyonSplitter>> g, int width, int height, Map<Point, Optional<TachyonSplitter>> emittedPoints) {
		if(emittedPoints.keySet().contains(emittingPoint)) {
			Optional<TachyonSplitter> target = emittedPoints.get(emittingPoint);
			if(target.isPresent()) {
				if(sourceSplitter != null) {
					g.addEdge(sourceSplitter, target.get());
				}				
			}
			return;
		}
		if(emittingPoint.x < 0 || emittingPoint.x >= width) {
			return;
		}
		int testY = emittingPoint.y;
		Point testPoint = new Point(emittingPoint.x, testY);
		TachyonSplitter testSplitter = new TachyonSplitter(testPoint);
		TachyonSplitter goldSplitter = g.getNode(testSplitter);
		while(goldSplitter == null && testY > height) {
			--testY;
			testPoint = new Point(emittingPoint.x, testY);
			testSplitter = new TachyonSplitter(testPoint);
			goldSplitter = g.getNode(testSplitter);
		}
		if(goldSplitter != null) {
			if(sourceSplitter != null) {
				g.addEdge(sourceSplitter, goldSplitter);
			}
			goldSplitter.activated = true;
			fireTachyonBeam(goldSplitter, new Point(testPoint.x+1, testY), g, width, height, emittedPoints);
			fireTachyonBeam(goldSplitter, new Point(testPoint.x-1, testY), g, width, height, emittedPoints);
		}
		emittedPoints.put(emittingPoint, Optional.ofNullable(goldSplitter));
	}

	private static Point findStartingPoint(List<String> input) {
		for(int y = 0; y < input.size()-1; y++) {
			String line = input.get(y);
			for(int x = 0; x < line.length(); x++) {
				if(line.charAt(x) == 'S') {
					return new Point(x, -y);
				}
			}
		}
		return null;
	}

	private static Graph<TachyonSplitter, DefaultEdge<TachyonSplitter>> buildTachyonGraph(List<String> input) {
		Graph<TachyonSplitter, DefaultEdge<TachyonSplitter>> g = new Graph<>();
		int width = input.get(0).length();
		for(int y = 0; y < input.size()-1; y++) {
			String line = input.get(y);
			for(int x = 0; x < width; x++) {
				if(line.charAt(x) == '^') {
					g.addNode(new TachyonSplitter(new Point(x, -y)));
				}
			}
		}
		return g;
	}
}
