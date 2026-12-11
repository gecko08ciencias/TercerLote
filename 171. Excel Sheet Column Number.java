
//171. Excel Sheet Column Number
  class Solution {
    public int titleToNumber(String columnTitle) {
        
        int total = 0;
        for(int i = 0; i < columnTitle.length(); i++ ){
        char letra = columnTitle.charAt(i);
        int valor = letra - 'A' + 1;
        total = 26*total + valor;


        }
        return total;
    }
}
