package Arrays430cCLass;

public class Q14NumCount {
    public static int Q14NumCount(int []p,int k){
        int fcount=0;
        int tcount=0;
        for(int i:p){
            if(i==k){
                tcount++;
            }else{
                if(fcount<tcount){
                    fcount=tcount;
                }
            tcount=0;    
            }
        }
        if(tcount>fcount){
            fcount=tcount;
        }
        return fcount;
    }
    public static void main(String[] args) {
        int arr[]={6 ,1, 1, 1, 7, 7, 1 ,7 ,1 ,1};
        int l=7;
        int res=Q14NumCount(arr,l);
        System.out.println("Total Number of "+l+" is :  "+res);

    }
}
