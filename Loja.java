import java.util.*;

class Loja {
	
	private ArrayList<Produto> produtos = new ArrayList<>();

	public void cadastrarProduto(Produto produto) {

		produtos.add(produto);
	}

	public void listarProdutos() {

		for (Produto p : produtos) {

			System.out.println(p);
		}
	}

	public Produto buscarProduto(String nome) {

		for (Produto p : produtos) {

			if (p.getNome().equals(nome)) {

				return p;
			}
		}

		return null;
	}

}