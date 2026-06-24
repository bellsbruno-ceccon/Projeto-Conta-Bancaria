package conta_bancaria;

import java.util.InputMismatchException;
import java.util.Scanner;

import conta_bancaria.controller.ContaController;
import conta_bancaria.model.ContaCorrente;
import conta_bancaria.model.ContaPoupanca;
import conta_bancaria.util.Cores;

public class Menu {

	private static final Scanner leia = new Scanner(System.in);
	private static final ContaController contaController = new ContaController();

	public static void main(String[] args) {

		int opcao;

		criarContasTeste();

		while (true) {

			System.out.println(Cores.TEXT_PURPLE_BOLD_BRIGHT + "***********************************************");
			System.out.println("                 BELLA BANK                    ");
			System.out.println("***********************************************");
			System.out.println(Cores.TEXT_YELLOW_BOLD_BRIGHT + "          1 - Criar Conta                      ");
			System.out.println("          2 - Listar todas as contas           ");
			System.out.println("          3 - Buscar Conta por Numero          ");
			System.out.println("          4 - Atualizar Dados da Conta         ");
			System.out.println("          5 - Apagar Conta                     ");
			System.out.println("          6 - Sacar                            ");
			System.out.println("          7 - Depositar                        ");
			System.out.println("          8 - Transferir Valores Entre Contas  ");
			System.out.println(Cores.TEXT_RED_BOLD_BRIGHT + "          0 - Sair                             ");
			System.out.println(Cores.TEXT_PURPLE_BOLD_BRIGHT + "***********************************************");
			System.out.println(Cores.TEXT_YELLOW_BOLD_BRIGHT + "Entre com a opção desejada: " + Cores.TEXT_RESET);

			try {
				opcao = leia.nextInt();
			} catch (InputMismatchException e) {
				System.out.println(Cores.TEXT_RED_BOLD_BRIGHT + "\nDigite valores inteiros!" + Cores.TEXT_RESET);
				leia.nextLine();
				keyPress();
				continue;
			}

			if (opcao == 0) {
				System.out.println(Cores.TEXT_PURPLE_BOLD_BRIGHT + "\nBELLA BANK - O seu Futuro começa aqui!" + Cores.TEXT_RESET);
				sobre();
				leia.close();
				System.exit(0);
			}

			switch (opcao) {
			case 1:
				System.out.println(Cores.TEXT_CYAN_BOLD_BRIGHT + "Criar Conta\n" + Cores.TEXT_RESET);
				criarConta();
				keyPress();
				break;

			case 2:
				System.out.println(Cores.TEXT_CYAN_BOLD_BRIGHT + "Listar todas as Contas\n" + Cores.TEXT_RESET);
				contaController.listarTodas();
				keyPress();
				break;

			case 3:
				System.out.println(Cores.TEXT_CYAN_BOLD_BRIGHT + "Consultar dados da Conta - por número\n" + Cores.TEXT_RESET);
				System.out.println("Digite o número da conta: ");
				int numero = leia.nextInt();
				contaController.procurarPorNumero(numero);
				keyPress();
				break;

			default:
				System.out.println(Cores.TEXT_RED_BOLD_BRIGHT + "\nOpção Inválida!\n" + Cores.TEXT_RESET);
				keyPress();
				break;
			}
		}
	}

	public static void criarConta() {

		int agencia, tipo;
		String titular;
		float saldo;

		System.out.println("Digite o número da Agência: ");
		agencia = leia.nextInt();

		System.out.println("Digite o nome do Titular: ");
		leia.skip("\\R?");
		titular = leia.nextLine();

		System.out.println("Digite o tipo da Conta: ");
		System.out.println("1 - Conta Corrente");
		System.out.println("2 - Conta Poupança");
		tipo = leia.nextInt();

		System.out.println("Digite o Saldo da Conta: ");
		saldo = leia.nextFloat();

		switch (tipo) {
		case 1 -> {
			System.out.println("Digite o limite da conta: ");
			float limite = leia.nextFloat();

			contaController.cadastrar(
					new ContaCorrente(contaController.gerarNumero(), agencia, tipo, titular, saldo, limite));
		}
		case 2 -> {
			System.out.println("Digite o dia do aniversário da conta: ");
			int aniversario = leia.nextInt();

			contaController.cadastrar(
					new ContaPoupanca(contaController.gerarNumero(), agencia, tipo, titular, saldo, aniversario));
		}
		default -> System.out.println(Cores.TEXT_RED_BOLD_BRIGHT + "Tipo de conta inválida!" + Cores.TEXT_RESET);
		}
	}

	public static void criarContasTeste() {
		contaController.cadastrar(new ContaCorrente(contaController.gerarNumero(), 123, 1, "Isabella", 200000.00f, 2000.00f));
		contaController.cadastrar(new ContaPoupanca(contaController.gerarNumero(), 456, 2, "Thiago", 3000.00f, 10));
	}

	public static void keyPress() {
		System.out.println("\nPressione Enter para continuar...");
		try {
			System.in.read();
		} catch (Exception e) {
			System.out.println("Erro ao continuar.");
		}
	}

	public static void sobre() {
		System.out.println("\n*********************************************************");
		System.out.println("Projeto Desenvolvido por Isabella Bruno");
		System.out.println("Projeto: Bella Bank");
		System.out.println("*********************************************************");
	}
}