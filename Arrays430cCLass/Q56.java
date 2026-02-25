package Arrays430cCLass;

public class Q56 {
   public static void FinfFrquency(int a[]){
        int n=a.length;
        int max=a[0];
        int min=a[0];
        for(int i:a){
            if(i>max){
                max=i;
            }
            else if(i<min){
                min=i;
            }
        }
        int uniqueElement = 0;
        int frq[]=new int[max-min+1];
        for(int i=0;i<a.length;i++){
            if (frq[a[i]-min]==0)
                uniqueElement++;
            frq[a[i]-min]++;
        }

        int [] res = new int[uniqueElement];
        int index = 0;
        for (int i = 0; i<frq.length; i++){
            if (frq[i] != 0){
                res[index++] = i+min;
            }
        }

        for (int i : res){
            System.out.print(i+"  ");
        }

 
       
    }
    public static void main(String[] args) {
        // int a[]={12,12,1,2,13,12,12,13,1,1,113};
        int a[]={12,13,13,14,16,16,1};
        System.out.println("======================================");
        FinfFrquency(a);
       

    }
}
