import java.util.Scanner;

public class BancoApp {
	static class Conta {
		private String nome;
		private String sobrenome;
		private String cpf;
		private double saldo;

		public Conta(String nome, String sobrenome, String cpf) {
			this.nome = nome;
			this.sobrenome = sobrenome;
			this.cpf = cpf;
			this.saldo = 0.0;
		}

		public void depositar(double valor) {
			if (valor > 0) {
				saldo += valor;
				System.out.println("\nDepósito de R$" + valor + " realizado com sucesso!");
			} else {
				System.out.println("\nValor inválido para depósito.");
			}
		}

		public void sacar(double valor) {
			if (valor > 0 && valor <= saldo) {
				saldo -= valor;
				System.out.println("\nSaque de R$" + valor + " realizado com sucesso!");
			} else {
				System.out.println("\nSaldo insuficiente ou valor inválido.");
			}
		}

		public void consultarSaldo() {
			System.out.println("\nSaldo atual: R$" + saldo);
		}

		public void mostrarDados() {
			System.out.println("\n--- Dados do Cliente ---");
			System.out.println("Nome: " + nome + " " + sobrenome);
			System.out.println("CPF: " + cpf);
		}
	}

	public static void exibirMenu(Conta conta) {
		Scanner sc = new Scanner(System.in);
		int opcao;
		do {
			System.out.println("\n===== MENU BANCÁRIO =====");
			System.out.println("1 - Consultar saldo");
			System.out.println("2 - Depositar");
			System.out.println("3 - Sacar");
			System.out.println("4 - Mostrar dados do usuário");
			System.out.println("0 - Sair");
			System.out.print("Escolha uma opção: ");
			opcao = sc.nextInt();

			switch (opcao) {
				case 1:
					conta.consultarSaldo();
					break;
				case 2:
					System.out.print("\nDigite o valor para depósito: ");
					double dep = sc.nextDouble();
					conta.depositar(dep);
					break;
				case 3:
					System.out.print("\nDigite o valor para saque: ");
					double saque = sc.nextDouble();
					conta.sacar(saque);
					break;
				case 4:
					conta.mostrarDados();
					break;
				case 0:
					System.out.println("\nObrigado por utilizar nosso sistema. Até logo!\n");
					break;
				default:
					System.out.println("\nOpção inválida!");
			}
		} while (opcao != 0);
		sc.close();
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("=== Bem-vindo ao Banco ===");
		System.out.print("Digite seu nome: ");
		String nome = sc.nextLine();
		System.out.print("Digite seu sobrenome: ");
		String sobrenome = sc.nextLine();
		System.out.print("Digite seu CPF: ");
		String cpf = sc.nextLine();

		Conta conta = new Conta(nome, sobrenome, cpf);

		exibirMenu(conta);

		sc.close();
	}
}