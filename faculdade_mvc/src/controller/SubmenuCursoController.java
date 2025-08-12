package controller;
import view.SubmenuView;
import java.util.Scanner;

public class SubmenuCursoController {

    public static void GerenciaSubmenuCurso(String value) {

        Scanner scan = new Scanner(System.in);
        int opcao = -1;

        do {
            SubmenuView.ImprimeSubmenu(value);
            opcao = scan.nextInt();
            switch (opcao) {
                case 1 -> CursoController.Cadastrar();
                case 2 -> CursoController.Consultar();
                case 3 -> CursoController.Remover();
                case 4 -> CursoController.Atualizar();
            }
        } while(opcao != 5);
    }
}
