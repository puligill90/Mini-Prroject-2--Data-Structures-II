package ds2;

/*
 *  CREATED BY: Kenny Mauricio Davila Castellanos
 *       FOR : DATA STRUCTURES II
 *    DO NOT REDISTRIBUTE!
 *    DO NOT MODIFY!!!
 */
public class HuffmanTreeNode implements Comparable<HuffmanTreeNode> {
    // Attributes of the class
    public final char character;
    public final int frequency;
    private HuffmanTreeNode left;
    private HuffmanTreeNode right;

    /*
    * Constructor
    * */
    public HuffmanTreeNode(char character, int frequency, HuffmanTreeNode left, HuffmanTreeNode right){
        this.character = character;
        this.frequency = frequency;
        this.left = left;
        this.right = right;
    }

    public HuffmanTreeNode getLeft(){
        return this.left;
    }

    public HuffmanTreeNode getRight(){
        return this.right;
    }

    public boolean isLeaf(){
        return this.left == null && this.right == null;
    }

    /*
    * Overriding default comparison.
    * A node with lower frequency will be considered smaller
    * */
    @Override
    public int compareTo(HuffmanTreeNode o) {
        Integer this_freq = this.frequency;
        Integer other_freq = o.frequency;
        return this_freq.compareTo(other_freq);
    }

    @Override
    public String toString() {
        return "[HTN: " + this.character + " (" + (int)(this.character) + "), " + this.frequency + "]";
    }
}
