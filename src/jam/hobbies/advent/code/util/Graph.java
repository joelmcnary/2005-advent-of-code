package jam.hobbies.advent.code.util;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Graph<N extends Node<? super N>, E extends Edge<N>> {
	private Class<? super E> edgeClass = null;
	private Map<N, Set<E>> sourceMap = new HashMap<N, Set<E>>(); 
	private Map<N, Set<E>> targetMap = new HashMap<N, Set<E>>();
	private Set<E> edgeSet = new HashSet<E>();
	private Set<N> nodeSet = new HashSet<N>();
	private Set<N> sinkNodes = new HashSet<N>();
	private Set<N> sourceNodes = new HashSet<N>();

	@SuppressWarnings("unchecked")
	public Graph() {
		super();
		edgeClass = (Class<? super E>) DefaultEdge.class;
	}
	
	public Graph(Graph<N, E> that) {
		this.edgeClass = that.edgeClass;		
		for(N node : that.nodeSet) {
			this.addNode(node);
		}
		for(E edge : that.edgeSet) {
			this.addEdge(edge.getSourceNode(), edge.getTargetNode(), edge.getWeight());
		}
	}
	
	public Graph(Class<? super E> anEdgeClass) {
		super();
		edgeClass = anEdgeClass;
	}

	public Set<N> getAdjacencies(N node) {
		Set<N> adjancies = new HashSet<N>(this.getSources(node));
		adjancies.addAll(this.getTargets(node));

		return adjancies;
	}

	public E getBidirectionalEdge(N testSource, N testTarget) {
		E testEdge = this.createEdge(testSource, testTarget);
		E anEdge = this.getEdge(testEdge);

		if (anEdge == null) {
			testEdge = this.createEdge(testTarget, testSource);
			anEdge = this.getEdge(testEdge);
		}

		return anEdge;
	}

	public E getEdge(N testSource, N testTarget) {
		E testEdge = this.createEdge(testSource, testTarget);

		return this.getEdge(testEdge);
	}

	public E getEdge(E testEdge) {
		if (testEdge == null) {
			return null;
		}

		for (E anEdge : edgeSet) {
			if (anEdge.equals(testEdge)) {
				return anEdge;
			}
		}

		return null;
	}

	public Set<E> getEdges() {
		return edgeSet;
	}

	public Set<E> getEdges(N node) {
		Set<E> edges = new HashSet<E>(this.getSourceEdges(node));
		edges.addAll(this.getTargetEdges(node));

		return edges;
	}

	public Set<E> getEdges(N node1, N node2) {
		Set<E> edgeSet = new java.util.HashSet<E>();
		E anEdge = this.getEdge(node1, node2);

		if (anEdge != null) {
			edgeSet.add(anEdge);
		}

		anEdge = this.getEdge(node2, node1);

		if (anEdge != null) {
			edgeSet.add(anEdge);
		}

		return edgeSet;
	}

	/**
	 * Returns the canonical version of the test node More formally, the node
	 * returned is the node n in the nodeSet such that n.equals(testNode). If
	 * testNode is null, or if it does not exist in the set, then null is
	 * returned.
	 *
	 * @param testNode the node to test
	 *
	 * @return the matching canonical version of the node.
	 */
	public N getNode(N testNode) {
		if (testNode == null) {
			return null;
		}

		for (N aNode : nodeSet) {
			if (aNode.equals(testNode)) {
				return aNode;
			}
		}

		return null;
	}

	public Set<N> getNodes() {
		return nodeSet;
	}

	public Set<N> getSinks() {
		return sinkNodes;
	}

	public Set<E> getSourceEdges(N node) {
		Set<E> sourceEdges = targetMap.get(node);

		if (sourceEdges == null) {
			sourceEdges = new HashSet<E>();
		}

		return sourceEdges;
	}

	public Set<N> getSources(N node) {
		Set<N> sources = new HashSet<N>();

		for (E anEdge : this.getSourceEdges(node)) {
			sources.add(anEdge.getOtherNode(node));
		}

		return sources;
	}

	public Set<N> getSources() {
		return sourceNodes;
	}

	public Set<E> getTargetEdges(N node) {
		Set<E> targetEdges = sourceMap.get(node);

		if (targetEdges == null) {
			targetEdges = new HashSet<E>();
		}

		return targetEdges;
	}

	public Set<N> getTargets(N node) {
		Set<N> targets = new HashSet<N>();
		for (E anEdge : this.getTargetEdges(node)) {
			targets.add(anEdge.getOtherNode(node));
		}

		return targets;
	}

	public E addBidirectionalEdge(N sourceNode, N targetNode) {
		return this.addBidirectionalEdge(sourceNode, targetNode, 1.0);
	}

	public E addBidirectionalEdge(N sourceNode, N targetNode,
			double weight) {
		E anEdge = this.createEdge(sourceNode, targetNode);
		anEdge.setWeight(weight);

		return this.addBidirectionalEdge(anEdge);
	}

	public E addBidirectionalEdge(E anEdge) {
		edgeSet.add(anEdge);

		N sourceNode = anEdge.getSourceNode();
		N targetNode = anEdge.getTargetNode();

		this.addEdgeFromSourceToTarget(anEdge, sourceNode, targetNode);
		this.addEdgeFromSourceToTarget(anEdge, targetNode, sourceNode);

		return anEdge;
	}

	public E addEdge(N sourceNode, N targetNode) {
		return this.addEdge(sourceNode, targetNode, 1.0);
	}

	public E addEdge(N sourceNode, N targetNode, double weight) {
		E anEdge = this.createEdge(sourceNode, targetNode);
		anEdge.setWeight(weight);

		return this.addEdge(anEdge);
	}

	public E addEdge(E anEdge) {
		edgeSet.add(anEdge);

		N sourceNode = anEdge.getSourceNode();
		N targetNode = anEdge.getTargetNode();

		this.addEdgeFromSourceToTarget(anEdge, sourceNode, targetNode);

		return anEdge;
	}

	public void addNode(N node) {
		if (nodeSet.contains(node)) {
			return;
		}
		nodeSet.add(node);
		sinkNodes.add(node);
		sourceNodes.add(node);
		sourceMap.remove(node);
		targetMap.remove(node);
	}

	public E makeEdgeSingleDirection(N sourceNode, N targetNode) {
		E anEdge = this.getBidirectionalEdge(sourceNode, targetNode);
		this.removeBidirectionalEdge(anEdge);

		if (!anEdge.getSourceNode().equals(sourceNode)) {
			N temp = anEdge.getTargetNode();
			anEdge.setTargetNode(anEdge.getSourceNode());
			anEdge.setSourceNode(temp);
		}

		this.addEdge(anEdge);

		return anEdge;
	}

	public void removeBidirectionalEdge(N sourceNode, N targetNode) {
		E anEdge = this.getEdge(sourceNode, targetNode);

		if (anEdge == null) {
			anEdge = this.getEdge(targetNode, sourceNode);
		}

		this.removeBidirectionalEdge(anEdge);
	}

	public void removeBidirectionalEdge(E anEdge) {
		if (anEdge == null) {
			// Edge does not exist
			return;
		}

		N sourceNode = anEdge.getSourceNode();
		N targetNode = anEdge.getTargetNode();

		if (!edgeSet.remove(anEdge)) {
			// Edge does not exist
			return;
		}

		this.removeEdgeFromSourceToTarget(anEdge, sourceNode, targetNode);
		this.removeEdgeFromSourceToTarget(anEdge, targetNode, sourceNode);
	}

	public void removeEdge(N sourceNode, N targetNode) {
		E anEdge = this.getEdge(sourceNode, targetNode);
		this.removeEdge(anEdge);
	}

	public void removeEdge(E anEdge) {
		if (anEdge == null) {
			// Edge does not exist
			return;
		}

		N sourceNode = anEdge.getSourceNode();
		N targetNode = anEdge.getTargetNode();

		if (!edgeSet.remove(anEdge)) {
			// Edge does not exist
			return;
		}

		this.removeEdgeFromSourceToTarget(anEdge, sourceNode, targetNode);
	}

	public void removeNode(N node) {
		for (E anEdge : this.getEdges(node)) {
			this.removeEdge(anEdge);
		}

		nodeSet.remove(node);
		sinkNodes.remove(node);
		sourceNodes.remove(node);
	}

	public void reversePolarity(N sourceNode, N targetNode) {
		E anEdge = this.getEdge(sourceNode, targetNode);
		this.reversePolarity(anEdge);
	}

	public void reversePolarity(E anEdge) {
		this.removeEdge(anEdge);

		N temp = anEdge.getSourceNode();
		anEdge.setSourceNode(anEdge.getTargetNode());
		anEdge.setTargetNode(temp);
		this.addEdge(anEdge);
	}

	private void addEdgeFromSourceToTarget(E anEdge, N sourceNode,
			N targetNode) {
		Set<E> targets = sourceMap.get(sourceNode);

		if ((targets == null) || targets.isEmpty()) {
			targets = new HashSet<E>();
			sourceMap.put(sourceNode, targets);
			sinkNodes.remove(sourceNode);
		}

		targets.add(anEdge);

		Set<E> sources = targetMap.get(targetNode);

		if ((sources == null) || sources.isEmpty()) {
			sources = new HashSet<E>();
			targetMap.put(targetNode, sources);
			sourceNodes.remove(targetNode);
		}

		sources.add(anEdge);

		return;
	}

	@SuppressWarnings("unchecked")
	private E createEdge(N sourceNode, N targetNode) {
		try {
			E anEdge = (E) edgeClass.getConstructor(new Class[] {}).newInstance(new Object[] {});
			anEdge.setSourceNode(sourceNode);
			anEdge.setTargetNode(targetNode);

			return anEdge;
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	private void removeEdgeFromSourceToTarget(E anEdge, N sourceNode,
			N targetNode) {
		Set<E> targets = sourceMap.get(sourceNode);

		if (targets == null) {
			// Edge does not exist
			return;
		}

		targets.remove(anEdge);

		if (targets.isEmpty()) {
			sinkNodes.add(sourceNode);
		}

		Set<E> sources = targetMap.get(targetNode);

		if (sources == null) {
			// Edge does not exist
			return;
		}

		sources.remove(anEdge);

		if (sources.isEmpty()) {
			sourceNodes.add(targetNode);
		}

		return;
	}

	public Graph<N, E> createBlankDuplicate() {
		return new Graph<N, E>(this.edgeClass);
	}

	public Integer getNodeSize() {
		return Integer.valueOf(this.getNodes().size());
	}
}
