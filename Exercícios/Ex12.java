// Leia uma matriz 4×4. Mostre-a como tabela e mostre a soma da diagonal principal e da secundária.
import java.util.Scanner;
 
public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        int[][] m = new int[4][4]; 
 
        for (int i = 0; i < 4; i++) { 
            for (int j = 0; j < 4; j++) { 
                System.out.print("Digite M[" + i + "][" + j + "]: "); 
                m[i][j] = sc.nextInt(); 
            } 
        } 
 
        int somaPrincipal = 0, somaSecundaria = 0; 
 
        for (int i = 0; i < 4; i++) { 
            somaPrincipal += m[i][i]; 
            somaSecundaria += m[i][3 - i]; 
        } 
 
        System.out.println("\nMatriz:"); 
        for (int i = 0; i < 4; i++) { 
            for (int j = 0; j < 4; j++) { 
                System.out.printf("%5d", m[i][j]); 
            } 
            System.out.println(); 
        } 
 
        System.out.println("\nSoma da diagonal principal: " + somaPrincipal); 
        System.out.println("Soma da diagonal secundaria: " + somaSecundaria); 
 
        sc.close(); 
    }


