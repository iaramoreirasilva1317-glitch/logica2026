import java.util.Scanner;
//Leia as notas de 5 alunos em um vetor. Mostre a média da turma, quantos foram aprovados
public class Ex01 {
         public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        double[] notas = new double[5]; 
        double soma = 0; 
        int aprovados = 0, reprovados = 0; 
        for (int i = 0; i < notas.length; i++) { 
            System.out.print("Digite a nota do aluno " + (i + 1) + ": "); 
            notas[i] = sc.nextDouble(); 
 
            soma += notas[i]; 
 
            if (notas[i] >= 7) { 
                aprovados++; 
            } else { 
                reprovados++; 
            } 
        } 
        double media = soma / notas.length; 
 
        System.out.print("\nNotas: "); 
        for (int i = 0; i < notas.length; i++) { 
            System.out.print(notas[i] + " "); 
        } 
 
        System.out.printf("%nMedia da turma: %.2f%n", media); 
        System.out.println("Aprovados: " + aprovados); 
        System.out.println("Reprovados: " + reprovados); 
 
        sc.close(); 
    }

}
