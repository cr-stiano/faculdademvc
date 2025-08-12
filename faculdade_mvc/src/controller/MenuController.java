package controller;
import view.MenuView;
import java.util.Scanner;

public class MenuController {

    public static void GerenciaMenu(){

        Scanner scan = new Scanner(System.in);
        int opcao = -1;
        do {
            MenuView.ImprimeMenu();
            opcao = scan.nextInt();
            switch (opcao) {
                case 1 -> SubmenuAlunoController.GerenciaSubmenuAluno("ALUNO");
                case 2 -> SubmenuDisciplinaController.GerenciaSubmenuDisciplina("DISCIPLINA");
                case 3 -> SubmenuCursoController.GerenciaSubmenuCurso("CURSO");
            }
        } while(opcao != 4);
    }
}
