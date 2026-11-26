
//Uma matriz 3×2 guarda as notas de 3 alunos em 2 disciplinas. Mostre a soma das notas de cada aluno e o total geral. 
public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        sc.useLocale(Locale.US); 
        double[][] notas = new double[3][2]; 
        double totalGeral = 0; 
 
        for (int i = 0; i < 3; i++) { 
            for (int j = 0; j < 2; j++) { 
                System.out.print("Nota do aluno " + (i + 1) + " na disciplina " + (j + 1) + ": "); 
                notas[i][j] = sc.nextDouble(); 
            } 
        } 
 
        System.out.println("\nNotas:"); 
        for (int i = 0; i < 3; i++) { 
            System.out.print("Aluno " + (i + 1) + ": "); 
            for (int j = 0; j < 2; j++) { 
                System.out.printf("%.1f\t", notas[i][j]); 
            } 
            System.out.println(); 
        } 
 
        System.out.println("\nSoma das notas de cada aluno:"); 
        for (int i = 0; i < 3; i++) { 
            double somaAluno = 0; 
            for (int j = 0; j < 2; j++) { 
                somaAluno += notas[i][j]; 
            } 
            System.out.printf("Aluno %d: %.1f%n", i + 1, somaAluno); 
            totalGeral += somaAluno; 
        } 
 
        System.out.printf("%nTotal geral: %.1f%n", totalGeral); 
 
        sc.close(); 
    }



