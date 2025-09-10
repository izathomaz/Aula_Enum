package aula_enum;

public class PrincipalCarros {

	public static void main(String[] args) {
		for (CarroEnum recebeMarcaCarro : CarroEnum.values()) {
			System.out.println("A marca do seu carro é: " + recebeMarcaCarro);
		}

	}

}
