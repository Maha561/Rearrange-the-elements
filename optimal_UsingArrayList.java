

// User function Template for Java

class Solution {
    ArrayList<Integer> arranged(ArrayList<Integer> arr) {
       
        ArrayList<Integer> result = new ArrayList<Integer>();
        
        for(int i =0;i<arr.size();i++){
            
            result.add(0);
        }
        
        int posIndex = 0; // even index
        int negIndex = 1; // odd index
        
        for(int i =0;i<arr.size();i++){
            
            if(arr.get(i)>=0){
                
              
                //.set(index, value) works ONLY if that index 
                //already exists
                
                result.set(posIndex , arr.get(i));
                
                posIndex += 2;
                
                
            }
            
            else{
                
                result.set(negIndex , arr.get(i));
                
                negIndex += 2;
                
                
            }
            
            
        }
        
        return result;
       
       
        
    }
}
