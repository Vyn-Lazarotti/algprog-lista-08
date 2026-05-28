import java.util.*;

public class exercicio2 {
    public static void main (String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um número: ");
        int n = sc.nextInt();
        for(int i = 0; i <= n; i++){
            System.out.println(n, i, n+i);
        } while (n >= 1);
        sc.close();
    }
}
