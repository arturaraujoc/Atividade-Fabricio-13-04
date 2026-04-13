import java.util.Scanner;

public class Atividade01 {
    public static void main(String[] args) throws Exception {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Qual o consumo total de hoje?: ");
        double litros = entrada.nextDouble();
        System.out.print("Informe a quantidade de moradores: ");
        int moradores = entrada.nextInt();

        double consumoMedio = (double) litros/moradores;

        if (consumoMedio > 110) { 
            System.out.println("Consumo elevado: Reduza o tempo de banho");
        } else {
            System.out.println("Parabéns: Consumo consciente");
        }
    }
}
