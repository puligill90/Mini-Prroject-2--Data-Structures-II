package ds2;

/*
 *  CREATED BY: Kenny Mauricio Davila Castellanos
 *       FOR : DATA STRUCTURES II
 *    DO NOT REDISTRIBUTE!
 *    DO NOT MODIFY!!!
 */
public class HuffmanCode {
    /*
    * Attributes of the class. All final, once set, they cannot be modified.
    * */
    public final char character;
    public final int frequency;
    public final int value;
    public final int length;

    /*
    * Constructor of the class
    * */
    public HuffmanCode(char character, int frequency, int value, int length){
        this.character = character;
        this.frequency = frequency;
        this.value = value;
        this.length = length;
    }

    /*
    * Creates a string representation of the code.
    * This representation lets you see the bit-level code using strings
    * */
    public String toString(){
        StringBuilder bits = new StringBuilder();
        for (int i = 0; i < this.length; i++){
            int current_bit = (this.value >> (this.length - i - 1)) & 1;
            bits.append(current_bit == 1 ? "1" : "0");
        }

        return "<Code: Char=" + this.character + " (" + (int)this.character + "), Freq.=" + this.frequency +
                ", Code=" + bits.toString() + " (bits=" + this.length + ", Raw=" + this.value + ")>";
    }
}
