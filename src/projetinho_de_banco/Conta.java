package projetinho_de_banco;

public class Conta {
	
	private String agencia, nome;
	private double saldo;
	private int numero;
	
	public Conta(String agencia, String nome, double saldo, int numero) {
		this.agencia = agencia;
		this.nome = nome;
		this.saldo = saldo;
		this.numero = numero;
	}
	
	public void exibirMensagem() {
        System.out.println("olá " + nome + " obrigado por criar uma conta em nosso banco, sua agência é " +
        		agencia + ", conta " + numero + "e seu saldo " + saldo + "já está disponível para saque.");
	}

}