import java.util.Scanner;

public class ContaTerminal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numeroConta = 1;
        String agencia, nomeCliente;
        double saldo;

        System.out.println("Por gentileza insira o seu nome: ");
        nomeCliente = sc.nextLine();
        System.out.println("Insira o numero da conta:");
        numeroConta = sc.nextInt();
        System.out.println("Insira o numero da agencia: ");
        agencia = sc.next();
        System.out.println("Insira o valor do seu deposito inicial: ");
        saldo = sc.nextDouble();

        System.out.printf(
                "Olá %s, obrigado por criar uma conta em nosso banco, sua agência é %s, conta %d e seu saldo %.2f já está disponível para saque%n",
                nomeCliente, agencia, numeroConta, saldo);

        sc.close();
    }

}
