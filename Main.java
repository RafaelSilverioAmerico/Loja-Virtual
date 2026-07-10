import java.util.Scanner;

public class Main {
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		Loja loja = new Loja();
		Carrinho carrinho = new Carrinho();

		int opcao = 0;

		while (opcao != 7) {

			System.out.println("1 - Cadastrar produto");
			System.out.println("2 - Listar produto");
			System.out.println("3 - Adicionar ao carrinho ");
			System.out.println("4 - Remover do carrinho ");
			System.out.println("5 - Listar carrinho ");
			System.out.println("6 - Total da compra ");
			System.out.println("7 - Sair");
			System.out.println();
			System.out.println("Escolha uma opção: ");
			opcao = scan.nextInt();

			switch(opcao) {
			case 1:

				scan.nextLine();

				System.out.print("Nome do produto: ");
				String nome = scan.nextLine();

				System.out.print("Preço do produto: ");
				double preco = scan.nextDouble();

				System.out.print("Quantidade do estoque: ");
				int estoque = scan.nextInt();

				Produto produto = new Produto(nome, preco, estoque);
				loja.cadastrarProduto(produto);

				System.out.println("Produto cadastrado com sucesso! ");
				break;

			case 2:

				loja.listarProdutos();
				break;

			case 3:

				scan.nextLine();

				System.out.println("Digite o nome do produto: ");
				String nomeProduto = scan.nextLine();

				Produto produtoEncontrado = loja.buscarProduto(nomeProduto);

				if (produtoEncontrado != null) {
					carrinho.adicionarProduto(produtoEncontrado);
					System.out.println("Produto adicionado ao carrinho!");
				}
				else {
					System.out.println("Produto não encontrado!");
				}
				break;

			case 4:

				scan.nextLine();

				System.out.println("Digite o nome para ser removido: ");
				String remover = scan.nextLine();

				carrinho.removerProduto(remover);
				break;

			case 5:

                carrinho.listarCarrinho();
				break;

			case 6:

				double total = carrinho.calcularTotal();
				System.out.println("Total da compra: R$ " + total);
				break;

			case 7:

				System.out.println("Saindo do aplicativo... ");
				break;

			default:
				System.out.println("Numeros invalidos! ");
			}
		}
		scan.close();
	}
}