
 // Crie os métodos somar, subtrair, multiplicar e dividir, cada um recebendo dois double e devolvendo o resultado. O main() lê os dois números e mostra os quatro 
//resultados. Não divida por zero. 
 
static double somar(double a, double b) { 
        return a + b; 
    } 
 
    static double subtrair(double a, double b) { 
        return a - b; 
    } 
 
    static double multiplicar(double a, double b) { 
        return a * b; 
    } 
 
    static double dividir(double a, double b) { 
        return a / b; 
    } 
 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        sc.useLocale(Locale.US); 
 
        System.out.print("Digite o primeiro numero: "); 
        double a = sc.nextDouble(); 
 
        System.out.print("Digite o segundo numero: "); 
        double b = sc.nextDouble(); 
 
        System.out.println(); 
        System.out.printf("Soma: %.2f%n", somar(a, b)); 
        System.out.printf("Subtracao: %.2f%n", subtrair(a, b)); 
        System.out.printf("Multiplicacao: %.2f%n", multiplicar(a, b)); 
 
        if (b == 0) { 
            System.out.println("Divisao: nao e possivel dividir por zero."); 
        } else { 
            System.out.printf("Divisao: %.2f%n", dividir(a, b)); 
        } 
 
        sc.close(); 
    } 