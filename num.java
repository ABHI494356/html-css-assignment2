import java.util.*;
public class num{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
            int fi=-1;
            int li=-1;
        for(int i=0;i<n;i++){
            if(arr[i]%2==0){
                fi=i;
                li=fi;
            }
        }
    }
}