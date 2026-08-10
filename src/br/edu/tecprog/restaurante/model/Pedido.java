package br.edu.tecprog.restaurante.model;

import java.util.ArrayList;

public class Pedido {
	private int numero;
	private ArrayList<ItemPedido> itens = new ArrayList<>();
	private final double TAXA_ENTREGA = 10.0;

	public Pedido(int numero) {
		this.numero = numero;
	}

	public void adicionarItem(ItemPedido item) {
		this.itens.add(item);
	}

	public void removerItem(ItemPedido item) {
		this.itens.remove(item);
	}

	public double calcularTotalPedido() {
		double total = 0;
		for (ItemPedido item : itens) {
			total += (item.getPrecoUnitario() * item.getQuantidade());
		}
		return total + TAXA_ENTREGA;
	}

	public void reservarMesa(int numeroMesa) {
		System.out.println("Mesa " + numeroMesa + " reservada para o pedido #" + this.numero);
	}

	public int getNumero() {
		return numero;
	}
}