package aula_enum;

public class PrincipalMarca {

	public static void main(String[] args) {

		for (MarcaEnum recebeMarca : MarcaEnum.values()) {
			System.out.println("Está roupa é da marca: " + recebeMarca);
		}

	}

}
