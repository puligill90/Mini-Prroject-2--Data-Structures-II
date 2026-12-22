package ds2;

/*
 *  CREATED BY: Kenny Mauricio Davila Castellanos
 *       FOR : DATA STRUCTURES II
 *    DO NOT REDISTRIBUTE!
 *    DO NOT MODIFY!!!
 */
public class BinaryReader {
    // Attributes
    private char[] buffer;
    private int bit_pos;
    // This one is just a cache of bit-wise mask
    private int[] masks;

    /*
    * Creates a binary reader from a char[] buffer.
    *
    * Hint: Given a string, you can use one method of the class to get its char[]
    * */
    public BinaryReader(char[] buffer){
        this.buffer = buffer;
        this.bit_pos = 0;
        // masks for all bits on
        // ................... 0, 1, 2, 3, 4,   5,  6,  7,  8
        this.masks = new int[]{0, 1, 3, 7, 15, 31, 63, 127, 255};
    }

    /*
    * Reads the next r bits from the buffer. Returns them as a single integer value, where
    * the read bits will be stored in the r least significant bits of the integer value.
    * */
    public int readInt(int r){
        if (r < 0 || r > 31){
            throw new IllegalArgumentException("The value of r must be between 0 to 31 bits");
        }
        if (r == 0){
            // nothing to do....
            return 0;
        }

        int current_byte = this.bit_pos / 8;
        int bit_start = this.bit_pos - current_byte * 8;

        if ((this.bit_pos + r - 1) / 8 >= this.buffer.length){
            throw new RuntimeException("Cannot read r bits, this would go over the size of the buffer");
        }

        //update before modifying r
        this.bit_pos += r;

        int read_value = 0;
        while (r > 0){
            char current_data = buffer[current_byte];
            int used_bits = Math.min(8 - bit_start, r);
            int right_reminder = 8 - bit_start - used_bits;
            if (bit_start > 0){
                // not using the full byte, the reading does not start from the most significant bit
                // remove the so many most significant bits that are not part of current value ...
                current_data &= (char)this.masks[8 - bit_start];
            }
            if (right_reminder > 0){
                // not using the full byte, the reading does not cover all the least significant bits
                // remove the so many least significant bits that are not part of current value ...
                current_data >>= right_reminder;
            }

            // shift the value
            // first byte, this will not do anything,
            // for other bytes, it will safely preserve previous data extracted and add current bits
            //  on the least significant digits side ...
            read_value <<= used_bits;
            // add data ..
            read_value |= current_data;

            // consider how many bits were read already
            r -= used_bits;
            // next byte needs to be read from the beginning
            bit_start = 0;
            // move to next byte
            current_byte += 1;
        }

        return read_value;
    }

    /*
     * Reads the next bit from the buffer. Returns it as a single boolean value.
     * */
    public boolean readBit(){
        return this.readInt(1) == 1;
    }
}
