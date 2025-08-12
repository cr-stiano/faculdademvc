package controller;
import dao.CursoDAO;
import dao.DisciplinaDAO;
import model.Curso;
import model.Disciplina;
import view.AlunoView;
import view.CursoView;
import view.DisciplinaView;

import java.util.List;
import java.util.Scanner;

public class DisciplinaController {

    static int codigo = 0;

    public static void Cadastrar() {
        int cod = DisciplinaDAO.getMaiorCodigo();

        if (!CursoDAO.getAll().isEmpty()) {
            Scanner scan = new Scanner(System.in);

            DisciplinaView.Nome();
            String nome = scan.nextLine();

            DisciplinaView.CargaHoraria();
            double cargaHoraria = scan.nextDouble();

            DisciplinaView.Curso(CursoDAO.getAll());
            int codigo = scan.nextInt();
            Curso curso = CursoController.getCurso(codigo);

            Disciplina disciplina = new Disciplina(++cod, nome.toUpperCase(), cargaHoraria, curso);
            DisciplinaDAO.insert(disciplina, curso);
            DisciplinaView.StatusDisciplina(disciplina, "cadastrada");
        }
        else
            CursoView.AvisoCurso();
    }

    public static void Consultar() {
        Scanner scan = new Scanner(System.in);

        DisciplinaView.SolicitaCodigo();
        int codigo = scan.nextInt();

        if (DisciplinaDAO.get(codigo) != null) {
            Disciplina disciplina = DisciplinaDAO.get(codigo);
            DisciplinaView.ImprimeDados(disciplina);
        } else
            DisciplinaView.DiscNaoEncontrada();
    }

    public static void Remover() {
        Scanner scan = new Scanner(System.in);

        DisciplinaView.SolicitaCodigo();
        int codigo = scan.nextInt();

        if (DisciplinaDAO.get(codigo) != null) {
            Disciplina disciplina = DisciplinaDAO.get(codigo);
            Curso curso = disciplina.getCurso();
            DisciplinaDAO.remove(codigo);
            DisciplinaView.StatusDisciplina(disciplina, "removida");
        } else
            DisciplinaView.DiscNaoEncontrada();
    }

    public static void Atualizar() {
        Scanner scan = new Scanner(System.in);

        DisciplinaView.SolicitaCodigo();
        int codigo = scan.nextInt();
        Disciplina disciplina = DisciplinaDAO.get(codigo);

        if (disciplina != null) {
            scan.nextLine();

            DisciplinaView.Nome();
            String nome = scan.nextLine();

            DisciplinaView.CargaHoraria();
            int cargaHoraria = scan.nextInt();

            DisciplinaView.Curso(CursoDAO.getAll());
            int codigoCurso = scan.nextInt();

            Curso curso = CursoController.getCurso(codigoCurso);

            if (curso != null) {
                disciplina.setNome(nome.toUpperCase());
                disciplina.setCargaHoraria(cargaHoraria);
                disciplina.setCurso(curso);
                DisciplinaDAO.atualizarDisciplina(disciplina);
                DisciplinaView.StatusDisciplina(disciplina, "atualizada");

            } else
                CursoView.AvisoCurso();
        } else
            DisciplinaView.DiscNaoEncontrada();
    }

    public static int NewCodigo() {
        return ++codigo;
    }
}
