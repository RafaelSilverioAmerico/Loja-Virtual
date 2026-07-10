import java.util.*;

class Carrinho {
	
	private ArrayList<Produto> carrinho = new ArrayList<>();

	public void adicionarProduto(Produto produto) {

		carrinho.add(produto);
	}

	public void removerProduto(String nome) {

		for (Produto p : carrinho) {

			if (p.getNome().equals(nome)) {

				carrinho.remove(p);
				break;
			}
		}
	}

	public void listarCarrinho() {

        for (Produto p : carrinho) {

        	System.out.println(p);
        }
	}

	public double calcularTotal() {

		double total = 0;

		for (Produto p : carrinho) {

			total += p.getPreco();
		}

		return total;
	}

}