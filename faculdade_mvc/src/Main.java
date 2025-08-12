import controller.MenuController;
import dao.AlunoDAO;
import dao.CursoDAO;
import dao.DisciplinaDAO;
import database.DatabaseConnection;
import view.MenuView;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        DatabaseConnection.getConnection();
        CursoDAO.criar();
        DisciplinaDAO.criar();
        AlunoDAO.criar();
        MenuController.GerenciaMenu();
    }
}