package br.edu.tecprog.restaurante.model;

public class ItemPedido {
	private String nomeDoPrato;
	private int quantidade;
	private double precoUnitario;

	public ItemPedido(String nomeDoPrato, int quantidade, double precoUnitario) {
		this.nomeDoPrato = nomeDoPrato;
		this.quantidade = quantidade;
		this.precoUnitario = precoUnitario;
	}

	public String getNomeDoPrato() {
		return nomeDoPrato;
	}

	public int getQuantidade() {
		return quantidade;
	}

	public double getPrecoUnitario() {
		return precoUnitario;
	}
}