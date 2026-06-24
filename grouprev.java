public class grouprev{
public static void main(String[] args){

int arr [] = { 1,2,3,4,5,6,7,8};

int start = 0 ; 
int end = start+2;
int New[] = new int[arr.length];
int j = 0 ;
while(start<arr.length){

    end = start +2;

    if(end>=arr.length){
        end = arr.length-1;
    }
    
for(int i = end ; i>=start ; i-- ){
    New[j] = arr[i];
     j++;
    }
    start = start +3;
   

  
}

for(int i = 0 ; i<arr.length ; i ++){
    System.out.print(New[i] + " ");
}


    }
}