package ds2;

import java.util.HashMap;
import java.util.PriorityQueue;

/*
 *  CREATED BY: Kenny Mauricio Davila Castellanos
 *       FOR : DATA STRUCTURES II
 *   DO NOT REDISTRIBUTE!
 *
 *  MODIFIED BY: [YOUR NAME HERE!]
 * */

public class HuffmanTree {
    // TODO: add Attributes

    public final HuffmanTreeNode root;
    public final HashMap<Character, Integer> frequencies;
    /*
    * Constructor of the class.
    * */
    public HuffmanTree(HuffmanTreeNode root, HashMap<Character, Integer> frequencies){
        // TODO: Constructor logic

        this.root = root;
        this.frequencies = frequencies;
    }

    /*
    * This method prints a representation of the whole Huffman Tree.
    * For this, it can use the toString() method of the HuffmanTreeNodes.
    * However, to make the output human-readable, it should print every node
    * in the tree in pre-order, and it should add indentation per level, so that
    * it is easy to see the parents and the children of every node.
    *
    * It is recommended to create an auxiliary recursive function to handle the work.
    * */
    public void print(){
        print_helper(this.root,  0, "Root");
    }

    private void print_helper(HuffmanTreeNode node, int depth, String label){
        if(node == null){
            return;
        }
        String indent = "  ".repeat(depth); //2 spaces
        System.out.println(indent + label + ": " + node);
        print_helper(node.getLeft(), depth + 1, "L(0)");
        print_helper(node.getRight(), depth + 1, "R(1)");

    }


    /*
    * Compute the code book for this tree.
    * This requires traversing the tree, keeping track of the paths followed to reach
    *  every leaf. These paths will become the codes for the compressed characters,
    * and here they are represented using the HuffmanCode class.
    *
    * Inputs:
    *   - None, the codes can be computed from the root of the tree.
    *
    * Outputs:
    *   - A HashMap where the keys are the individual characters found in the tree leaves,
    *     and the values are the HuffmanCode objects that represent them.
    *
    * It is recommended to create an auxiliary recursive function to handle the work.
    * */
    public HashMap<Character, HuffmanCode> get_code_book(){

        HashMap<Character, HuffmanCode> code_book = new HashMap<>();

        if (this.root == null){

            return code_book;
        }

        if(this.root.isLeaf()) {
            //input has only one unique character
            code_book.put(root.character, new HuffmanCode(root.character, root.frequency, 0, 1));
            return code_book;
        }
        code_book_helper(this.root,0,0,code_book);
        return code_book;
    }

    //value is the bits of the path so far, length the number of bits the path has
    private void code_book_helper(HuffmanTreeNode node, int value, int length, HashMap<Character, HuffmanCode> code_book) {
        if (node.isLeaf()) {
            code_book.put(node.character, new HuffmanCode(node.character, node.frequency, value, length));

            return;
        }

        //going left appends a 0 bit
        code_book_helper(node.getLeft(), (value << 1), length + 1, code_book);
        //gping right appends a 1 bit
        code_book_helper(node.getRight(), (value << 1) | 1, length + 1, code_book);
    }


    /*
    * Computes the frequencies for every unique character on a given string.
    *
    * Input:
    *  - a long string with the data that will be compressed later
    *
    * Output:
    *  - a HashMap where the keys are the characters, and the values are Integers
    *    representing the corresponding character frequency.
    * */
    public static HashMap<Character, Integer> get_character_frequencies(String long_string){
        // TODO: your code here

        HashMap<Character, Integer> frequencies = new HashMap<>();
        for(int i = 0; i < long_string.length(); i++){
            char c = long_string.charAt(i);
            frequencies.merge(c, 1, Integer::sum);
        }

        return frequencies;
    }

    /*
    * A function that builds and return a tree from a given long string.
    * This requires to first compute the frequencies of each character by calling
    * the corresponding function. Then, the algorithm builds the tree using these
    * frequencies as priorities. After building separated singleton trees, one per
    * unique character, the algorithm merges them by always selecting the pairs with
    * the lowest frequencies. A priority queue is used to efficiently keep track of
    * the subtrees with the lowest frequency values.
    *
    * Input:
    *   - A long string with the data that will be compressed
    *
    * Output:
    *   - A HuffmanTree object.
    * */
    public static HuffmanTree build_from_string(String long_string){
        // TODO: 1) Compute the character frequencies, just call the function that does this

        HashMap<Character, Integer> frequencies = get_character_frequencies(long_string);
        // TODO: 2) create the priority queue, with singleton trees, one per character

        PriorityQueue<HuffmanTreeNode> queue = new PriorityQueue<>();
        for (Character c : frequencies.keySet()) {
            queue.add(new HuffmanTreeNode(c, frequencies.get(c), null, null));
        }
        if(queue.isEmpty()) {
            return new HuffmanTree(null, frequencies);
        }
        // TODO: 3) do the merging until its a single tree
        while (queue.size() > 1){
            HuffmanTreeNode left = queue.poll();
            HuffmanTreeNode right = queue.poll();
            HuffmanTreeNode parent = new HuffmanTreeNode('\0', left.frequency + right.frequency, left, right);
            queue.add(parent);

        }


        // TODO: 4) collect the root, should be the only element left in the priority queue
        HuffmanTreeNode root = queue.poll();

        // TODO: 5) create and return the tree
        return new HuffmanTree(root, frequencies);
    }

    }
