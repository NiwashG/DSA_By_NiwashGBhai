package Arrays430cCLass;

public class RemoveDuplicate {
    public static int [] RemoveDuplicate(int a[]){
        int n=a.length;
        for(int i=0;i<n;i++){
            int count=1;
            for(int j=i+1;j<n;j++){
                if(a[i]==a[j]){
                    count++;
                    a[j]=a[n-1];
                    n--;
                    j--;
                }
            }

        }
        int b[]=new int[n];
        for(int i=0;i<n;i++){
            b[i]=a[i];
        }
        return b;
       
    }

    public static void main(String[] args) {
        int a[]={12,12,13,14,13,14,15,15,1,1,12,2,2};
        a=RemoveDuplicate(a);
        for(int i:a){
            System.out.print(i+"  ");
        }

    }
}
