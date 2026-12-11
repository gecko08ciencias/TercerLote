//169. Majority Element
class Solution {
    public int majorityElement(int[] nums) {
     
int contador = 0;
int mayor = 0;
     for(int i = 0; i < nums.length; i++){
        
     if( contador == 0){
                mayor = nums[i];
            }
            if (mayor == nums[i]){

                contador++;
                
            }else{
                contador--;
            }
            

        
        
     }

     return mayor;

    }
}
