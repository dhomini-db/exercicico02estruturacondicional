import java.util.Scanner;
public class Main{
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);

        int n1,n2;

        System.out.print("digite um numero:");
        n1 = sc.nextInt();

        System.out.print("digite um numero:");
        n2 = sc.nextInt();

        if (n1 % 2==0){
            System.out.printf("%d é par%n%d é par",n1,n2);
        }
        else {
            System.out.printf("%d é impar%n%d é impar",n1,n2);
        }




























        sc.close();
    }
}