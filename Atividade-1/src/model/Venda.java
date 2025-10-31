package model;

public class Venda {

		Cliente cliente;
		Produto[] produtos;

		public Venda(Cliente cliente, Produto[] produtos) {
			this.cliente = cliente;
			this.produtos = produtos;
		}

		public Cliente getCliente() {
			return cliente;
		}

		public void setCliente(Cliente cliente) {
			this.cliente = cliente;
		}

		public Produto[] getProdutos() {
			return produtos;
		}

		public void setProdutos(Produto[] produtos) {
			this.produtos = produtos;
		}

	
}
