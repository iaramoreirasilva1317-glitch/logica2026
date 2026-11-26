
// Leia um nome no main() e crie o método static void apresentar(String nome), que mostra a mensagem. 
static void apresentar(String nome) { 
        System.out.println("Ola, " + nome + "! Seja bem-vindo(a)."); 
    } 
 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
 
        System.out.print("Digite seu nome: "); 
        String nome = sc.nextLine().trim(); 
 
        apresentar(nome); 
 
        sc.close(); 
    } 



