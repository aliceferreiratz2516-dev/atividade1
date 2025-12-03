import java.util.Scanner;

public class App{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        double[] notas = new double[8];

        // Entrada das notas
for (int i=0; i < 8; i++) { 
    System.out.print("Digite a nota " + (i + 1) + "; ");
    notas[i] = sc.nextDouble();
}

// Médias bimestrais
double bim1(notas[0] + notas[1]) / 2;
double bim2(notas[2] + notas[3]) / 2;
double bim3(notas[4] + notas[5]) / 2;
double bim4(notas[6] + notas[7]) / 2;

// Médias semestrais
double semestrel = (bim1 + bim2) / 2;
double semestre2 = (bim3 + bim4) / 2;

// Média final
double mediaFinal = (semestre1 + semestre2) / 2;

// Saída dos resultados
System.out.println("\n--- RESULTADOS ---");
System.out.println("1° Bimestre: " + bim1); 

System.out.println("2° Bimestre: " + bim2);
System.out.println("1° Semestre: " + semestre1);

System.out println("\n 3° Bimestre: " + bim3);
System.out.println("4° Bimestre: " + bim4);
System.out.println("2° Semestre: " + semestre2);

System.out.println("\nMédia Final: " + mediaFinal);

sc..close();
    }
}