import java.util.Scanner;

public class eo {
        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        if(a>=0){
            if(a==0){
                System.out.println("number is zero");
            } else{
            if(a%2==0){
                System.out.println("even and positve ");
        } else{
            System.out.println("Odd and positive");
        }
    }
    } else{
        if(a%2==0){
            System.out.println("negatrive and even");
        } else{
            System.out.println("negative and odd");
        }
    }


    }

}
