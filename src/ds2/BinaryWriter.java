package ds2;

/*
 *  CREATED BY: Kenny Mauricio Davila Castellanos
 *       FOR : DATA STRUCTURES II
 *    DO NOT REDISTRIBUTE!
 *    DO NOT MODIFY!!!
 */
public class BinaryWriter {
    // Attributes
    private char[] buffer;
    private int bit_pos;

    /*
    * Creates a new Binary Writer, with a small, resizable buffer
    * */
    public BinaryWriter(){
        this.buffer = new char[10];
    }

    /*
    * Resizes the internal buffer. This function is called every time the
    * capacity of the buffer is reached.
    * */
    private void resize(int new_size){
        // create new array
        char[] tempo_array = new char[new_size];
        // copy data ....
        for (int i = 0; i < Math.min(new_size, buffer.length); i++){
            tempo_array[i] = buffer[i];
        }
        // replace old buffer ...
        this.buffer = tempo_array;
    }

    /*
     * Writes the next bit to the buffer.
     * If buffer is full, it will be resized automatically.
     * */
    public void write(boolean b){
        // compute byte to use
        int current_byte = this.bit_pos / 8;
        // is this over the capacity of the buffer? expand!
        if (current_byte >= this.buffer.length){
            // make buffer bigger
            this.resize(this.buffer.length * 2);
        }
        //writing from most significant to the least significant bit
        //compute displacement from least significant bit ... to next bit to use
        int offset = (current_byte + 1) * 8 - this.bit_pos - 1;

        char val = (char)((b ? 1 : 0) << offset);
        buffer[current_byte] |= val;
        this.bit_pos += 1;
    }

    /*
     * Writes the next r bits to the buffer. The input int value is used to store
     * these bits, but only the r least significant bits will be considered.
     * If buffer is full, it will be resized automatically.
     * */
    public void write(int value, int r){
        if (r < 0 || r > 31){
            throw new IllegalArgumentException("the value of r must be between 0 to 31 bits");
        }
        if (r == 0){
            // nothing to do....
            return;
        }

        // whatever the value, only the last r bits should be written
        // to prevent issues, make sure that other bits after the r least significant are 0
        int unused = 31 - r;
        // ( [all useful bits] +[unused as 0's] = 32 bits
        value <<= unused;
        // ( [unused as 0's] + [all useful bits] = 32 bits
        value >>= unused;

        // check position and if the buffer should be made larger ...
        int start_byte = this.bit_pos / 8;
        if ((this.bit_pos + r) / 8 >= this.buffer.length){
            // make buffer bigger
            this.resize(this.buffer.length * 2);
        }

        int end_byte = (this.bit_pos + r - 1) / 8;
        // start writing in chunks (up to 8 bits)
        // from the last byte ... to the first byte
        int current_byte = end_byte;

        int shift = (end_byte + 1) * 8 - (this.bit_pos + r);
        while (current_byte >= start_byte){
            // for last byte, apply shift, for other bytes shift will be 0
            // the value is masked with 255 to only keep the last full byte, and it is converted to char
            char to_write = (char)((value << shift) & 255);
            // store
            this.buffer[current_byte] |= to_write;

            // the last so many bits of value were used, discard them now ...
            if (shift > 0) {
                // for the last byte
                value >>= (8 - shift);
                shift = 0;
            } else {
                // for other bytes ...
                value >>= 8;
            }

            // move to previous output byte
            current_byte -= 1;
        }

        this.bit_pos += r;
    }

    /*
    * Returns a string representation of the content of buffer so far.
    * This considers that only the first so many bytes of the buffer are actually in use.
    * */
    public String toString(){
        int current_byte = (int)Math.ceil(this.bit_pos / 8.0);

        return new String(this.buffer).substring(0, current_byte);
    }
}
