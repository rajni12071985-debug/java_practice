public class practice{
    public static void main(String[] args){

        int Firstmax = Integer.MIN_VALUE;
        int Secondmax = Integer.MAX_VALUE;
        int Thirdmax = Integer.MAX_VALUE;

        int arr[] = {2,5,6,3,8};
        for( int i = 0 ; i<arr.length ; i++){

            if(arr[i] > Firstmax){
                 Thirdmax = Secondmax;
                Secondmax = Firstmax ;
               
                Firstmax = arr[i];

            }
        }
     System.out.println(Firstmax);
    System.out.println(Secondmax);
     System.out.println(Thirdmax);


    }
}