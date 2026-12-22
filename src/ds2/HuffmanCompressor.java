package ds2;

/*
 *  CREATED BY: Kenny Mauricio Davila Castellanos
 *       FOR : DATA STRUCTURES II
 *   DO NOT REDISTRIBUTE!
 *
 *  MODIFIED BY: [YOUR NAME HERE!]
 * */

import java.util.HashMap;

public class HuffmanCompressor {

    public final HuffmanTree tree;
    public final HashMap<Character, HuffmanCode> code_book;

    // TODO: add Attributes

    /*
    * Constructor of the class.
    *
    * Given the tree, it should generate and store the corresponding code book for later usage.
    * */
    public HuffmanCompressor(HuffmanTree tree){

        this.tree = tree;
        this.code_book = tree.get_code_book();
        // TODO: Your logic here
    }

    /*
    * This method computes and prints various statistics of the code book.
    * In particular, it should print:
    *   - the current size of the code book (number of keys or unique characters),
    *   - the length of the shortest code
    *   - the length of the longest codes
    *   - average all code lengths
    * */
    public void print_codebook_stats(){
        int size = code_book.size();
        int shortest = Integer.MAX_VALUE;
        int longest = 0;
        long total_length = 0;
        long weighted_bits = 0;
        long total_chars = 0;

        //for every code in book keep smallest length seen keep largest length seen.
        //add plain total
        for (HuffmanCode code : code_book.values()) {
            shortest = Math.min(shortest, code.length);
            longest = Math.max(longest, code.length);
            total_length += code.length;
            weighted_bits += (long) code.length * code.frequency;

            total_chars += code.frequency;
        }
        double average = size == 0 ? 0 : (double) total_length / size;

        double weighted = total_chars == 0 ? 0 : (double) weighted_bits / total_chars;

        System.out.println("Code book statistics");
        System.out.println("Size (unique characters): " + size);
        System.out.println("Shirtest code length: "+ (size==0?0 : shortest) + "bits" );
        System.out.println("Longest code length: "+ longest + " bits");
        System.out.printf("Average code length: %.3f bits%n", average);
        System.out.printf("Average bits per character(weighted by frequency): %.3f bits (vs 8 uncompressed)%n", weighted);


        }
        // TODO: Your logic here


    /*
    * This is the actual compression algorithm.
    * Internally, this function needs to use a BinaryWriter to create the output string
    * a few bits at a time. The function needs to scan the input string, and use the code
    * book to find and output the codes associated to every character from the input.
    *
    * Note that BinaryWriter already provides a custom toString() method that creates a
    * String using only the portion of the buffer that has been written.
    *
    * Input:
    *   - the raw string to compress
    *
    * Output:
    *   - a String with the compressed data.
    *
     * */
    public String compress(String raw_data){
        // TODO: your compression logic here ...
        BinaryWriter output = new BinaryWriter();

        for(int i= 0; i < raw_data.length(); i++){

            char c = raw_data.charAt(i);
            HuffmanCode code = code_book.get(c); //hashmap lookip
            output.write(code.value, code.length);
        }


        return output.toString();
    }

    /*
    * This method is the expansion algorithm.
    * It uses the internal HuffmanTree to decode the input string a few bits at a time.
    * Internally, this function needs to use a BinaryReader object to read the input data
    * bit by bit. Each bit is used to follow paths in the Huffman tree until leaves are
    * reached, and when that happens, the character at the leaf is added to the final output,
    * and the processes continues by going back to the root.
    *
    * To keep things simple, the number of characters to extract from the input buffer is
    * given as a known parameter.
    *
    * IMPORTANT: This method should avoid quadratic concatenation of strings by using
    *            the proper methods and classes (e.g., StringBuilder).
    *
    * Inputs
    *   - the compressed String (also produced by this class)
    *   - The size (or length) of the original String
    *
    * Output
    *   - a String with the expanded data. Should be identical to the input of compress.
    * */
    public String decompress(String compressed, int size){
        BinaryReader input = new BinaryReader(compressed.toCharArray());


        StringBuilder output = new StringBuilder(size);


        HuffmanTreeNode root = tree.root;

        if (root == null){
            return "";
        }

        if(root.isLeaf()){
            for (int i = 0; i < size; i++){
                output.append(root.character);
            }
            return output.toString();
        }

        while(output.length() < size){
            HuffmanTreeNode node = root;
            while(!node.isLeaf()) {

                boolean bit = input.readBit();
                node = bit ? node.getRight() : node.getLeft();
            }
            output.append(node.character);


            }
        return output.toString();
    }
}
