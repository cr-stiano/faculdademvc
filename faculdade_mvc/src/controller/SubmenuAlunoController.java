package controller;
import view.SubmenuView;
import java.util.Scanner;

public class SubmenuAlunoController {

    public static void GerenciaSubmenuAluno(String value) {

        Scanner scan = new Scanner(System.in);
        int opcao = -1;

        do {
            SubmenuView.ImprimeSubmenu(value);
            opcao = scan.nextInt();
            switch (opcao) {
                case 1 -> AlunoController.Cadastrar();
                case 2 -> AlunoController.Consultar();
                case 3 -> AlunoController.Remover();
                case 4 -> AlunoController.Atualizar();
            }
        } while(opcao != 5);
    }
}
