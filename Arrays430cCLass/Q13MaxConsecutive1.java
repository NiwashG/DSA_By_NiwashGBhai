package Arrays430cCLass;

public class Q13MaxConsecutive1 {
    public static int Q13MaxConsecutive1(int [] a){
        int fcount=0;
        int tempcount=0;
        for(int i=0;i<a.length;i++){
            if(a[i]==1){
                tempcount++;
            }else{
                if(tempcount>fcount){
                    fcount=tempcount;
                }
            tempcount=0;    
            }
        }
        if(tempcount>fcount)
            fcount=tempcount;
        return fcount;
    }
    public static void main(String[] args) {
        int [] arr={1,1,1,1,1,6 ,1, 1, 1 ,1,1,7 ,7, 1, 1, 1, 11,1,1};
       int r= Q13MaxConsecutive1(arr);
       System.out.println("Total ones present in arrays :   "+r);

    }
}
