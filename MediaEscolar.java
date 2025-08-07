import java.util.Scanner;

public class MediaEscolar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] notas = new double[8];
        double[] mediasBimestrais = new double[4];
        double[] mediasSemestrais = new double[2];

        System.out.println("=== Media Escolar ===");

        // Entrada das 8 notas
        for (int i = 0; i < 8; i++) {
            System.out.print("Digite a nota " + (i + 1) + ": ");
            notas[i] = scanner.nextDouble();
        }

        // Cálculo das médias bimestrais (cada 2 notas)
        for (int i = 0; i < 4; i++) {
            mediasBimestrais[i] = (notas[i * 2] + notas[i * 2 + 1]) / 2;
        }

        // Cálculo das médias semestrais
        mediasSemestrais[0] = (mediasBimestrais[0] + mediasBimestrais[1]) / 2; // 1º semestre
        mediasSemestrais[1] = (mediasBimestrais[2] + mediasBimestrais[3]) / 2; // 2º semestre

        // Cálculo da média final
        double mediaFinal = (mediasSemestrais[0] + mediasSemestrais[1]) / 2;

        // Exibição dos resultados
        System.out.println("\n--- Resultados ---");
        for (int i = 0; i < 4; i++) {
            System.out.printf("Média do %dº Bimestre: %.2f\n", i + 1, mediasBimestrais[i]);
        }

        System.out.printf("Média do 1º Semestre: %.2f\n", mediasSemestrais[0]);
        System.out.printf("Média do 2º Semestre: %.2f\n", mediasSemestrais[1]);
        System.out.printf("Média Final: %.2f\n", mediaFinal);

        scanner.close();
    }
}
