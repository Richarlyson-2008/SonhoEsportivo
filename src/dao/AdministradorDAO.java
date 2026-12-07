/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexao.Conexao;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author WIN11 ULTIMATE GAMER
 */
public class AdministradorDAO {
    public boolean nomeExiste(String nome) {

        Conexao conexao = new Conexao();

        if (!conexao.conectar()) {
            return false;
        }

        String sql = "SELECT nome FROM administrador WHERE nome = ?";

        try {
            PreparedStatement stmt =
                    conexao.getConexao().prepareStatement(sql);

            stmt.setString(1, nome);

            ResultSet rs = stmt.executeQuery();

            boolean existe = rs.next();

            rs.close();
            stmt.close();

            return existe;

        } catch (SQLException e) {
            System.out.println("Erro: " + e.getMessage());
            return false;

        } finally {
            conexao.desconectar();
        }
    }

    public boolean cadastrar(String nome, String senha) {

        Conexao conexao = new Conexao();

        if (!conexao.conectar()) {
            return false;
        }

        String sql = "INSERT INTO administrador (nome, senha) VALUES (?, ?)";

        try {
            PreparedStatement stmt =
                    conexao.getConexao().prepareStatement(sql);

            stmt.setString(1, nome);
            stmt.setString(2, senha);

            stmt.executeUpdate();

            stmt.close();

            return true;

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar: " + e.getMessage());
            return false;

        } finally {
            conexao.desconectar();
        }
    }
    public boolean autenticar(String nome, String senha) {

    Conexao conexao = new Conexao();

    if (!conexao.conectar()) {
        return false;
    }

    String sql = "SELECT * FROM administrador WHERE nome = ? AND senha = ?";

    try {
        PreparedStatement stmt =
                conexao.getConexao().prepareStatement(sql);

        stmt.setString(1, nome);
        stmt.setString(2, senha);

        ResultSet rs = stmt.executeQuery();

        boolean autenticado = rs.next();

        rs.close();
        stmt.close();

        return autenticado;

    } catch (SQLException e) {
        System.out.println("Erro: " + e.getMessage());
        return false;

    } finally {
        conexao.desconectar();
    }
}
}
