package br.edu.tecprog.restaurante.model;

import java.util.ArrayList;

public class Restaurante {
	private ArrayList<Pedido> pedidos = new ArrayList<>();

	public void adicionarPedido(Pedido p) {
		this.pedidos.add(p);
	}

	public void removerPedido(Pedido p) {
		this.pedidos.remove(p);
	}

	public Pedido buscarPedido(int numero) {
		for (Pedido p : pedidos) {
			if (p.getNumero() == numero)
				return p;
		}
		return null;
	}

	public ArrayList<Pedido> getPedidos() {
		return pedidos;
	}
}