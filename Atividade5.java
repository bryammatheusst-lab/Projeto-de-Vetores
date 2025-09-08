import java.util.Scanner;

public class Atividade5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] nomes = new String[3];

        for (int i = 0; i < nomes.length; i++) {
            System.out.print("Digite o nome da posição " + i + ": ");
            nomes[i] = sc.nextLine();
        }

        System.out.println("\nNomes digitados:");
        for (int i = 0; i < nomes.length; i++) {
            System.out.println("Posição " + i + ": " + nomes[i]);
        }

        sc.close();
    }
}
