package controller;
import dao.AlunoDAO;
import dao.CursoDAO;
import model.Aluno;
import model.Curso;
import view.AlunoView;
import view.CursoView;

import java.util.Optional;
import java.util.Scanner;

public class AlunoController {

    static int matricula = 0;

    public static Aluno getAluno(int mat) {
        return AlunoDAO.get(mat);
    }

    public static void Cadastrar() {
        int mat = AlunoDAO.getMaiorMatricula();

        if (!CursoDAO.getAll().isEmpty()) {
            Scanner scan = new Scanner(System.in);
            AlunoView.Nome();
            String nome = scan.nextLine();

            AlunoView.Idade();
            int idade = scan.nextInt();

            AlunoView.Curso(CursoDAO.getAll());
            int codigo = scan.nextInt();
            Curso curso = CursoController.getCurso(codigo);

            Aluno aluno = new Aluno(++mat, nome.toUpperCase(), idade, curso);
            AlunoDAO.insert(aluno, curso);
            AlunoView.StatusAluno(aluno, "cadastrado");
        } else
            CursoView.AvisoCurso();
    }

    public static void Consultar() {
        Scanner scan = new Scanner(System.in);

        AlunoView.SolicitaMatricula();
        int matricula = scan.nextInt();

        if (AlunoDAO.get(matricula) != null) {
            Aluno aluno = AlunoDAO.get(matricula);
            AlunoView.ImprimeDados(aluno);
        } else
            AlunoView.AlunoNaoEncontrado();
    }

    public static void Remover() {
        Scanner scan = new Scanner(System.in);

        AlunoView.SolicitaMatricula();
        int matricula = scan.nextInt();

        if (AlunoDAO.get(matricula) != null) {
            Aluno aluno = AlunoDAO.get(matricula);
            AlunoDAO.remove(matricula);
            AlunoView.StatusAluno(aluno, "removido");
        } else
            AlunoView.AlunoNaoEncontrado();
    }

    public static void Atualizar() {
        Scanner scan = new Scanner(System.in);

        AlunoView.SolicitaMatricula();
        int matricula = scan.nextInt();

        Aluno aluno = AlunoDAO.get(matricula);

        if (aluno != null) {
            AlunoView.Nome();
            String nome = scan.nextLine();
            AlunoView.Idade();
            int idade = scan.nextInt();
            AlunoView.Curso(CursoDAO.getAll());
            int codigo = scan.nextInt();
            Curso curso = CursoController.getCurso(codigo);

            aluno.setNome(nome.toUpperCase());
            aluno.setIdade(idade);
            aluno.setCurso(curso);
            AlunoDAO.atualizarAluno(aluno);

            AlunoView.StatusAluno(aluno, "atualizado");
        } else
            AlunoView.AlunoNaoEncontrado();
    }

    public static int NewMatricula() {
        return ++matricula;
    }
}
