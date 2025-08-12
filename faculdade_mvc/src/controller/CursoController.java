package controller;
import dao.AlunoDAO;
import dao.CursoDAO;
import dao.DisciplinaDAO;
import model.Curso;
import model.Disciplina;
import view.CursoView;
import view.DisciplinaView;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CursoController {

    static int codigo = 0;

    public static Curso getCurso(int codigo) {
        return CursoDAO.get(codigo);
    }

    public static void Cadastrar() {
        int cod = CursoDAO.getMaiorCodigo();
        Scanner scan = new Scanner(System.in);

        CursoView.Nome();
        String nome = scan.nextLine();

        CursoView.Turno();
        String turno = scan.next();
        char t = turno.charAt(0);

        List<Disciplina> disciplinas = new ArrayList<>();

        Curso curso = new Curso(++cod, nome.toUpperCase(), Character.toUpperCase(t), disciplinas);
        CursoDAO.insert(curso);
        CursoView.StatusCurso(curso, "cadastrado");
    }

    public static void Consultar() {
        Scanner scan = new Scanner(System.in);

        CursoView.SolicitaCodigo();
        int codigo = scan.nextInt();

        if (CursoDAO.get(codigo) != null) {
            Curso curso = CursoDAO.get(codigo);
            CursoView.ImprimeDados(curso, codigo);
        } else
            CursoView.CursoNaoEncontrado();
    }

    public static void Remover() {
        Scanner scan = new Scanner(System.in);

        CursoView.SolicitaCodigo();
        int codigo = scan.nextInt();

        if (CursoDAO.get(codigo) != null) {
            Curso curso = CursoDAO.get(codigo);
            AlunoDAO.atualizarCursoAluno(curso);
            CursoDAO.remove(codigo);
            CursoView.StatusCurso(curso, "removido");
            for (Disciplina disciplina : DisciplinaDAO.getAll(codigo)) {
                DisciplinaDAO.remove(disciplina.getCodigo());
                DisciplinaView.StatusDisciplina(disciplina, "removida");
            }

        } else
            CursoView.CursoNaoEncontrado();
    }

    public static void Atualizar() {
        Scanner scan = new Scanner(System.in);

        CursoView.SolicitaCodigo();
        int codigo = scan.nextInt();
        Curso curso = CursoDAO.get(codigo);

        if (curso != null) {
            scan.nextLine();
            CursoView.Nome();
            String nome = scan.nextLine();
            CursoView.Turno();
            String turno = scan.next();
            char t = turno.charAt(0);

            curso.setNome(nome.toUpperCase());
            curso.setTurno(Character.toUpperCase(t));
            CursoDAO.atualizarCurso(curso);

            CursoView.StatusCurso(curso, "atualizado");
        } else
            CursoView.CursoNaoEncontrado();
    }

    public static int NewCodigo() {
        return ++codigo;
    }
}
