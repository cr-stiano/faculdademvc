package view;

import model.Curso;
import model.Disciplina;

import java.util.List;

public class DisciplinaView {

    public static void Nome() {
        System.out.print("\nInforme o nome da disciplina: ");
    }

    public static void CargaHoraria() {
        System.out.print("Informe a carga horária: ");
    }

    public static void Curso(List<Curso> cursos) {
        System.out.println("Informe o curso referente à disciplina: ");
        for (Curso curso : cursos)
            System.out.println(curso.getCodigo() + ". " + curso.getNome());
    }

    public static void ImprimeDados(Disciplina disciplina) {
        System.out.println("Nome: " + disciplina.getNome());
        System.out.println("Carga horária: " + disciplina.getCargaHoraria());
        System.out.println("Curso: " + disciplina.getCurso().getNome());
    }

    public static void SolicitaCodigo() {
        System.out.print("\nInforme o código da disciplina: ");
    }

    public static void StatusDisciplina(Disciplina disciplina, String status) {
        System.out.println("Disciplina " + disciplina.getNome() + " " + status + ".");
    }

    public static void DiscNaoEncontrada() {
        System.out.println("Disciplina não encontrada.");
    }
}
