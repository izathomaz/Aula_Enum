package aula_enum;

public class OrincipalDisciplina {

	public static void main(String[] args) {
		for (DisciplinaEnum recebeDisciplina : DisciplinaEnum.values()) {
			System.out.println("Essa disciplina é: " + recebeDisciplina);
		}

	}

}
