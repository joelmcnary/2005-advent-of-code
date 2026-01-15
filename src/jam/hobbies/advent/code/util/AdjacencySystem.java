/*
 * Created on Jan 14, 2026
 */
package jam.hobbies.advent.code.util;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class AdjacencySystem<N extends Node<N>> {
	
	private Map<N, Integer> nodeNumberMap = new HashMap<>();
	private LongMatrix rootAdjacencyMatrix;
	private Map<Integer, LongMatrix> pathsOfLength;
	
	public static <T extends Node<T>, E extends Edge<T>> AdjacencySystem<T> of(Graph<T, E> g){
		AdjacencySystem<T> as = new AdjacencySystem<>();
		//Assign nodes numbers
		int nodeNumber = 0;
		for(T node : g.getNodes()) {
			as.nodeNumberMap.put(node, Integer.valueOf(nodeNumber));
			++nodeNumber;
		}
		int nodeSize = nodeNumber;
		System.out.printf("Assigned %d nodes their numbers%n", nodeSize);
		as.rootAdjacencyMatrix = LongMatrix.squareMatrix(nodeSize, 0L);
		for(T node : g.getNodes()) {
			Integer source = as.nodeNumberMap.get(node);
			Set<T> adjaciencies = g.getTargets(node);
			for(T ajd : adjaciencies) {
				Integer target = as.nodeNumberMap.get(ajd);
				System.out.printf("Assigning edge from %s(%d) to %s(%d)%n", node, source, ajd, target);
				as.rootAdjacencyMatrix.setEntry(source.intValue(), target.intValue(), 1L);
			}
		}
//		System.out.printf("Root Adjacency Matrix assigned: %n%s%n", as.rootAdjacencyMatrix);
		
		as.pathsOfLength = new HashMap<>();
		LongMatrix pathsOfLength = LongMatrix.identity(nodeSize);
		as.pathsOfLength.put(Integer.valueOf(0), pathsOfLength);
		
		for(int pathLength = 1; pathLength <= nodeSize; pathLength++) {
			pathsOfLength = pathsOfLength.multiplyBy(as.rootAdjacencyMatrix);
			as.pathsOfLength.put(Integer.valueOf(pathLength), pathsOfLength);
			System.out.printf("Calculated paths of length %d:%n", pathLength);
			//once we find no paths of a length, no need to look further.
			if(pathsOfLength.zeroMatrix()) {
				break;
			}
		}
		
		return as;
	}
	
	public long getPathCountFromNodeToNode(N source, N target) {
		int sourceNumber = nodeNumber(source);
		int targetNumber = nodeNumber(target);
		long total = 0;
		for(LongMatrix m : pathsOfLength.values() ) {
			total += m.getEntry(sourceNumber, targetNumber);
		}
		return total;
	}
	
	public long getPathCountFromNodeToNodeOfLength(N source, N target, int length) {
		int sourceNumber = nodeNumber(source);
		int targetNumber = nodeNumber(target);
		LongMatrix paths = pathsOfLength.get(Integer.valueOf(length));
		return paths==null?0L:paths.getEntry(sourceNumber, targetNumber);
	}
	
	private int nodeNumber(N node) {
		System.out.println("Looking for node " + node);
		return nodeNumberMap.get(node).intValue();
	}
}
