package Arrays430cCLass;

public class MaxFrequence {
    public static int MaxFrequence(int []a){
        int max=a[0];
        int min=a[0];
        for(int n:a){
            if(n>max){
                max=n;
            }else if(n<min){
                min=n;
            }
        }
        int freq[]=new int[max-min+1];
        for(int i=0;i<a.length;i++){
            freq[a[i]-min]++;
        }
        int maxFreu=freq[0];
        for(int i:freq){
            if(i>maxFreu){
                maxFreu=i;
            }
        }
        return maxFreu;
    }
    public static void main(String[] args) {
          int []a={12,1,3,1,12,13,14,15,13,12};
          int p=MaxFrequence(a);
          System.out.println("hjgdhgfyus     "+p);
    }
}
