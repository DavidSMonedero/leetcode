package easy.reverse_bits;

public class Solution {

    public static int reverseBits(int n) {
        int resultado = 0;

        for (int i = 0; i < 32; i++) {
            int bit = n & 1;
            resultado <<= 1;
            resultado |= bit;
            n >>= 1;
        }
        return resultado;
    }
}