package br.edu.tecprog.restaurante.controller;

import br.edu.tecprog.restaurante.model.*;
import br.edu.tecprog.restaurante.view.RestauranteView;

public class Main {
	public static void main(String[] args) {

		Restaurante meuRestaurante = new Restaurante();
		RestauranteView minhaView = new RestauranteView();

		Pedido pedido1 = new Pedido(500);
		pedido1.adicionarItem(new ItemPedido("Hambúrguer Gourmet", 2, 35.0));
		pedido1.adicionarItem(new ItemPedido("Refrigerante", 2, 7.0));

		meuRestaurante.adicionarPedido(pedido1);

		pedido1.reservarMesa(12);

		minhaView.exibirRelatorio(meuRestaurante.getPedidos());
	}
}