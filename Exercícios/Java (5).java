
// Leia a temperatura de cada dia da semana (Domingo a Sábado). Mostre a média, os dias acima da média e o dia mais quente.

public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        sc.useLocale(Locale.US); 
 
        String[] dias = {"Domingo", "Segunda", "Terca", "Quarta", 
"Quinta", "Sexta", "Sabado"}; 
        double[] temp = new double[7]; 
        double soma = 0; 
        int indiceMaisQuente = 0; 
 
        for (int i = 0; i < temp.length; i++) { 
            System.out.print("Temperatura de " + dias[i] + ": "); 
            temp[i] = sc.nextDouble(); 
 
            soma += temp[i]; 
 
            if (temp[i] > temp[indiceMaisQuente]) { 
                indiceMaisQuente = i; 
            } 
        } 
 
        double media = soma / temp.length; 
 
        System.out.printf("%nMedia da semana: %.1f graus%n", media); 
 
        System.out.println("Dias acima da media:"); 
        boolean algum = false; 
        for (int i = 0; i < temp.length; i++) { 
            if (temp[i] > media) { 
                System.out.printf("- %s (%.1f graus)%n", dias[i], temp[i]); algum = true; 
                 } 
        if (!algum) { 
            System.out.println("Nenhum dia ficou acima da media."); 
        } 
 
        System.out.printf("Dia mais quente: %s (%.1f graus)%n", 
dias[indiceMaisQuente], temp[indiceMaisQuente]); 
 
        sc.close(); 
    }
            }




