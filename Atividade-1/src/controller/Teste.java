package controller;

import model.Cliente;
import model.Produto;
import model.Venda;

public class Teste {

	public static void main(String[] args) {
		// Produtos
		Produto uva = new Produto("uva", 1, 10);
		Produto banana = new Produto("banana", 1.5, 5);
		Produto arroz = new Produto("arroz", 2, 8);
		Produto feijao = new Produto("feijao", 2, 12);
		
		// Vendas
		// Cliente Alan
		Produto[] produtosAlan = new Produto[]{
				uva, banana
		};
		Cliente alan = new Cliente("Alan");
		Venda vendaAlan = new Venda(alan, produtosAlan);
		// Cliente Felipe
		Produto[] produtosFelipe = new Produto[]{
				uva, banana
		};
		Cliente felipe = new Cliente("Felipe");
		Venda vendaFelipe = new Venda(felipe, produtosFelipe);
		// Cliente Marcos
		Produto[] produtosMarcos = new Produto[]{
				uva, banana, arroz, feijao
		};
		Cliente marcos = new Cliente("Marcos");
		Venda vendaMarcos = new Venda(marcos, produtosMarcos);
		
		// Coleção de vendas
		Venda[] vendas = new Venda[] {
				vendaAlan, vendaFelipe,vendaMarcos
		};
		
		// View
		for (Venda venda : vendas) {
			System.out.println("---------------------------------------");
			System.out.println("Nome: " + venda.getCliente().getNome());
			System.out.println("Produtos: ");
			for (int i = 0; i < venda.getProdutos().length; i++) {
				System.out.println("     ----------------------------------");
				Produto[] vizualiarProdutos = venda.getProdutos();
				System.out.println("     Produto: " + vizualiarProdutos[i].getNome());
				System.out.println("     Peso: " + vizualiarProdutos[i].getPeso() + "kg");
				System.out.println("     Valor: R$" + vizualiarProdutos[i].getValor());
			}
		}
	}

}
