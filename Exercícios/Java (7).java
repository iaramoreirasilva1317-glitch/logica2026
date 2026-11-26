
// Leia 6 nomes. Depois leia um nome para buscar e mostre todas as posições em que ele aparece, sem diferenciar maiúsculas de minúsculas. 
public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        String[] nomes = new String[6]; 
 
        for (int i = 0; i < nomes.length; i++) { 
            System.out.print("Digite o nome " + (i + 1) + ": "); 
            nomes[i] = sc.nextLine().trim(); 
        } 
 
        System.out.print("\nDigite o nome para buscar: "); 
        String busca = sc.nextLine().trim(); 
 
        System.out.println(); 
        boolean encontrou = false; 
        for (int i = 0; i < nomes.length; i++) { 
            if (nomes[i].equalsIgnoreCase(busca)) { 
                System.out.println("Encontrado na posicao " + (i + 1) + " (indice " + i + ")"); 
                encontrou = true; 
            } 
        } 
 
        if (!encontrou) { 
            System.out.println("Nome \"" + busca + "\" nao encontrado."); 
        } 
 
        sc.close(); 
    }




