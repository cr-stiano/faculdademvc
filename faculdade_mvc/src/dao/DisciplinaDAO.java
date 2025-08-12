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

public class DisciplinaDAO {

    public static List<Disciplina> getAll(int codigo) {
        String sql = "SELECT * FROM disciplinas WHERE cod_curso = ?";
        List<Disciplina> disciplinas = new ArrayList<>();

        try (PreparedStatement stmt = DatabaseConnection.getConnection().prepareStatement(sql)) {
            stmt.setInt(1, codigo);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    int codCurso = rs.getInt("cod_curso");
                    Curso curso = CursoDAO.get(codCurso);
                    Disciplina disciplina = new Disciplina(
                            rs.getInt("codigo"),
                            rs.getString("nome"),
                            rs.getDouble("carga_horaria"),
                            curso
                    );
                    disciplinas.add(disciplina);
                }
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar disciplinas: " + e.getMessage());
            throw new RuntimeException("Erro ao buscar disciplinas por curso", e);
        }

        return disciplinas;
    }

    public static void insert(Disciplina disciplina, Curso curso) {
        String sql = "INSERT INTO disciplinas (codigo, nome, carga_horaria, cod_curso) VALUES (?, ?, ?, ?)";

        try (PreparedStatement stmt = DatabaseConnection.getConnection().prepareStatement(sql)) {

            stmt.setInt(1, disciplina.getCodigo());
            stmt.setString(2, disciplina.getNome());
            stmt.setDouble(3, disciplina.getCargaHoraria());
            stmt.setInt(4, disciplina.getCurso().getCodigo());
            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar disciplina: " + e.getMessage());
            throw new RuntimeException("Erro ao cadastrar disciplina no banco de dados", e);
        }
    }

    public static void remove(int codigo) {
        String sql = "DELETE FROM disciplinas WHERE codigo = ?";

        try (PreparedStatement stmt = DatabaseConnection.getConnection().prepareStatement(sql)) {

            stmt.setInt(1, codigo);
            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Erro ao remover disciplina: " + e.getMessage());
            throw new RuntimeException("Erro ao remover disciplina do banco de dados", e);
        }
    }

    public static Disciplina get(int codigo) {
        String sql = "SELECT * FROM disciplinas WHERE codigo = ?";
        Optional<Disciplina> disciplina = Optional.empty();

        try (PreparedStatement stmt = DatabaseConnection.getConnection().prepareStatement(sql)) {

            stmt.setInt(1, codigo);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    int codCurso = rs.getInt("cod_curso");
                    Curso curso = CursoDAO.get(codCurso);
                    // Cria o objeto Disciplina a partir dos dados retornados
                    disciplina = Optional.of(new Disciplina(
                            rs.getInt("codigo"),
                            rs.getString("nome"),
                            rs.getDouble("carga_horaria"),
                            curso
                    ));
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro ao consultar disciplina: " + e.getMessage());
            throw new RuntimeException("Erro ao consultar disciplina no banco de dados", e);
        }

        return disciplina.orElse(null);
    }

    public static void criar() {
        String sqlCreateTable = """
            CREATE TABLE IF NOT EXISTS disciplinas (
                codigo INT PRIMARY KEY,
                nome VARCHAR(100) NOT NULL,
                carga_horaria DOUBLE NOT NULL,
                cod_curso INT,
                FOREIGN KEY (cod_curso) REFERENCES cursos(codigo)
            );
        """;

        try (Statement stmt = DatabaseConnection.getConnection().createStatement()) {

            stmt.executeUpdate(sqlCreateTable);
            System.out.println("Tabela 'disciplinas' criada com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao criar a tabela: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void atualizarDisciplina(Disciplina disciplina) {
        String sql = "UPDATE disciplinas SET nome = ?, carga_horaria = ?, cod_curso = ? WHERE codigo = ?";

        try (PreparedStatement stmt = DatabaseConnection.getConnection().prepareStatement(sql)) {
            stmt.setString(1, disciplina.getNome());
            stmt.setDouble(2, disciplina.getCargaHoraria());
            stmt.setInt(3, disciplina.getCurso().getCodigo());
            stmt.setInt(4, disciplina.getCodigo());
            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar disciplina: " + e.getMessage());
            throw new RuntimeException("Erro ao atualizar disciplina no banco de dados", e);
        }
    }
    public static int getMaiorCodigo() {
        String sql = "SELECT MAX(codigo) AS maior FROM disciplinas";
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
