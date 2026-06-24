public class rotatearr{
    public static void main(String[] args){

        int arr [] = {1,2,3,4,5,6,7,8};

        

       int rotation = 18;
     rotation = rotation%arr.length ;
       

        while(rotation>0){
            int New []  = new int[arr.length];
            int temp  = arr[arr.length-1];
            New[0] = temp;
            
            int j = 0;
       

        for( int i = 0 ; i<arr.length-1 ; i ++){
            
            New[j+1] = arr[i];
            j++;

          

        }

        for(int i = 0 ; i<arr.length ; i++){
            arr[i] = New[i];
        }
        rotation--;
        }



        for(int i = 0 ; i<arr.length ; i++){
            System.out.print(arr[i]);
        }
    }
}