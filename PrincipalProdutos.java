package aula_enum;

public class PrincipalProdutos {

	public static void main(String[] args) {
		for (ProdutosEnum recebeProdutos : ProdutosEnum.values()) {
			System.out.println("No seu carrinho tem: " + recebeProdutos);
		}

	}

}
