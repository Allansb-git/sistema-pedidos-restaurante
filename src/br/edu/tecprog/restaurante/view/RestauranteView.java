package br.edu.tecprog.restaurante.view;

import br.edu.tecprog.restaurante.model.Pedido;
import java.util.ArrayList;

public class RestauranteView {
	public void exibirRelatorio(ArrayList<Pedido> lista) {
		System.out.println("--- RELATÓRIO DE PEDIDOS DO RESTAURANTE ---");
		for (Pedido p : lista) {
			System.out
					.println("ID Pedido: " + p.getNumero() + " | Valor Total (c/ taxa): R$ " + p.calcularTotalPedido());
		}
	}
}