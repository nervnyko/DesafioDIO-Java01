import java.util.Scanner;

public class ContaTerminal {
    public static void main(String[] args) throws Exception {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o número da conta: ");
        int numeroConta = sc.nextInt(); 
        System.out.println("Digite o número da agência: ");
        int numeroAgencia = sc.nextInt();
        System.out.println("Digite o saldo da conta: ");
        double saldo = sc.nextDouble();
        System.out.println("Digite o nome do cliente: ");
        String nomeCliente = sc.next();
        System.out.println("Olá " + nomeCliente + ", obrigado por criar uma conta em nosso banco, sua agência é " + numeroAgencia + ", conta " + numeroConta + " e seu saldo " + saldo + " já está disponível para saque.");
    }
}
