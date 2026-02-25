package Arrays430cCLass;

public class Q47FrequencyOfElements {
    public static void Q47FrequencyOfElements(int a[]){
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
            System.out.println(a[i]+" is : "+count+" times ");
        }
        
    }
    public static void main(String[] args) {
        int []a={12,1,3,1,12,13,14,15,13,12};
        Q47FrequencyOfElements(a);

    }
}
