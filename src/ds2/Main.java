package ds2;

import java.io.File;
import java.util.Scanner;

/*
 *  CREATED BY: Kenny Mauricio Davila Castellanos
 *       FOR : DATA STRUCTURES II
 *   DO NOT REDISTRIBUTE!
 *
 *  MODIFIED BY: [YOUR NAME HERE!]
 * */

public class Main {
    /*
    * This function is just a tutorial for the BinaryWriter and BinaryReader classes
    * Use, modify or delete this function as needed
    * */
    public static void writer_reader_tutorial(){
        BinaryWriter writer = new BinaryWriter();

        // writes from the most significant bit to the least ...
        // This block will write 3 "A" to the output
        // The binary code for A is  01000001 (left is most significant, right is least significant)
        for (int i = 0; i < 3; i++) {
            writer.write(false); // 128
            writer.write(true); // 64
            writer.write(false); // 32
            writer.write(false); // 16
            writer.write(false); // 8
            writer.write(false); // 4
            writer.write(false); // 2
            writer.write(true); // 1
        }

        // Writing other characters, using 1-3 bytes
        writer.write((int)'B', 16);
        writer.write((int)'C', 24);
        writer.write((int)'D', 16);
        writer.write((int)'E', 8);
        writer.write((int)'F', 16);

        // Write another "A", but this time using a run-length type of encoding
        writer.write(0, 1);
        writer.write(1, 1);
        writer.write(0, 5);
        writer.write(1, 1);

        // A single C in binary is 01000011
        // Therfore, the string CCCC is
        // 01000011010000110100001101000011
        // Which has 32 bits in total, arbitrarily split in chunks of 5 bits each except
        // For the last one that has 2 bits only
        // 01000 | 01101 |  00001 | 10100  | 00110 | 10000 |   11
        // Which are the integer values
        // 01000=5,01101=13,00001=1,10100=20,00110=6,10000=16, 11=3
        // Write them ...
        writer.write(8, 5);
        writer.write(13, 5);
        writer.write(1, 5);
        writer.write(20, 5);
        writer.write(6, 5);
        writer.write(16, 5);
        writer.write(3, 2);

        // Print the raw buffer, this output should not make much sense
        System.out.println("-> Begin Tutorial Outputs");
        System.out.println(writer.toString());

        // create a reader
        BinaryReader reader = new BinaryReader(writer.toString().toCharArray());
        // Read the first 3 A's that were written bit by bit
        // but notice that we read them 8 bits at once ...
        System.out.println((char)reader.readInt(8));
        System.out.println((char)reader.readInt(8));
        System.out.println((char)reader.readInt(8));
        // Read the 5 characters that were written using 1-3 bytes each
        System.out.println((char)reader.readInt(16));
        System.out.println((char)reader.readInt(24));
        System.out.println((char)reader.readInt(16));
        System.out.println((char)reader.readInt(8));
        System.out.println((char)reader.readInt(16));

        // Read the A that was written using 4 operations (run-length style)
        System.out.println(reader.readInt(8));

        // Read the last numbers
        System.out.println(reader.readInt(5)); // 01000=5
        System.out.println(reader.readInt(5)); // 01101=13
        System.out.println(reader.readInt(5)); // 00001=1
        System.out.println(reader.readInt(5)); // 10100=20
        System.out.println(reader.readInt(5)); // 00110=6
        System.out.println(reader.readInt(5)); // 10000=16
        System.out.println(reader.readInt(2)); // 11=3
        System.out.println("-> End Tutorial Outputs\n\n\n");
    }

    /*
    * Function to load text file content as a single long string
    * */
    public static String load_file_as_one_long_string(String filename){
        File in_file = new File(filename);
        StringBuilder result = new StringBuilder();
        try {
            Scanner reader = new Scanner(in_file);

            while (reader.hasNextLine()) {
                String text_line = reader.nextLine();
                result.append(text_line).append("\n");
            }
            reader.close();
        } catch (Exception e) {
            System.out.println("Invalid file name");
        }

        return result.toString();
    }

    public static void main(String[] args) {
        // TODO: 0) This is an example
        //          you can remove this line and the example once you understand how these classes work
        //writer_reader_tutorial();

        String[] filenames = {"compress_me_1.txt", "compress_me_2.txt", "compress_me_3.txt", "compress_me_4.txt", "compress_me_5.txt", "compress_me_6.txt"};

        StringBuilder summary = new StringBuilder();
        summary.append("File\tOriginal\tCompressed\tRatio\tSaved\tUnique\tTime(ms)\tResult\n");
        //header row

        for (String filename : filenames) {
            System.out.println("=======" + filename + "======");


            String raw_data = load_file_as_one_long_string(filename);

            //build the huffman tree
            HuffmanTree tree = HuffmanTree.build_from_string(raw_data);
            //print the huffman tree
            System.out.println("Huffman Tree:");
            tree.print();
            System.out.println();

            //create a compressor using the tree
            HuffmanCompressor compressor = new HuffmanCompressor(tree);

            //print code book statistics
            compressor.print_codebook_stats();

            System.out.println();

            //use the compressor to compress long string read
            long start = System.nanoTime();
            String compressed = compressor.compress(raw_data);
            long mid = System.nanoTime();

            //expand
            String expanded = compressor.decompress(compressed, raw_data.length());

            long end = System.nanoTime();

            //print some general statistics
            double ratio = (double) compressed.length() / raw_data.length();


            // TODO: 1) Load the file as a single long string (Given to you)// A bit long to print it, but you can un-comment this to see it
            // System.out.println(raw_data);

            // TODO: 2) build the Huffman Tree
            // TODO: 3) Print the Huffman Tree
            // TODO: 4) Create a compressor using the tree. This in turn will generate the code book from the Tree
            // TODO: 5) Print code book statistics
            // TODO: 6) Use the compressor to compress the long string read from the file
            // TODO: 7) Use the compressor to expand the compressed string

            // TODO: 8) Print some general statistics
            System.out.println("Original Data Size: " + raw_data.length());
            System.out.println("Compressed Data Size: " + compressed.length());
            System.out.printf("Compression Ratio: %.4f (%.2f%% smaller)%n", ratio, (1 - ratio) * 100);
            System.out.printf("Compression time: %.3f ms | Decompression time: %.3f ms%n",
                    (mid - start) / 1_000_000.0, (end - mid) / 1_000_000.0);


            int max_length_print = Math.min(500, Math.min(raw_data.length(), compressed.length()));
            System.out.println("First " + max_length_print + " characters of each string");
            System.out.println("\n\nOriginal: ");
            System.out.println(raw_data.substring(0, max_length_print));
            System.out.println("\n\nCompressed: ");
            System.out.println(compressed.substring(0, max_length_print));
            System.out.println("\n\nExpanded: ");
            System.out.println(expanded.substring(0, max_length_print));
            boolean success = expanded.equals(raw_data);
            if (success){
                System.out.println("\n\nCompression - Decompression is a Success");
            } else {
                System.out.println("\n\nCompression - Decompression is a Failure");

            }
            System.out.println("\n");

            summary.append(String.format("%s\t%d\t%d\t%.4f\t%.2f%%\t%d\t%.3f\t%s%n",
                    filename, raw_data.length(), compressed.length(), ratio, (1 - ratio) * 100,
                    tree.frequencies.size(), (end - start) / 1_000_000.0, success ? "Success" : "Failure"));
        }
        System.out.println("++++++SUMMARY++++++");
        System.out.print(summary);
        }
    }

