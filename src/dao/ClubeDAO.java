/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import beans.Clube;
import conexao.Conexao;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author WIN11 ULTIMATE GAMER
 */
public class ClubeDAO {
    public boolean cadastrar(Clube clube) {

        Conexao conexao = new Conexao();

        if (!conexao.conectar()) {
            return false;
        }

        String sql = "INSERT INTO Clube "
                + "(Nome, Estado, Cidade, Esporte, Senha) "
                + "VALUES (?, ?, ?, ?, ?)";

        try {

            PreparedStatement stmt =
                    conexao.getConexao().prepareStatement(sql);

            stmt.setString(1, clube.getNome());
            stmt.setString(2, clube.getEstado());
            stmt.setString(3, clube.getCidade());
            stmt.setString(4, clube.getEsporte());
            stmt.setString(5, clube.getSenha());

            stmt.executeUpdate();

            stmt.close();

            return true;

        } catch (SQLException e) {

            System.out.println("Erro ao cadastrar clube: "
                    + e.getMessage());

            return false;

        } finally {
            conexao.desconectar();
        }
    }

    public Clube autenticar(String nome, String senha) {

        Conexao conexao = new Conexao();

        if (!conexao.conectar()) {
            return null;
        }

        String sql = "SELECT * FROM Clube "
                + "WHERE Nome = ? AND Senha = ?";

        try {

            PreparedStatement stmt =
                    conexao.getConexao().prepareStatement(sql);

            stmt.setString(1, nome);
            stmt.setString(2, senha);

            ResultSet rs = stmt.executeQuery();

            Clube clube = null;

            if (rs.next()) {

                clube = new Clube();

                clube.setId(rs.getInt("Id"));
                clube.setNome(rs.getString("Nome"));
                clube.setEstado(rs.getString("Estado"));
                clube.setCidade(rs.getString("Cidade"));
                clube.setEsporte(rs.getString("Esporte"));
                clube.setSenha(rs.getString("Senha"));
            }

            rs.close();
            stmt.close();

            return clube;

        } catch (SQLException e) {

            System.out.println("Erro ao autenticar clube: "
                    + e.getMessage());

            return null;

        } finally {
            conexao.desconectar();
        }
    }
}
