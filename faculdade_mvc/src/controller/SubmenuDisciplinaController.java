package controller;
import view.SubmenuView;
import java.util.Scanner;

public class SubmenuDisciplinaController {

    public static void GerenciaSubmenuDisciplina(String value) {

        Scanner scan = new Scanner(System.in);
        int opcao = -1;

        do {
            SubmenuView.ImprimeSubmenu(value);
            opcao = scan.nextInt();
            switch (opcao) {
                case 1 -> DisciplinaController.Cadastrar();
                case 2 -> DisciplinaController.Consultar();
                case 3 -> DisciplinaController.Remover();
                case 4 -> DisciplinaController.Atualizar();
            }
        } while(opcao != 5);
    }
}
