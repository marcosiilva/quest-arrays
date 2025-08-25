import java.util.Scanner;

public class quest1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== Calculadora com arrays ===");

        int[] v1 = new int[9];
        int[] v2 = new int[9];
        int[] vr = new int[9];

        System.out.println("=== Inserir os " + v1.length + " valores do V1 === ");

        System.out.println();

        for (int i = 0; i < 9; i++) {
            System.out.print("Digite o número " + (i+1) + " do V1: ");
            v1[i] = sc.nextInt();
        }

        System.out.println();
        System.out.println("=== Inserir os " + v2.length + " valores do V2 === ");
        System.out.println();

        for (int i = 0; i < 9; i++) {
            System.out.print("Digite o número " + (i+1) + " do V2: ");
            v2[i] = sc.nextInt();
        }

        for (int i = 0; i < 9; i++) {
            vr[i] = v1[i] * v2[i];
        }

        System.out.println("=== Resultado (VR) ===");
        for (int i = 0; i < 9; i++) {
            System.out.print(vr[i] + " ");
        }

        System.out.println("\n=== Fim do Programa ===");

        sc.close();

    }
}
