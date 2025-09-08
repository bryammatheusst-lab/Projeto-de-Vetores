import java.util.Scanner;

public class Atividade8 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] A = new int[8];
        int[] B = new int[8];

        for (int i = 0; i < A.length; i++) {
            System.out.print("Digite o valor da posição " + i + " do ponto A: ");
            A[i] = sc.nextInt();
        }

        for (int i = 0; i < B.length; i++) {
            B[i] = A[i] * 3;
        }

        System.out.println("\nElementos do ponto B:");
        for (int i = 0; i < B.length; i++) {
            System.out.println("B[" + i + "] = " + B[i]);
        }

        sc.close();
    }
}
