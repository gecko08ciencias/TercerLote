//190. Reverse Bits
class Solution {
    public int reverseBits(int n) {
      int resultado = 0;
      for(int i = 0; i < 32; i ++){
        int bit = n & 1;
        resultado = resultado * 2 + bit;
       n = n >>> 1;
      }  
      return resultado;
    }
}
