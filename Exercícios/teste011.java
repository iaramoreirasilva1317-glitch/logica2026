//Leia 10 números inteiros em um vetor. Mostre os números, quantos são pares, quantos são ímpares e a soma de todos. 
import java.util.Scanner;

   
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        int[] v = new int[10]; 
        int pares = 0, impares = 0, soma = 0; 
 
        for (int i = 0; i < v.length; i++) { 
            System.out.print("Digite o numero " + (i + 1) + ": "); 
            v[i] = sc.nextInt(); 
 
            if (v[i] % 2 == 0) { 
                pares++; 
            } else { 
                impares++; 
            } 
 
            soma += v[i]; 
        } 
 
        System.out.print("\nNumeros digitados: "); 
        for (int i = 0; i < v.length; i++) { 
            System.out.print(v[i] + " "); 
        } 
 
        System.out.println("\nQuantidade de pares: " + pares); 
        System.out.println("Quantidade de impares: " + impares); 
        System.out.println("Soma de todos: " + soma); 
 
        sc.close(); 
    } 





