package jam.hobbies.advent.code.util;

public class DefaultEdge<N extends Node<? super N>> implements Edge<N> {
	protected N sourceNode;
	protected N targetNode;
	protected double weight = 1.0;

	public DefaultEdge() {
		super();
	}

	public N getOtherNode(N aNode) {
		if (aNode.equals(sourceNode)) {
			return targetNode;
		} else if (aNode.equals(targetNode)) {
			return sourceNode;
		}

		return null;
	}

	public void setSourceNode(N aSourceNode) {
		this.sourceNode = aSourceNode;

		return;
	}

	public N getSourceNode() {
		return sourceNode;
	}

	public void setTargetNode(N aTargetNode) {
		this.targetNode = aTargetNode;

		return;
	}

	public N getTargetNode() {
		return targetNode;
	}

	public void setWeight(double aWeight) {
		weight = aWeight;

		return;
	}

	public double getWeight() {
		return weight;
	}

	@SuppressWarnings("unchecked")
	public boolean equals(Object anObject) {
		if (anObject == null) {
			return false;
		}

		if (!(anObject instanceof Edge)) {
			return false;
		}

		Edge<N> that = (Edge<N>) anObject;

		return this.getSourceNode().equals(that.getSourceNode())
				&& this.getTargetNode().equals(that.getTargetNode());
	}

	public int hashCode() {
		return this.getSourceNode().hashCode() * this.getTargetNode().hashCode();
	}


	@SuppressWarnings("unchecked")
	public DefaultEdge<N> clone() throws CloneNotSupportedException {
		return (DefaultEdge<N>) super.clone();
	}
}
