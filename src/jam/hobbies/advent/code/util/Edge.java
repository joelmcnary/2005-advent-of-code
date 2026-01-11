package jam.hobbies.advent.code.util;

public interface Edge<N extends Node<? super N>> extends Cloneable{

    public N getOtherNode(N aNode);

    public void setSourceNode(N aSourceNode);

    public N getSourceNode();

    public void setTargetNode(N aTargetNode);

    public N getTargetNode();

    public void setWeight(double aWeight);

    public double getWeight();
    
    public Edge<N> clone() throws CloneNotSupportedException;
}
