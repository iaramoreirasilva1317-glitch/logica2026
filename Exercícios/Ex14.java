// Leia 6 inteiros. Crie os métodos lerVetor, mostrar, somar, media, maior e contar(v, valor). O main() não tem nenhum for: só chama os métodos. 
static int[] lerVetor(Scanner sc, int tamanho) { 
        int[] v = new int[tamanho]; 
        for (int i = 0; i < v.length; i++) { 
            System.out.print("Digite o numero " + (i + 1) + ": "); 
            v[i] = sc.nextInt(); 
        } 
        return v; 
    } 
 
    static void mostrar(int[] v) { 
        System.out.print("Vetor: "); 
        for (int i = 0; i < v.length; i++) { 
            System.out.print(v[i] + " "); 
        } 
        System.out.println(); 
    } 
 
    static int somar(int[] v) { 
        int soma = 0; 
        for (int i = 0; i < v.length; i++) { 
            soma += v[i]; 
        } 
        return soma; 
    } 
 
    static double media(int[] v) { 
        return (double) somar(v) / v.length; 
    } 
 
    static int maior(int[] v) { 
        int maior = v[0]; 
        for (int i = 1; i < v.length; i++) { 
            if (v[i] > maior) { 
                maior = v[i]; 
            } 
        } 
        return maior; 
    } 
 
    static int contar(int[] v, int valor) { 
        int quantidade = 0; 
        for (int i = 0; i < v.length; i++) { 
            if (v[i] == valor) { 
                quantidade++; 
            } 
        } 
         return quantidade; 
    } 
 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
 
        int[] v = lerVetor(sc, 6); 
 
        System.out.println(); 
        mostrar(v); 
        System.out.println("Soma: " + somar(v)); 
        System.out.printf("Media: %.2f%n", media(v)); 
        System.out.println("Maior: " + maior(v)); 
 
        System.out.print("\nDigite um valor para contar: "); 
        int valor = sc.nextInt(); 
        System.out.println("O valor " + valor + " aparece " + contar(v, valor) + " vez(es)."); 
 
        sc.close(); 
    }




