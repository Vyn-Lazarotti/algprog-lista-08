import java.util.*;

public class exercicio5{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o valor de um produto: ");
        double valorProduto = sc.nextDouble();
        double taxaImposto = valorProduto * 0.2;
        double somaImposto = valorProduto + taxaImposto;
        System.out.println("Valor final: R$" + somaImposto);
        sc.close();
    }
}