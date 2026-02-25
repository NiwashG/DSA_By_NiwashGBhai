package Arrays430cCLass;

public class Q19TwoArraysPalindromic {
    public static boolean isTwoArraysPalindromic(int arr[],int []arr1){
        int c[]=reverse(arr);
        for(int i=0,k=0;i<c.length;i++,k++){
                if(c[i]!=arr1[k]){
                    return false;
                }
        }
        return true;
       
    }
    public static int [] reverse(int arr[]){
         int i=0;
        int j=arr.length-1;
        while (i<j) {
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
        i++;
        j--;    
        }
        return arr;
    }
    public static void main(String[] args) {
        int a[]={10 ,20 ,30 ,40 ,80 ,70 ,25};
        int b[]={25 ,70 ,80 ,40 ,30 ,20 ,10};
        if(isTwoArraysPalindromic(a,b)){
            System.out.println("Yes,Both two arrays are Palindromic");
        }
        else{
            System.out.println("No,Both two arrays are not  Palindromic ");
        }
       
    }
}
