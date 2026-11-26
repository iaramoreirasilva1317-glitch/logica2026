import java.util.Scanner;

    // Use a matriz { {10, 20}, {30, 40}, {50, 60}, {70, 80} }. Crie static boolean existe(int[] [] m, int numero) e static void substituir(int[][] m, int antigo, int 
//novo), que troca só a primeira ocorrência. Leia um número: se existir, leia o novo valor, substitua e mostre a matriz. 
 
static boolean existe(int[][] m, int numero) { 
        for (int l = 0; l < m.length; l++) { 
            for (int c = 0; c < m[l].length; c++) { 
                if (m[l][c] == numero) { 
                    return true; 
                } 
            } 
        } 
        return false; 
    } 
 
    static void substituir(int[][] m, int antigo, int novo) { 
        for (int l = 0; l < m.length; l++) { 
            for (int c = 0; c < m[l].length; c++) { 
                if (m[l][c] == antigo) { 
                    m[l][c] = novo; 
                    return; // para na primeira ocorrencia 
                } 
            } 
        } 
    } 
 
    static void mostrar(int[][] m) { 
        for (int l = 0; l < m.length; l++) { 
            for (int c = 0; c < m[l].length; c++) { 
                System.out.printf("%5d", m[l][c]); 
            } 
            System.out.println(); 
        } 
    } 
 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        int[][] m = { {10, 20}, {30, 40}, {50, 60}, {70, 80} }; 
 
        System.out.println("Matriz original:"); 
        mostrar(m); 
 
        System.out.print("\nDigite o numero a procurar: "); 
        int antigo = sc.nextInt();
        if (existe(m, antigo)) { 
            System.out.print("Digite o novo valor: "); 
            int novo = sc.nextInt(); 
 
            substituir(m, antigo, novo); 
 
            System.out.println("\nMatriz atualizada:"); 
            mostrar(m); 
        } else { 
            System.out.println("O numero " + antigo + " nao existe na matriz."); 
        } 
 
        sc.close(); 
    } 


