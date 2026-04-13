import java.util.Scanner;

public class Atividade02 {
    public static void main(String[] args) throws Exception {
        
        Scanner entrada = new Scanner(System.in);

        System.out.println("=======================");
        System.out.println("Bilheteria Automatizada");
        System.out.println("=======================\n");

        System.out.print("Qual sua idade?: ");
        int idade = entrada.nextInt();

        double valorBase = 40;

        if (idade < 12) {
            System.out.println("Você tem direito a pegar apenas 25% do valor base!");
            double valor = (double) valorBase/4;
            System.out.println("Total a pagar: " + valor);
        } else if (idade >= 60) {
            System.out.println("Você tem direito a pegar apenas 50% do valor base!");
            double valor = (double) valorBase/2;
            System.out.println("Total a pagar: " + valor);
        } else {
            System.out.println("Valor Integral!");
            System.out.println("Total a pagar: " + valorBase);
        }
    }
}
