package Arrays430cCLass;

public class Q7ProductExcept {
    public static int [] ProQ7Exceptself(int p[]){ 
        int pro=1;
        int count=0;
        for(int i:p){
            if(i!=0){
                pro*=i;
            }else{
                count++;
            }
        }
        if(count>1){
           return new int[p.length];
        }
        for(int i=0;i<p.length;i++){
            if(count==0){
                p[i]=pro/p[i];
            }
            else{
                if(p[i]!=0){
                    p[i]=0;
                }
                else{
                    p[i]=pro;
                }
            }
        }
        return p;
       
    }
    public static void main(String[] args) {
        int  s[]={1,2,1,2};
        // int  s[]={1,0,2,1,0,2};
        System.out.println("\nprint the elemets of String Arrays is:");
        for(int x:s){
            System.out.print(x+" ");
        }
        System.out.println("\n");
        System.out.println("\nResultant Arrays is : ");
        int []l=ProQ7Exceptself(s);
        for(int x:l){
            System.out.print(x+" ");
        }
    }
}
