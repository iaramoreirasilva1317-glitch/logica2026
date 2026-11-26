
// Com a mesma matriz do exercício 10, mostre o total vendido em cada dia e qual dia vendeu mais. 
public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        sc.useLocale(Locale.US); 
        double[][] vendas = new double[3][4]; 
 
        for (int i = 0; i < 3; i++) { 
            for (int j = 0; j < 4; j++) { 
                System.out.print("Venda do funcionario " + (i + 1) + " no dia " + (j + 1) + ": R$ "); 
                vendas[i][j] = sc.nextDouble(); 
            } 
        } 
 
        double[] totalDia = new double[4]; 
 
        for (int j = 0; j < 4; j++) { 
            for (int i = 0; i < 3; i++) { 
                totalDia[j] += vendas[i][j]; 
            } 
        } 
 
        int diaMaisVendeu = 0; 
 
        System.out.println("\nTotal vendido em cada dia:"); 
        for (int j = 0; j < 4; j++) { 
            System.out.printf("Dia %d: R$ %.2f%n", j + 1, totalDia[j]); 
 
            if (totalDia[j] > totalDia[diaMaisVendeu]) { 
                diaMaisVendeu = j; 
            } 
        } 
 
        System.out.printf("%nDia que mais vendeu: dia %d (R$ %.2f)%n", 
                diaMaisVendeu + 1, totalDia[diaMaisVendeu]); 
 
        sc.close(); 
    }




