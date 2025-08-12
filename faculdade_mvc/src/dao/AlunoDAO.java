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

public class AlunoDAO {

    public static void insert(Aluno aluno, Curso curso) {
        String sql = "INSERT INTO alunos (matricula, nome, idade, cod_curso) VALUES (?, ?, ?, ?)";

        try (PreparedStatement stmt = DatabaseConnection.getConnection().prepareStatement(sql)) {

            stmt.setInt(1, aluno.getMatricula());
            stmt.setString(2, aluno.getNome());
            stmt.setInt(3, aluno.getIdade());
            stmt.setInt(4, curso.getCodigo());
            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar aluno: " + e.getMessage());
            throw new RuntimeException("Erro ao cadastrar aluno no banco de dados", e);
        }
    }

    public static void remove(int matricula) {
        String sql = "DELETE FROM alunos WHERE matricula = ?";

        try (PreparedStatement stmt = DatabaseConnection.getConnection().prepareStatement(sql)) {

            stmt.setInt(1, matricula);
            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Erro ao remover aluno: " + e.getMessage());
            throw new RuntimeException("Erro ao remover aluno do banco de dados", e);
        }
    }

    public static Aluno get(int matricula) {
        String sql = "SELECT * FROM alunos WHERE matricula = ?";
        Optional<Aluno> aluno = Optional.empty();

        try (PreparedStatement stmt = DatabaseConnection.getConnection().prepareStatement(sql)) {

            stmt.setInt(1, matricula);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    int codCurso = rs.getInt("cod_curso");
                    Curso curso = CursoDAO.get(codCurso);
                    // Cria o objeto Aluno a partir dos dados retornados
                    aluno = Optional.of(new Aluno(
                            rs.getInt("matricula"),
                            rs.getString("nome"),
                            rs.getInt("idade"),
                            curso
                    ));
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro ao consultar aluno: " + e.getMessage());
            throw new RuntimeException("Erro ao consultar aluno no banco de dados", e);
        }

        return aluno.orElse(null);
    }

    public static void criar() {
        String sqlCreateTable = """
            CREATE TABLE IF NOT EXISTS alunos (
                matricula INT PRIMARY KEY,
                nome VARCHAR(100) NOT NULL,
                idade INT NOT NULL,
                cod_curso INT,
                FOREIGN KEY (cod_curso) REFERENCES cursos(codigo)
            );
        """;

        try (Statement stmt = DatabaseConnection.getConnection().createStatement()) {

            stmt.executeUpdate(sqlCreateTable);
            System.out.println("Tabela 'alunos' criada com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao criar a tabela: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void atualizarAluno(Aluno aluno) {
        String sql = "UPDATE alunos SET nome = ?, idade = ?, cod_curso = ? WHERE matricula = ?";

        try (PreparedStatement stmt = DatabaseConnection.getConnection().prepareStatement(sql)) {
            stmt.setString(1, aluno.getNome());
            stmt.setInt(2, aluno.getIdade());
            stmt.setInt(3, aluno.getCurso().getCodigo());
            stmt.setInt(4, aluno.getMatricula());
            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar aluno: " + e.getMessage());
            throw new RuntimeException("Erro ao atualizar aluno no banco de dados", e);
        }
    }
    public static void atualizarCursoAluno(Curso curso) {
        String sql = "UPDATE alunos SET cod_curso = NULL WHERE cod_curso = ?";

        try (PreparedStatement stmt = DatabaseConnection.getConnection().prepareStatement(sql)) {
            stmt.setInt(1, curso.getCodigo());
            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar alunos: " + e.getMessage());
            throw new RuntimeException("Erro ao atualizar aluno no banco de dados", e);
        }
    }

    public static int getMaiorMatricula() {
        String sql = "SELECT MAX(matricula) AS maior FROM alunos";
        int maior = 0;

        try (PreparedStatement stmt = DatabaseConnection.getConnection().prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                maior = rs.getInt("maior");
            }

        } catch (SQLException e) {
            System.out.println("Erro ao buscar maior matrícula: " + e.getMessage());
            throw new RuntimeException("Erro ao buscar maior matrícula no banco de dados", e);
        }

        return maior;
    }
}
