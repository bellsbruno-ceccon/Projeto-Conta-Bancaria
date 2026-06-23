package conta_bancaria;

import java.util.Scanner;

import conta_bancaria.model.ContaCorrente;
import conta_bancaria.util.Cores;

public class Menu {

	public static void main(String[] args) {
		
		Scanner leia = new Scanner(System.in);
		
		int opcao;
		
		/* Instanciar Objetos da Classe Conta */
		
		ContaCorrente c1 = new ContaCorrente(1, 123, 1, "Isabella", 200000.00f, 2000.00f);
		ContaCorrente c2 = new ContaCorrente(2, 456, 1, "Thiago", 3000.00f, 1000.00f);

		c1.visualizar();
		c2.visualizar();	
		
		/**
		 * *if ternpario
		 * 
		 * condição ? ação se for verdadeiro : achoão se for falso
		 * */
		
		/* Alteração do saldo*/
		  c1.setSaldo(3000000.00f);
		  c1.visualizar();
		  
		  c1.visualizar();
		  c2.visualizar();
		  
		  /* Saque */
		  System.out.println("\nSacar 1.000,00 da conta c1: " + (c1.sacar(1000.00f) ? 
				  "Saque efetuado com sucesso!" : "Saldo Insuficiente"));
		  
		  System.out.println("\nSacar 1.000,00 da conta c2: "
			        + (c2.sacar(1000.00f) ?
			        "Saque efetuado com sucesso!" :
			        "Saldo Insuficiente"));
		  
		  c1.visualizar();
		  c2.visualizar();

		  /* Depósito */
		  c1.depositar(500.00f);
		  c2.depositar(500.00f);

		  c1.visualizar();
		  c2.visualizar();
		
		while (true) {
			
			System.out.println(Cores.TEXT_PURPLE_BOLD_BRIGHT + "***********************************************");
			System.out.println("                                               ");
			System.out.println(Cores.TEXT_PURPLE_BOLD_BRIGHT + "                 BELLA BANK                    ");
			System.out.println(Cores.TEXT_CYAN_BOLD_BRIGHT + "                                               ");
			System.out.println(Cores.TEXT_PURPLE_BOLD_BRIGHT + "***********************************************");
			System.out.println("                                               ");
			System.out.println(Cores.TEXT_YELLOW_BOLD_BRIGHT + "          1 - Criar Conta                      ");
			System.out.println(Cores.TEXT_YELLOW_BOLD_BRIGHT + "          2 - Listar todas as contas           ");
			System.out.println(Cores.TEXT_YELLOW_BOLD_BRIGHT + "          3 - Buscar Conta por Numero          ");

			System.out.println(Cores.TEXT_CYAN_BOLD_BRIGHT + "          4 - Atualizar Dados da Conta         ");
			System.out.println(Cores.TEXT_CYAN_BOLD_BRIGHT + "          5 - Apagar Conta                     ");

			System.out.println(Cores.TEXT_GREEN_BOLD_BRIGHT + "          6 - Sacar                            ");
			System.out.println(Cores.TEXT_GREEN_BOLD_BRIGHT + "          7 - Depositar                        ");
			System.out.println(Cores.TEXT_GREEN_BOLD_BRIGHT + "          8 - Transferir Valores Entre Contas  ");

			System.out.println(Cores.TEXT_RED_BOLD_BRIGHT + "          0 - Sair                             ");
			System.out.println(Cores.TEXT_PURPLE_BOLD_BRIGHT + "\n***********************************************");
			System.out.println(Cores.TEXT_YELLOW_BOLD_BRIGHT + "Entre com a opção desejada:                    ");
			System.out.println("                                               " + Cores.TEXT_RESET);
			
			opcao = leia.nextInt();

			if (opcao == 0) {
				System.out.println(Cores.TEXT_PURPLE_BOLD_BRIGHT + "\nBELLA BANK - O seu Futuro começa aqui!" + Cores.TEXT_RESET);
				leia.close();
				System.exit(0);
			}

			switch (opcao) {
			case 1:
				System.out.println(Cores.TEXT_CYAN_BOLD_BRIGHT + "Criar Conta\n\n" + Cores.TEXT_RESET);
				break;
			case 2:
				System.out.println(Cores.TEXT_CYAN_BOLD_BRIGHT + "Listar todas as Contas\n\n" + Cores.TEXT_RESET);
				break;
			case 3:
				System.out.println(Cores.TEXT_CYAN_BOLD_BRIGHT + "Consultar dados da Conta - por número\n\n" + Cores.TEXT_RESET);
				break;
			case 4:
				System.out.println(Cores.TEXT_CYAN_BOLD_BRIGHT + "Atualizar dados da Conta\n\n" + Cores.TEXT_RESET);
				break;
			case 5:
				System.out.println(Cores.TEXT_CYAN_BOLD_BRIGHT + "Apagar a Conta\n\n" + Cores.TEXT_RESET);
				break;
			case 6:
				System.out.println(Cores.TEXT_CYAN_BOLD_BRIGHT + "Saque\n\n" + Cores.TEXT_RESET);
				break;
			case 7:
				System.out.println(Cores.TEXT_CYAN_BOLD_BRIGHT + "Depósito\n\n" + Cores.TEXT_RESET);
				break;
			case 8:
				System.out.println(Cores.TEXT_CYAN_BOLD_BRIGHT + "Transferência entre Contas\n\n" + Cores.TEXT_RESET);
				break;
			default:
				System.out.println(Cores.TEXT_RED_BOLD_BRIGHT + "\nOpção Inválida!\n" + Cores.TEXT_RESET);
				break;
			}
		}
	}

public static void sobre() {
	System.out.println("\n*********************************************************");
	System.out.println("Projeto Desenvolvido por Isabella Bruno");
	System.out.println("Projeto: Bella Bank");
	System.out.println("************************************************************");
}
}
