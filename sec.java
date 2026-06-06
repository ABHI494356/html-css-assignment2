public class sec{
    public static void main(String[] args) {
        int n=2;
        int sl=0;
        for(int i=1;i<=2;i++){
            sl=n%10;
            n=n/10;
        }
        System.out.println(sl);
    }
}