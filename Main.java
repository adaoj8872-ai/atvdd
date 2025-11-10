import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double[] notas = new double[8]; // 8 notas (2 por bimestre)
        double[] mediasBimestrais = new double[4];
        double[] mediasSemestrais = new double[2];
        double mediaFinal;

        System.out.println("=== Sistema Escolar ===");
        System.out.println("Digite as 8 notas do aluno (duas por bimestre):");

        // Entrada das notas
        for (int i = 0; i < 8; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = input.nextDouble();
        }

        // Cálculo das médias bimestrais
        int contador = 0;
        for (int i = 0; i < 4; i++) {
            mediasBimestrais[i] = (notas[contador] + notas[contador + 1]) / 2;
            contador += 2;
        }

        // Cálculo das médias semestrais
        mediasSemestrais[0] = (mediasBimestrais[0] + mediasBimestrais[1]) / 2;
        mediasSemestrais[1] = (mediasBimestrais[2] + mediasBimestrais[3]) / 2;

        // Cálculo da média final
        mediaFinal = (mediasSemestrais[0] + mediasSemestrais[1]) / 2;

        // Saída dos resultados
        System.out.println("\n=== Resultados ===");
        for (int i = 0; i < 4; i++) {
            System.out.printf("Média do %dº Bimestre: %.2f%n", i + 1, mediasBimestrais[i]);
        }

        System.out.printf("\nMédia do 1º Semestre: %.2f%n", mediasSemestrais[0]);
        System.out.printf("Média do 2º Semestre: %.2f%n", mediasSemestrais[1]);
        System.out.printf("\nMÉDIA FINAL: %.2f%n", mediaFinal);

        // Situação do aluno
        if (mediaFinal >= 7) {
            System.out.println("Situação: Aprovado ✅");
        } else if (mediaFinal >= 5) {
            System.out.println("Situação: Recuperação ⚠️");
        } else {
            System.out.println("Situação: Reprovado ❌");
        }

        input.close();
    }
}
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    IO.println(String.format("Hello and welcome!"));

    for (int i = 1; i <= 5; i++) {
        //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
        // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
        IO.println("i = " + i);
    }
}
