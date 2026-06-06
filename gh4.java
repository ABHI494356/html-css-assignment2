import java.util.*;
public class gh4{
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            long n=sc.nextInt();
            long ld=0;
            long k=sc.nextInt();
            for(int i=0;i<k;i++){
                ld=n%10;
                n=n/10;
            }
            k=ld;
            if(k==0){
                System.out.println(0);
            } else {
                System.out.println(k);
            }
            }

}