import java.util.*;
public class perfect {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int n= sc.nextInt();
        int org=n;
        int dig;
        int count=0;

        while(n>0){
            dig=n%10;
            count+=dig;
            n=n/10;
        }
        if(org==count){
            System.out.println("Perfect number");
        } else {
            System.out.println("NOt perfect");
        }
    }
}
