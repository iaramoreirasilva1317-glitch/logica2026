
// Leia os vetores A e B (5 inteiros cada). Monte C, com a soma posição a posição, e D, com os valores de A e B intercalados. 
public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        int[] a = new int[5]; 
        int[] b = new int[5]; 
        int[] c = new int[5]; 
        int[] d = new int[10]; 
 
        for (int i = 0; i < a.length; i++) { 
            System.out.print("Digite A[" + i + "]: "); 
            a[i] = sc.nextInt(); 
        } 
 
        System.out.println(); 
        for (int i = 0; i < b.length; i++) { 
            System.out.print("Digite B[" + i + "]: "); 
            b[i] = sc.nextInt(); 
        } 
 
        for (int i = 0; i < 5; i++) { 
            c[i] = a[i] + b[i]; 
            d[2 * i] = a[i]; 
            d[2 * i + 1] = b[i]; 
        } 
 
        System.out.print("\nA: "); 
        for (int i = 0; i < a.length; i++) System.out.print(a[i] + " "); 
 
        System.out.print("\nB: "); 
        for (int i = 0; i < b.length; i++) System.out.print(b[i] + " "); 
 
        System.out.print("\nC (soma): "); 
        for (int i = 0; i < c.length; i++) System.out.print(c[i] + " "); 
 
        System.out.print("\nD (intercalado): "); 
        for (int i = 0; i < d.length; i++) System.out.print(d[i] + " "); 
 
        System.out.println(); 
        sc.close(); 
    }




