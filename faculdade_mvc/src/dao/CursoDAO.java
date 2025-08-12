package dao;
import database.DatabaseConnection;
import model.Aluno;
import model.Curso;
import model.Disciplina;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CursoDAO {

    public static List<Curso> getAll() {
        String sql = "SELECT * FROM cursos ORDER BY codigo";
        List<Curso> cursos = new ArrayList<>();

        try (PreparedStatement stmt = DatabaseConnection.getConnection().prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                int codigo = rs.getInt("codigo");
                List<Disciplina> disciplinas = DisciplinaDAO.getAll(codigo);
                Curso curso = new Curso(
                        rs.getInt("codigo"),
                        rs.getString("nome"),
                        rs.getString("turno").charAt(0),
                        disciplinas
                );
                cursos.add(curso);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao buscar cursos: " + e.getMessage());
            throw new RuntimeException("Erro ao buscar cursos no banco de dados", e);
        }

        return cursos;
    }

    public static void insert(Curso curso) {
        String sql = "INSERT INTO cursos (codigo, nome, turno) VALUES (?, ?, ?)";

        try (PreparedStatement stmt = DatabaseConnection.getConnection().prepareStatement(sql)) {

            stmt.setInt(1, curso.getCodigo());
            stmt.setString(2, curso.getNome());
            stmt.setString(3, Character.toString(curso.getTurno()));
            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar curso: " + e.getMessage());
            throw new RuntimeException("Erro ao cadastrar curso no banco de dados", e);
        }
    }

    public static void remove(int codigo) {
        String sql = "DELETE FROM cursos WHERE codigo = ?";

        try (PreparedStatement stmt = DatabaseConnection.getConnection().prepareStatement(sql)) {

            stmt.setInt(1, codigo);
            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Erro ao remover curso: " + e.getMessage());
            throw new RuntimeException("Erro ao remover curso do banco de dados", e);
        }
    }

    public static Curso get(int codigo) {
        String sql = "SELECT * FROM cursos WHERE codigo = ?";
        Optional<Curso> curso = Optional.empty();

        try (PreparedStatement stmt = DatabaseConnection.getConnection().prepareStatement(sql)) {

            stmt.setInt(1, codigo);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    List<Disciplina> disciplinas = new ArrayList<>();
                    // Cria o objeto Aluno a partir dos dados retornados
                    curso = Optional.of(new Curso(
                            rs.getInt("codigo"),
                            rs.getString("nome"),
                            rs.getString("turno").charAt(0),
                            disciplinas
                    ));
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro ao consultar curso: " + e.getMessage());
            throw new RuntimeException("Erro ao consultar curso no banco de dados", e);
        }

        return curso.orElse(null);
    }

    public static void criar() {
        String sqlCreateTable = """
            CREATE TABLE IF NOT EXISTS cursos (
                codigo INT PRIMARY KEY,
                nome VARCHAR(100) NOT NULL,
                turno VARCHAR(1) NOT NULL
            );
        """;

        try (Statement stmt = DatabaseConnection.getConnection().createStatement()) {

            stmt.executeUpdate(sqlCreateTable);
            System.out.println("Tabela 'cursos' criada com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao criar a tabela: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void atualizarCurso(Curso curso) {
        String sql = "UPDATE cursos SET nome = ?, turno = ? WHERE codigo = ?";

        try (PreparedStatement stmt = DatabaseConnection.getConnection().prepareStatement(sql)) {
            stmt.setString(1, curso.getNome());
            stmt.setString(2, Character.toString(curso.getTurno()));
            stmt.setInt(3, curso.getCodigo());
            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar curso: " + e.getMessage());
            throw new RuntimeException("Erro ao atualizar curso no banco de dados", e);
        }
    }

    public static int getMaiorCodigo() {
        String sql = "SELECT MAX(codigo) AS maior FROM cursos";
        int maior = 0;

        try (PreparedStatement stmt = DatabaseConnection.getConnection().prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                maior = rs.getInt("maior");
            }

        } catch (SQLException e) {
            System.out.println("Erro ao buscar maior código: " + e.getMessage());
            throw new RuntimeException("Erro ao buscar maior código no banco de dados", e);
        }

        return maior;
    }
}
