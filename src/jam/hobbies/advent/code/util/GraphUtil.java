package jam.hobbies.advent.code.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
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
    public static <E extends Edge<N>, N extends Node<? super N>> void makeSingleSource(Graph<N, E> graph, N intendedSource) {
        Queue<N> aQueue = new LinkedList<N>();

        Set<N> processedNodes = new java.util.TreeSet<N>();
        aQueue.add(intendedSource);

        while (aQueue.peek() != null) {
            N source = aQueue.remove();

            for (N target  : graph.getAdjacencies(source) ) {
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
    public static<E extends Edge<N>, N extends Node<? super N>> boolean isConnected(Graph<N, E> aGraph){
        java.util.Set<N> visitedNodes = new java.util.TreeSet<N>();
        java.util.Set<N> unvisitedNodes = new java.util.TreeSet<N>(aGraph.getNodes());
        
        if(!unvisitedNodes.isEmpty()){
            N startingNode =  aGraph.getNodes().iterator().next();
            visitedNodes.add(startingNode);
            unvisitedNodes.remove(startingNode);
        }
        
        java.util.Set<N> adjacentNodes = GraphUtil.determineAdjacentNodes(visitedNodes, unvisitedNodes, aGraph);
        while(!adjacentNodes.isEmpty()){
            visitedNodes.addAll(adjacentNodes);
            unvisitedNodes.removeAll(adjacentNodes);
            adjacentNodes = GraphUtil.determineAdjacentNodes(visitedNodes, unvisitedNodes, aGraph);
        }
        
        return unvisitedNodes.isEmpty();        
    }
    
    public static <E extends Edge<N>, N extends Node<? super N>> java.util.Collection<Graph<N, E>> getDisjointSubgraphs(Graph<N, E> aGraph){
        Collection<Graph<N, E>> subGraphs = new java.util.ArrayList<Graph<N, E>>();

        java.util.Set<N> unvisitedNodes = new java.util.HashSet<N>(aGraph.getNodes());
        while(!unvisitedNodes.isEmpty()){
            java.util.Set<N> visitedNodes = new java.util.HashSet<N>();
            
            N startingNode = unvisitedNodes.iterator().next();
            visitedNodes.add(startingNode);
            unvisitedNodes.remove(startingNode);
            
            java.util.Set<N> adjacentNodes = GraphUtil.determineAdjacentNodes(visitedNodes, unvisitedNodes, aGraph);
            while(!adjacentNodes.isEmpty()){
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
    private static <E extends Edge<N>, N extends Node<? super N>> Graph<N, E> createSubgraph(Graph<N, E> graph, Set<N> nodeSet) {
        Graph<N, E> newGraph =  graph.createBlankDuplicate();
        for(N aNode : nodeSet) {
        	for(E anEdge : graph.getEdges(aNode)) {
                N otherNode = anEdge.getOtherNode(aNode);
                if(nodeSet.contains(otherNode)){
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
    private static <E extends Edge<N>, N extends Node<? super N>> Set<N> determineAdjacentNodes(Set<N> visitedNodes, Set<N> unvisitedNodes, Graph<N, E> graph) {
        java.util.Set<N> adjacentNodes = new HashSet<N>();
        for(N aNode : visitedNodes) {
        	for(N adjNode : graph.getAdjacencies(aNode)) {
                if(unvisitedNodes.contains(adjNode)){
                    adjacentNodes.add(adjNode);
                }
            }
        }
        return adjacentNodes;
    }
    
    public static <E extends Edge<N>, N extends Node<? super N>> List<List<N>> getNodesDepthFirst(Graph<N, E> g) {
        List<List<N>> listOfLists = new ArrayList<List<N>>();
        Set<N> sources = g.getSources();
        for(N aNode : sources) {
        	listOfLists.add(getNodesDepthFirst(g, aNode));
        }
        return listOfLists;
    }

    public static <E extends Edge<N>, N extends Node<? super N>> List<N> getNodesDepthFirst(Graph<N, E> g, N source){
        Set<N> lookedAt = new HashSet<N>();
        return getNodesDepthFirst(g, source, lookedAt, false);
    }

    public static <E extends Edge<N>, N extends Node<? super N>> List<List<N>> getNodesDepthFirstByWeight(Graph<N, E> g) {
    	List<List<N>> listOfLists = new ArrayList<List<N>>();
        Set<N> sources = g.getSources();
        for(N aNode : sources) {
            listOfLists.add(getNodesDepthFirstByWeight(g, aNode));
        }
        return listOfLists;
    }

    public static <E extends Edge<N>, N extends Node<? super N>> List<N> getNodesDepthFirstByWeight(Graph<N, E> g, N source){
        Set<N> lookedAt = new HashSet<N>();
        return getNodesDepthFirst(g, source, lookedAt, true);
    }

    private static <E extends Edge<N>, N extends Node<? super N>> List<N> getNodesDepthFirst(Graph<N, E> g, N source, Set<N> lookedAt, boolean byWeight) {
        List<N> nodes = new ArrayList<N>();
        nodes.add(source);
        lookedAt.add(source);
        Collection<N> targets;
        if(byWeight) {
            List<E> orderedEdgeList = new ArrayList<E>(g.getTargetEdges(source));
            Collections.sort(orderedEdgeList, Comparator.comparing(Edge::getWeight));
            targets = new ArrayList<N>();
            for(E anEdge : orderedEdgeList) {
                N target = anEdge.getOtherNode(source);
                if(target != null) {
                    targets.add(target);
                }
            }
        } else {
            targets = g.getTargets(source);
        }
        for(N target : targets) {
            if(!lookedAt.contains(target)) {
                nodes.addAll(getNodesDepthFirst(g, target, lookedAt, byWeight));
            }
        }
        return nodes;
    }

	public static <E extends Edge<N>, N extends Node<? super N>> List<List<N>> findAllPaths(Graph<N, E> g, N start, N end) {
		Set<N> lookedAt = new HashSet<>();
		N canonicalStart = g.getNode(start);
		N canonicalEnd = g.getNode(end);
		return GraphUtil.findAllPaths(g, canonicalStart, canonicalEnd, lookedAt);
	}
	
	public static <E extends Edge<N>, N extends Node<? super N>> List<List<N>> findAllPaths(Graph<N, E> g, N start, N end, Set<N> lookedAt) {
		List<List<N>> retVal = new ArrayList<>();
		if(start.equals(end)) {
			retVal.add(List.of(end));
		} else {
			lookedAt.add(start);
			Set<N> targets = g.getTargets(start);
			targets.removeAll(lookedAt);
			for(N target : targets) {
				List<List<N>> paths = GraphUtil.findAllPaths(g, target, end, lookedAt);
				for(List<N> path : paths) {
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

}
