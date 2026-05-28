import java.util.*;

public class exercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um número: ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++){
            System.out.println(i);
        } while(n > 0);
        sc.close();
    }
}