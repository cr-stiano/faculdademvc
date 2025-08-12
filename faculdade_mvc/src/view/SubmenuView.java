package view;

public class SubmenuView {

    public static void ImprimeSubmenu(String value) {

        System.out.println();
        System.out.println("SUBMENU " + value);
        System.out.println("-----------------------------");
        System.out.println("1. Cadastrar " + value);
        System.out.println("2. Consultar " + value);
        System.out.println("3. Remover " + value);
        System.out.println("4. Atualizar " + value);
        System.out.println("5. Voltar ao menu inicial");
        System.out.println("-----------------------------");
        System.out.print("Opção: ");
    }
}
