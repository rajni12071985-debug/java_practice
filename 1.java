public class 1{
    public static void main(String[] args){

        int Firstmax = Integer.MIN_VALUE;
        int Secondmax = Integer.MAX_VALUE;

        int arr[] = {2,5,6,3,8};
        for( int i = 0 ; i<arr.length ; i++){

            if(arr[i] > Firstmax){
                Secondmax = Firstmax ;
                Firstmax = arr[i];
            }
        }
     System.out.print(Firstmax);
    System.out.print(Secondmax);


    }
}
