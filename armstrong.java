import java.util.*;
public class armstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x=sc.nextInt();
        int org = x;
        int num;
        int count=0;
        while(x>0){
            num=x%10;
            count=count+(num*num*num);
            x=x/10;
        }
        if(count==org){
            System.out.println("Armstrong");
        } else {
            System.out.println("Not palindrome");
        }
    }
}