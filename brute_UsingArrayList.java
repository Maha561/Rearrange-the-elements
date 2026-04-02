

import java.util.ArrayList;

public class brute_UsingArrayList {

     public static void main(String[] args) {

        int[] arr = {3, 1, -2, -5, 2, -4};

        ArrayList<Integer> pos = new ArrayList<>();

        ArrayList<Integer>  neg = new ArrayList<>();

        // Separate positives and negatives

        for(int i = 0 ; i<arr.length;i++){

            if(arr[i]>=0){

                pos.add(arr[i]);
            }
            else{

                neg.add(arr[i]);

            }
        }

        // Merge alternately back into arr

        for(int i = 0;i<pos.size();i++){

            arr[i*2] = pos.get(i);

            arr[i*2+1]=neg.get(i);
        }

        //printing the result
        for(int i =0;i<arr.length;i++){

            System.out.println(arr[i] + " ");
        }
    }
    
    
    

}
