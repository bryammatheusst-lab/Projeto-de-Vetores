import java.util.Scanner;

public class Atividade9 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] modelos = new String[5];
        double[] consumo = new double[5];

        for (int i = 0; i < 5; i++) {
            System.out.print("Digite o modelo do carro " + (i+1) + ": ");
            modelos[i] = sc.nextLine();

            System.out.print("Digite o consumo (km/l) do carro " + (i+1) + ": ");
            consumo[i] = sc.nextDouble();
            sc.nextLine();
        }

        double maiorConsumo = consumo[0];
        String modeloEconomico = modelos[0];

        for (int i = 1; i < 5; i++) {
            if (consumo[i] > maiorConsumo) {
                maiorConsumo = consumo[i];
                modeloEconomico = modelos[i];
            }
        }

        System.out.println("\nCarro mais econômico: " + modeloEconomico + " (" + maiorConsumo + " km/l)");

        System.out.println("\nLitros necessários para percorrer 1000 km:");
        for (int i = 0; i < 5; i++) {
            double litros = 1000 / consumo[i];
            System.out.println(modelos[i] + ": " + litros + " litros");
        }

        sc.close();
    }
}
