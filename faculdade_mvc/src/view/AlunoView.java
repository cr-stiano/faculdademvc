package view;

import controller.AlunoController;
import dao.AlunoDAO;
import dao.DisciplinaDAO;
import model.Aluno;
import model.Curso;
import model.Disciplina;

import java.util.List;

public class AlunoView {

    public static void Nome() {
        System.out.print("\nInforme o nome do aluno: ");
    }

    public static void Idade() {
        System.out.print("Informe a idade: ");
    }

    public static void Curso(List<Curso> cursos) {
        System.out.println("Informe o curso: ");
        for (Curso curso : cursos)
            System.out.println(curso.getCodigo() + ". " + curso.getNome());
    }

    public static void SolicitaMatricula() {
        System.out.print("\nInforme a matrícula do aluno: ");
    }

    public static void ImprimeDados(Aluno aluno) {
        System.out.println("Nome: " + aluno.getNome());
        System.out.println("Idade: " + aluno.getIdade());
        if (aluno.getCurso() != null) {
            System.out.println("Curso: " + aluno.getCurso().getNome());
            System.out.println("Disciplinas: ");
            for (Disciplina disciplina : DisciplinaDAO.getAll(aluno.getCurso().getCodigo()))
                System.out.println(disciplina.getNome());
        } else
            System.out.println("Curso: (sem curso)");
        System.out.println("Matrícula: " + aluno.getMatricula());
    }

    public static void StatusAluno(Aluno aluno, String status) {
        System.out.println("Aluno " + aluno.getNome() + " " + status + ".");
    }

    public static void AlunoNaoEncontrado() {
        System.out.println("Aluno não encontrado.");
    }
}
