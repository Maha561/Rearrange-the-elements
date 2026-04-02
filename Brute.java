
public class Brute {
    public static void main(String[] args) {

        int[] arr =  {3,1,-2,-5,2,-4};

        int[]  pos = new int[3];

        int[]   neg  = new int[3];

        int p = 0;
        int n =0;


        for(int i = 0; i<arr.length;i++){

            if(arr[i]>=0){

                pos[p] = arr[i];
                p++;


            }
            else{

                neg[n]=arr[i];
                n++;
            }
        }

        for(int i = 0; i<3;i++){

            arr[i*2]=  pos[i];
            arr[i*2+1] = neg[i];
        }

        for(int i = 0 ; i<arr.length;i++){

            System.out.println(arr[i]);
        }


    }
}