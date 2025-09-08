import java.util.Scanner;

public class Atividade6 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] numeros = new int[10];

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Digite o número da posição " + i + ": ");
            numeros[i] = sc.nextInt();
        }

        System.out.println("\nNúmeros pares digitados:");
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] % 2 == 0) {
                System.out.println("Posição " + i + ": " + numeros[i]);
            }
        }

        sc.close();
    }
}
