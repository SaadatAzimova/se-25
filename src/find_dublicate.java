import java.util.Scanner;
public class find_dublicate
{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        if(a>100){
            return;
        }

        int sum=0;
        for (int i = 1; i <= a; i++) {
            sum += i;
        }
        int sumFinal=0;
        if(sum<1000){
            int x=1000-sum;
            sumFinal=sum+x;
            System.out.println(sum + " + " + x + "=" + sumFinal);
        }
        if(1000<sum){
            int x=sum-1000;
            sumFinal=sum-x;
            System.out.println(sum + " - " + x +"="+ sumFinal);

        }


    }
}
