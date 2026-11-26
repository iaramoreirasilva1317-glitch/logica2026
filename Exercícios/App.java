// Leia 8 inteiros e ordene em ordem crescente trocando vizinhos fora de ordem, sem usar rrays.sort. Mostre o vetor após cada passada e pare quando uma passada não fizer nenhuma troca. 
 
static void mostrar(int[] v) { 
        for (int i = 0; i < v.length; i++) { 
            System.out.print(v[i] + " "); 
        } 
        System.out.println(); 
    } 
 
    static void ordenar(int[] v) { 
        int passada = 0; 
        boolean trocou; 
 
        do { 
            trocou = false; 
            passada++; 
 
            for (int i = 0; i < v.length - 1; i++) { 
                if (v[i] > v[i + 1]) { 
                    int aux = v[i]; 
                    v[i] = v[i + 1]; 
                    v[i + 1] = aux; 
                    trocou = true; 
                } 
            } 
 
            System.out.print("Passada " + passada + ": "); 
             mostrar(v); 
        } while (trocou); 
    } 
 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        int[] v = new int[8]; 
 
        for (int i = 0; i < v.length; i++) { 
            System.out.print("Digite o numero " + (i + 1) + ": "); 
            v[i] = sc.nextInt(); 
        } 
 
        System.out.print("\nVetor original: "); 
        mostrar(v); 
        System.out.println(); 
 
        ordenar(v); 
 
        System.out.print("\nVetor ordenado: "); 
        mostrar(v); 
 
        sc.close(); 
    } 



