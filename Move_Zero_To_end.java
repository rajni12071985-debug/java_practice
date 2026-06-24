public class Move_Zero_To_end{
    public static void main(String[] args){

        int arr [] = {1,0,0,3,4,0,6,7,0,9};

        int New[] = new int[arr.length];
        int j = 0 ;

        for(int i = 0 ; i<arr.length ; i++){
            if(arr[i] !=0){
                New[j] = arr[i];
                  j++;
            }
          
        }

        for(int i = 0 ; i <arr.length ; i ++){
            System.out.print(New[i] +" ");
        }

        
    }
}