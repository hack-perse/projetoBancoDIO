package projetinho_de_banco;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		String agencia, nome;
		double saldo;
		int numero;
		
		System.out.print("Digite o seu número: ");
		numero = teclado.nextInt();
		
		System.out.print("Digite o nome da sua agência: ");
		agencia = teclado.next();
		
		System.out.print("Qual o nome do cliente: ");
		nome = teclado.next();		
		
		System.out.print("Digite o saldo disponível: ");
		saldo = teclado.nextDouble();
		
		Conta conta1 = new Conta(agencia, nome, saldo, numero);
		conta1.exibirMensagem();
		
		teclado.close();
		
	}
}
