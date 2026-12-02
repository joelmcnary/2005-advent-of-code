package jam.hobbies.advent.code.util;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class GraphUtil {
	/**
	 * Creates a new GraphUtil object.
	 */
	private GraphUtil() {
		super();
	}

	/**
	 * DOCUMENT ME!
	 *
	 * @param graph DOCUMENT ME!
	 * @param intendedSource DOCUMENT ME!
	 */
	public static <E extends Edge<N>, N extends Node<? super N>> void makeSingleSource(Graph<N, E> graph,
			N intendedSource) {
		Queue<N> aQueue = new LinkedList<N>();

		Set<N> processedNodes = new java.util.TreeSet<N>();
		aQueue.add(intendedSource);

		while (aQueue.peek() != null) {
			N source = aQueue.remove();

			for (N target : graph.getAdjacencies(source)) {
				if (!processedNodes.contains(target)) {
					graph.makeEdgeSingleDirection(source, target);

					if (!aQueue.contains(target)) {
						aQueue.add(target);
					}
				}
			}

			processedNodes.add(source);
		}
	}

	/**
	 * Implements a connectedness-determining algorithm
	 */
	public static <E extends Edge<N>, N extends Node<? super N>> boolean isConnected(Graph<N, E> aGraph) {
		java.util.Set<N> visitedNodes = new java.util.HashSet<N>();
		java.util.Set<N> unvisitedNodes = new java.util.HashSet<N>(aGraph.getNodes());

		if (!unvisitedNodes.isEmpty()) {
			N startingNode = aGraph.getNodes().iterator().next();
			visitedNodes.add(startingNode);
			unvisitedNodes.remove(startingNode);
		}

		java.util.Set<N> adjacentNodes = GraphUtil.determineAdjacentNodes(visitedNodes, unvisitedNodes, aGraph);
		while (!adjacentNodes.isEmpty()) {
			visitedNodes.addAll(adjacentNodes);
			unvisitedNodes.removeAll(adjacentNodes);
			adjacentNodes = GraphUtil.determineAdjacentNodes(visitedNodes, unvisitedNodes, aGraph);
		}

		return unvisitedNodes.isEmpty();
	}

	public static <E extends Edge<N>, N extends Node<? super N>> java.util.Collection<Graph<N, E>> getDisjointSubgraphs(
			Graph<N, E> aGraph) {
		Collection<Graph<N, E>> subGraphs = new java.util.ArrayList<Graph<N, E>>();

		java.util.Set<N> unvisitedNodes = new java.util.HashSet<N>(aGraph.getNodes());
		while (!unvisitedNodes.isEmpty()) {
			java.util.Set<N> visitedNodes = new java.util.HashSet<N>();

			N startingNode = unvisitedNodes.iterator().next();
			visitedNodes.add(startingNode);
			unvisitedNodes.remove(startingNode);

			java.util.Set<N> adjacentNodes = GraphUtil.determineAdjacentNodes(visitedNodes, unvisitedNodes, aGraph);
			while (!adjacentNodes.isEmpty()) {
				visitedNodes.addAll(adjacentNodes);
				unvisitedNodes.removeAll(adjacentNodes);
				adjacentNodes = GraphUtil.determineAdjacentNodes(visitedNodes, unvisitedNodes, aGraph);
			}
			Graph<N, E> subGraph = GraphUtil.createSubgraph(aGraph, visitedNodes);
			subGraphs.add(subGraph);
		}

		return subGraphs;
	}

	/**
	 * @param graph
	 * @param visitedNodes
	 * @return
	 */
	private static <E extends Edge<N>, N extends Node<? super N>> Graph<N, E> createSubgraph(Graph<N, E> graph,
			Set<N> nodeSet) {
		Graph<N, E> newGraph = graph.createBlankDuplicate();
		for (N aNode : nodeSet) {
			for (E anEdge : graph.getEdges(aNode)) {
				N otherNode = anEdge.getOtherNode(aNode);
				if (nodeSet.contains(otherNode)) {
					newGraph.addNode(aNode);
					newGraph.addNode(otherNode);
					newGraph.addEdge(anEdge);
				}
			}
		}
		return newGraph;
	}

	/**
	 * @param visitedNodes
	 * @param graph
	 * @return
	 */
	private static <E extends Edge<N>, N extends Node<? super N>> Set<N> determineAdjacentNodes(Set<N> visitedNodes,
			Set<N> unvisitedNodes, Graph<N, E> graph) {
		java.util.Set<N> adjacentNodes = new HashSet<N>();
		for (N aNode : visitedNodes) {
			for (N adjNode : graph.getAdjacencies(aNode)) {
				if (unvisitedNodes.contains(adjNode)) {
					adjacentNodes.add(adjNode);
				}
			}
		}
		return adjacentNodes;
	}

	
	public static <E extends Edge<N>, N extends Node<? super N>> List<List<N>> getHamiltonianCycles(Graph<N, E> g) {
		List<List<N>> retVal = new ArrayList<List<N>>();
		N n = g.getNodes().iterator().next();
		List<N> startingList = List.of(n);
		List<List<N>> childPaths = getChildPathsForHamiltonianCycle(g, startingList);
		for(List<N> childPath : childPaths) {
			if(childPath.size() == g.getNodes().size()) {
				N end = childPath.get(childPath.size()-1);
				E backToStart = g.getEdge(end, n);
				if(backToStart != null) {
					List<N> cycle = new ArrayList<>(childPath);
					cycle.add(n);
					retVal.add(cycle);
				}
			}
		}
		
		return retVal;		
	}
	
	private static  <E extends Edge<N>, N extends Node<? super N>> List<List<N>> getChildPathsForHamiltonianCycle(Graph<N, E> g, List<N> startingList) {
		List<List<N>> retVal = new ArrayList<>();
		N n = startingList.get(startingList.size()-1);
		boolean continued = false;
		//If we have more nodes to explore, do so.
		for(N target : g.getTargets(n)) {
			if(!startingList.contains(target)) {
				continued = true;
				List<N> childPath = new ArrayList<>(startingList);
				childPath.add(target);
				retVal.addAll(getChildPathsForHamiltonianCycle(g, childPath));
			}
		}
		//Otherwise, add this to the retVal;
		if(!continued) {
			retVal.add(startingList);
		}
		return retVal;
	}

	public static <E extends Edge<N>, N extends Node<? super N>> List<List<N>> getNodesDepthFirst(Graph<N, E> g) {
		List<List<N>> listOfLists = new ArrayList<List<N>>();
		Set<N> sources = g.getSources();
		for (N aNode : sources) {
			listOfLists.add(getNodesDepthFirst(g, aNode));
		}
		return listOfLists;
	}

	public static <E extends Edge<N>, N extends Node<? super N>> List<N> getNodesDepthFirst(Graph<N, E> g, N source) {
		Set<N> lookedAt = new HashSet<N>();
		return getNodesDepthFirst(g, source, lookedAt, false);
	}

	public static <E extends Edge<N>, N extends Node<? super N>> List<List<N>> getNodesDepthFirstByWeight(
			Graph<N, E> g) {
		List<List<N>> listOfLists = new ArrayList<List<N>>();
		Set<N> sources = g.getSources();
		for (N aNode : sources) {
			listOfLists.add(getNodesDepthFirstByWeight(g, aNode));
		}
		return listOfLists;
	}

	public static <E extends Edge<N>, N extends Node<? super N>> List<N> getNodesDepthFirstByWeight(Graph<N, E> g,
			N source) {
		Set<N> lookedAt = new HashSet<N>();
		return getNodesDepthFirst(g, source, lookedAt, true);
	}

	private static <E extends Edge<N>, N extends Node<? super N>> List<N> getNodesDepthFirst(Graph<N, E> g, N source,
			Set<N> lookedAt, boolean byWeight) {
		List<N> nodes = new ArrayList<N>();
		nodes.add(source);
		lookedAt.add(source);
		Collection<N> targets;
		if (byWeight) {
			List<E> orderedEdgeList = new ArrayList<E>(g.getTargetEdges(source));
			Collections.sort(orderedEdgeList, Comparator.comparing(Edge::getWeight));
			targets = new ArrayList<N>();
			for (E anEdge : orderedEdgeList) {
				N target = anEdge.getOtherNode(source);
				if (target != null) {
					targets.add(target);
				}
			}
		} else {
			targets = g.getTargets(source);
		}
		for (N target : targets) {
			if (!lookedAt.contains(target)) {
				nodes.addAll(getNodesDepthFirst(g, target, lookedAt, byWeight));
			}
		}
		return nodes;
	}

	public static <E extends Edge<N>, N extends Node<? super N>> List<List<N>> findAllPaths(Graph<N, E> g, N start,
			N end) {
		Set<N> lookedAt = new HashSet<>();
		N canonicalStart = g.getNode(start);
		N canonicalEnd = g.getNode(end);
		return GraphUtil.findAllPaths(g, canonicalStart, canonicalEnd, lookedAt);
	}

	public static <E extends Edge<N>, N extends Node<? super N>> List<List<N>> findAllPaths(Graph<N, E> g, N start,
			N end, Set<N> lookedAt) {
		List<List<N>> retVal = new ArrayList<>();
		if (start.equals(end)) {
			retVal.add(List.of(end));
		} else {
			lookedAt.add(start);
			Set<N> targets = g.getTargets(start);
			targets.removeAll(lookedAt);
			for (N target : targets) {
				List<List<N>> paths = GraphUtil.findAllPaths(g, target, end, lookedAt);
				for (List<N> path : paths) {
					List<N> buildAPath = new ArrayList<>();
					buildAPath.add(start);
					buildAPath.addAll(path);
					retVal.add(buildAPath);
				}
			}
			lookedAt.remove(start);
		}
		return retVal;
	}

	/**
	 * Returns a list of nodes reparesenting the minimum-distance Hamiltonian
	 * cycle of the indicated graph.
	 * The fist node in the path is the same as the last node; all other nodes
	 * in the graph are
	 * uniquely indclided in the path
	 * The Hamiltonian cycle visits each node once except for the starting
	 * node; it ends where it starts
	 */
	public static <E extends Edge<N>, N extends Node<? super N>> List<List<N>> findHamiltonianCycleUsingHeldKarpAlgorithm(
			Graph<N, E> g) {
		if (!GraphUtil.isConnected(g)) {
			throw new IllegalArgumentException("Hamiltonian Cycle not defined for disjoint graphs");
		}

		//Name each Node in the map;
		Map<N, Integer> nodeNames = new HashMap<>();
		Map<Integer, N> nodesByName = new HashMap<>();
		int nodeName = 0;
		for (N node : g.getNodes()) {
			++nodeName;
			nodeNames.put(node, nodeName);
			nodesByName.put(nodeName, node);
		}

		//create a map to hold the distance
		Map<String, HKANode<N>> distanceMap = new HashMap<>();

		//Choose a node at random from the graph.  It doesnt matter which one,so we will just take the first.
		N startingNode = nodesByName.get(1);

		//Start with the null subset of nodes and calculate the distance from starting node to each other node
		//in the graph.
		List<N> otherNodes = new ArrayList<>(g.getNodes());
		otherNodes.remove(startingNode);

		for (N node : otherNodes) {
			List<N> set = List.of(node);
			String setName = getSetName(set, nodeNames);
			String nodeKey = "g(" + setName + "," + nodeNames.get(node) + ")";
			BigDecimal distance = getWeight(g, startingNode, node);
			if (distance != null) {
				HKANode<N> hka = new HKANode<>();
				hka.distance = distance;
				hka.path.add(startingNode);
				hka.path.add(node);
				distanceMap.put(nodeKey, hka);
			}
		}

		//Now, compute the distances for the next steps of nodes
		//Start with path length(set size) 2 and work up
		for (int s = 2; s < nodesByName.size(); s++) {
			List<List<N>> subsets = CombinationsCalculator.choose(new ArrayList<>(otherNodes), s);
			for (List<N> subset : subsets) {
				String setName = getSetName(subset, nodeNames);
				//the best length 
				for (N k : subset) {
					List<N> nodesOtherThanK = new ArrayList<>(subset);
					nodesOtherThanK.remove(k);

					String nodeKey = "g(" + setName + "," + nodeNames.get(k) + ")";
					String exceptKSetName = getSetName(nodesOtherThanK, nodeNames);

					BigDecimal minDistance = null;
					List<N> minDistancePath = null;
					for (N m : nodesOtherThanK) {
						String nodeSearchKey = "g(" + exceptKSetName + "," + nodeNames.get(m) + ")";
						HKANode<N> knownDistance = distanceMap.get(nodeSearchKey);
						BigDecimal nodeDistance = getWeight(g, m, k);
						if (knownDistance != null && nodeDistance != null) {
							BigDecimal testDistance = new BigDecimal(
									knownDistance.distance.doubleValue() + nodeDistance.doubleValue());
							if (minDistance == null || testDistance.compareTo(minDistance) < 0) {
								minDistance = testDistance;
								minDistancePath = new ArrayList<>(knownDistance.path);
								minDistancePath.add(k);
							}
						}
					}
					if (minDistance != null) {
						HKANode<N> hka = new HKANode<>();
						hka.distance = minDistance;
						hka.path = minDistancePath;
						distanceMap.put(nodeKey, hka);
					}
				}
			}
		}

		String otherThanStartingSetName = getSetName(otherNodes, nodeNames);

		BigDecimal minDistance = null;
		List<List<N>> minDistanceCycles = null;

		for (N m : otherNodes) {
			String nodeSearchKey = "g(" + otherThanStartingSetName + "," + nodeNames.get(m) + ")";
			HKANode<N> knownDistance = distanceMap.get(nodeSearchKey);
			BigDecimal nodeDistance = getWeight(g, m, startingNode);
			if (knownDistance != null && nodeDistance != null) {
				BigDecimal testDistance = new BigDecimal(
						knownDistance.distance.doubleValue() + nodeDistance.doubleValue());
				if (minDistance == null || testDistance.compareTo(minDistance) < 0) {
					minDistance = testDistance;
					minDistanceCycles = new ArrayList<>();
				}
				if (testDistance.compareTo(minDistance) == 0) {
					List<N> minDistanceCycle = new ArrayList<>(knownDistance.path);
					minDistanceCycle.add(startingNode);
					minDistanceCycles.add(minDistanceCycle);
				}
			}
		}

		return minDistanceCycles;
	}

	private static class HKANode<N extends Node<? super N>> {
		List<N> path = new ArrayList<>();
		BigDecimal distance;

		public String toString() {
			return distance.toString();
		}

	}

	public static <E extends Edge<N>, N extends Node<? super N>> BigDecimal getWeight(Graph<N, E> g, N m, N k) {
		E edge = g.getBidirectionalEdge(m, k);
		//shjould not happen in a fully connected graph, but set to
		// max weight for a non fully connected graph
		if (edge == null) {
			return null;
		} else {
			return new BigDecimal(edge.getWeight());
		}
	}
	
	public static <E extends Edge<N>, N extends Node<? super N>> BigDecimal getPathWeight(List<N> path, Graph<N, E> g) {
		double total = 0.0;
		for (int i = 0; i < path.size() - 1; i++) {
			BigDecimal d = getWeight(g, path.get(i), path.get(i + 1));
			if (d == null) {
				return null;
			}
			total += d.doubleValue();
		}
		return new BigDecimal(total);
	}


	private static <E extends Edge<N>, N extends Node<? super N>> String getSetName(List<N> set,
			Map<N, Integer> nodeNames) {
		if (set == null || set.isEmpty()) {
			return "{}";
		}
		List<Integer> includedNodes = new ArrayList<>();
		for (N n : set) {
			includedNodes.add(nodeNames.get(n));
		}
		Collections.sort(includedNodes);
		List<String> names = includedNodes.stream().map(i -> String.valueOf(i)).toList();
		return "{" + String.join(",", names) + "}";
	}

}
