import java.util.Scanner;

public class Atividade04 {
    public static void main(String[] args) throws Exception {
        
        Scanner entrada = new Scanner(System.in);

        int resp = 0;
        int menorTemp = 999;
        int quantidadeDeLeituras = 0;
        int soma = 0;

        while (resp != 999) {
            System.out.print("Informe a temperatura: ");
            resp = entrada.nextInt();

            if (resp != 999){
                if (resp < menorTemp){
                menorTemp = resp;
                }
                soma += resp;
                quantidadeDeLeituras++;
            } else {
                System.out.println("fim das leituras!");
            }
        }

        double media = (double) soma/quantidadeDeLeituras;

        System.out.println("Foram realizadas " + quantidadeDeLeituras + " leituras de temperatura");
        System.out.println("A menor temperatura encontra foi: " + menorTemp);
        System.out.println("Média aritmética de todas as temperaturas lidas: " + media);
    }
}
