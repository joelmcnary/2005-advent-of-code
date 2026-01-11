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
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import jam.hobbies.advent.code.util.DefaultEdge;
import jam.hobbies.advent.code.util.Graph;
import jam.hobbies.advent.code.util.GraphUtil;
import jam.hobbies.advent.code.util.Node;
import jam.hobbies.advent.code.util.ThreeDPoint;

public class Puzzle8JuntionBoxes {

	public static final List<String> TEST_DATA = Arrays.asList(new String[] {
				"162,817,812",
				"57,618,57",
				"906,360,560",
				"592,479,940",
				"352,342,300",
				"466,668,158",
				"542,29,236",
				"431,825,988",
				"739,650,466",
				"52,470,668",
				"216,146,977",
				"819,987,18",
				"117,168,530",
				"805,96,715",
				"346,949,466",
				"970,615,88",
				"941,993,340",
				"862,61,35",
				"984,92,344",
				"425,690,689"
	});

	public static final String INPUT_FILE = "C:/test/AoCPuzzle8Input.txt";
	public static final int NUM_CONNECTIONS = 1000;
	public static final int X_LARGEST_GRAPHS = 3;

	public static final class JunctionBox implements Node<JunctionBox> {
		private ThreeDPoint location;

		public JunctionBox(ThreeDPoint point) {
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
			JunctionBox other = (JunctionBox) obj;
			if (this.location == null) {
				if (other.location != null)
					return false;
			} else if (!this.location.equals(other.location))
				return false;
			return true;
		}

		public ThreeDPoint getLocation() {
			return location;
		}

		public String toString() {
			return String.format("JunctionBox @ %s", location);
		}
	}

	public static final class JunctionBoxEdge extends DefaultEdge<JunctionBox> {
		private Optional<Double> distance = Optional.ofNullable(null);

		public double getDistance() {
			if (distance.isEmpty()) {
				distance = Optional.of(this.calculateDistance());
			}
			return distance.get().doubleValue();
		}

		private Double calculateDistance() {
			ThreeDPoint sourceLocation = this.getSourceNode().getLocation();
			ThreeDPoint targetLocation = this.getTargetNode().getLocation();

			return Double.valueOf(sourceLocation.distanceTo(targetLocation));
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
		Graph<JunctionBox, JunctionBoxEdge> g = buildJunctionBoxGraph(input);
		List<JunctionBoxEdge> allEdges = new ArrayList<>(g.getEdges());
		Collections.sort(allEdges, Comparator.comparing(JunctionBoxEdge::getDistance));
		makeTopConnections(NUM_CONNECTIONS, allEdges);
		connectToSingleCircuit(g.getNodeSize(), allEdges);
	}

	private static void connectToSingleCircuit(Integer targetGraphSize, List<JunctionBoxEdge> allEdges) {
		Graph<JunctionBox, JunctionBoxEdge> activatedGraph = new Graph<>(JunctionBoxEdge.class);
		for(JunctionBoxEdge anEdge : allEdges) {
			JunctionBox source = anEdge.getSourceNode();
			JunctionBox target = anEdge.getTargetNode();
			activatedGraph.addNode(source);
			activatedGraph.addNode(target);
			activatedGraph.addBidirectionalEdge(source, target);
			if(activatedGraph.getNodeSize().equals(targetGraphSize)) {
				List<Graph<JunctionBox, JunctionBoxEdge>> disjointSubgraphs = new ArrayList<>(
						GraphUtil.getDisjointSubgraphs(activatedGraph));
				if(disjointSubgraphs.size() == 1) {
					int sourceX = source.location.getX();
					int targetX = target.location.getX();
					long result = sourceX * targetX;
					System.out.println("Distance from wall: " + result);
					break;
				}
			}
			
		}
	}

	private static void makeTopConnections(int numConnections, List<JunctionBoxEdge> allEdges) {
		Graph<JunctionBox, JunctionBoxEdge> activatedGraph = new Graph<>(JunctionBoxEdge.class);
		int connectionsMade = 0;
		// Danger Will Robinson! for loop Abuse
		for (int index = 0; connectionsMade < numConnections; index++) {
			JunctionBoxEdge anEdge = allEdges.get(index);

			JunctionBox source = anEdge.getSourceNode();
			JunctionBox target = anEdge.getTargetNode();
			activatedGraph.addNode(source);
			activatedGraph.addNode(target);

			List<JunctionBox> connectedNodes = GraphUtil.getNodesDepthFirst(activatedGraph, source);
			if (!connectedNodes.contains(target)) {
				activatedGraph.addBidirectionalEdge(source, target);
			}
			++connectionsMade;
		}

		List<Graph<JunctionBox, JunctionBoxEdge>> subgraphs = new ArrayList<>(
				GraphUtil.getDisjointSubgraphs(activatedGraph));
		Collections.sort(subgraphs, Comparator.comparing(Graph::getNodeSize));
		Collections.reverse(subgraphs);

		long total = 1;
		for (int index = 0; index < X_LARGEST_GRAPHS; index++) {
			Graph<JunctionBox, JunctionBoxEdge> subgraph = subgraphs.get(index);
			total *= subgraph.getNodeSize();
		}

		System.out.println("Multiplicative size of thre largest graphs: " + total);
	}

	private static Graph<JunctionBox, JunctionBoxEdge> buildJunctionBoxGraph(List<String> input) {
		Graph<JunctionBox, JunctionBoxEdge> g = new Graph<>(JunctionBoxEdge.class);
		Set<JunctionBox> existingNodes = new HashSet<>();

		for (String line : input) {
			ThreeDPoint point = readPoint(line);
			JunctionBox newBox = new JunctionBox(point);
			g.addNode(newBox);
			for (JunctionBox existing : existingNodes) {
				g.addEdge(newBox, existing);
			}
			existingNodes.add(newBox);
		}

		return g;
	}

	private static ThreeDPoint readPoint(String line) {
		String[] pos = line.split(",");

		int x = Integer.parseInt(pos[0]);
		int y = Integer.parseInt(pos[1]);
		int z = Integer.parseInt(pos[2]);
		return new ThreeDPoint(x, y, z);
	}
}
