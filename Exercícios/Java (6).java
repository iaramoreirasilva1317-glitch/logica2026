
// Leia os salários de 5 funcionários em um vetor. Dê 10% de aumento apenas para quem ganha menos de R$ 2.000,00 e mostre os salários atualizados. 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        sc.useLocale(Locale.US); 
        double[] salarios = new double[5]; 
 
        for (int i = 0; i < salarios.length; i++) { 
            System.out.print("Digite o salario do funcionario " + (i + 1) + ": "); 
            salarios[i] = sc.nextDouble(); 
 
            if (salarios[i] < 2000) { 
                salarios[i] = salarios[i] * 1.10; 
            }
             } 
 
        System.out.println("\nSalarios atualizados:"); 
        for (int i = 0; i < salarios.length; i++) { 
            System.out.printf("Funcionario %d: R$ %.2f%n", i + 1, 
salarios[i]); 
        } 
 
        sc.close();

    }




