package view;

import dao.DisciplinaDAO;
import model.Curso;
import model.Disciplina;

public class CursoView {

    public static void Nome() {
        System.out.print("\nInforme o nome do curso: ");
    }

    public static void Turno() {
        System.out.print("Informe o turno (M/N): ");
    }
    public static void SolicitaCodigo() {
        System.out.print("\nInforme o código do curso: ");
    }

    public static void ImprimeDados(Curso curso, int codigo) {
        System.out.println("Nome: " + curso.getNome());
        System.out.println("Turno: " + curso.getTurno());
        System.out.println("Disciplinas: ");
        for (Disciplina disciplina : DisciplinaDAO.getAll(curso.getCodigo()))
            System.out.println(disciplina.getNome());
    }

    public static void StatusCurso(Curso curso, String status) {
        System.out.println("Curso " + curso.getNome() + " " + status + ".");
    }

    public static void CursoNaoEncontrado() {
        System.out.println("Curso não encontrado.");
    }

    public static void AvisoCurso() {
        System.out.println("É preciso cadastrar um curso primeiro.");
    }
}
