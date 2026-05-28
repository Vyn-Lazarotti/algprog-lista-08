import java.util.*;

public class exercicio4{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um número: ");
        int n = sc.nextInt();
        if (n > 0){
            System.out.println("P");
        } else {
            System.out.println("N");
        }
        sc.close();
    }
}