package aula_enum;

public class Principal_mes {

	public static void main(String[] args) {

		for (Enum_Mes recebeMes : Enum_Mes.values()) {
			System.out.println("O mês é: " + recebeMes);
		}

	}

}
