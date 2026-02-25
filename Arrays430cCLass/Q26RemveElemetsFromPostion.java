package Arrays430cCLass;
public class Q26RemveElemetsFromPostion {
    public static void Q26RemveElemetsFromPostion1(int arr[],int k){
            for(int i=k;i<arr.length-1;i++){
                arr[i]=arr[i+1];
            }
            arr[arr.length-1]=0;
            
          
    }
    public static void main(String[] args) {
       int array[]={10 ,20 ,30 ,40 ,50 ,60 ,70};
       int k=2;
       Q26RemveElemetsFromPostion1(array,k);
       for(int x:array){
            System.out.print(x+" ");
        } 
    }
}
