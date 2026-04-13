import java.util.Scanner;

public class Atividade03 {
    public static void main(String[] args) throws Exception {
        
        Scanner entrada = new Scanner(System.in);

        int pecasReprovadas = 0;
        int pecasAprovadas = 0;

        for(int peca = 1; peca <=15; peca++){
            System.out.print("Informe a nota da peça " + peca + " (0-100): ");
            int nota = entrada.nextInt();

            if (nota < 70) {
                pecasReprovadas++;
            } else {
                pecasAprovadas++;
            }
        }

        double aprovacao = (pecasAprovadas/15.0)*100;

        System.out.println("Total de peças aprovadas: " + pecasAprovadas);
        System.out.println("Total de peças reprovadas: " + pecasReprovadas);
        System.out.printf("Porcentagem de aprovação do lote: %.2f%%", aprovacao);
    }
}
