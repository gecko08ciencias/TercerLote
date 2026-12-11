//205. Isomorphic Strings
class Solution {
    public boolean isIsomorphic(String s, String t) {
     for(int i = 0; i < s.length(); i++){
       
        int posicionS = s.indexOf (s.charAt(i));
        int posicionT =  t.indexOf(t.charAt(i));  
         if( posicionS != posicionT ){
            return false;
         }
     }   
     return true;
    }
}
