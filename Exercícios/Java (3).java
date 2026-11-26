
// Leia duas notas. Crie static double calcularMedia(double n1, double n2) e static String situacao(double media), que devolve "Aprovado" (média ≥ 7) ou "Em recuperação". 

  static double calcularMedia(double n1, double n2) { 
        return (n1 + n2) / 2; 
    } 
 
    static String situacao(double media) { 
        if (media >= 7) { 
            return "Aprovado"; 
        } else { 
            return "Em recuperação"; 
        } 
    } 
 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        sc.useLocale(Locale.US); 
 
        System.out.print("Digite a primeira nota: "); 
        double n1 = sc.nextDouble(); 
 
        System.out.print("Digite a segunda nota: "); 
        double n2 = sc.nextDouble(); 
 
        double media = calcularMedia(n1, n2); 
 
        System.out.printf("Média: %.2f%n", media); 
        System.out.println("Situação: " + situacao(media)); 
 
        sc.close(); 
    }




