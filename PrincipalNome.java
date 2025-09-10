package aula_enum;

public class PrincipalNome {

	public static void main(String[] args) {

		for (PessoasEnum recebeNome : PessoasEnum.values()) {
			System.out.println("O nome dessa pessoa é: " + recebeNome);
		}

	}

}
