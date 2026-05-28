import java.util.*;

public class exercicio6{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Conversor de fuso horário");
        double horario;
        System.out.println("Quantas vezes deseja converter?");
        int n = sc.nextInt();
        for(int i = 0; i < n; i++) {
            System.out.println("Digite A para converter para menos 12 horas e P para mais 12 horas: ");
            String letra = sc.nextLine();
            if(letra.equalsIgnoreCase("A"));{
                System.out.println("Informe o horário (0.00 - 23.59): ");
                horario = sc.nextDouble();
                if (horario <= 23.59 && horario >= 0.0){
                    double am = horario - 12;
                    System.out.println(am);
                } else {
                    System.out.println("Horário inválido");
                }
            } else if(letra.equalsIgnoreCase("P")){
                System.out.println("Informe o horário (0.00 - 23.59): ");
                horario = sc.nextDouble();
                if (horario <= 23.59 && horario >= 0.0) {
                    double pm = horario + 12;
                    System.out.println(pm);
                } else {
                    System.out.println("Horário inválido");
                }
            } else {
                System.out.println("Valor inválido");
            }
        } while(n != 0);
        sc.close();
    }
}