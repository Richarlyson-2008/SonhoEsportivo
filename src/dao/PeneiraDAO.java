/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import beans.Peneira;
import conexao.Conexao;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 *
 * @author WIN11 ULTIMATE GAMER
 */
public class PeneiraDAO {
    public boolean cadastrar(Peneira peneira) {

        Conexao conexao = new Conexao();

        if (!conexao.conectar()) {
            return false;
        }

        String sql = "INSERT INTO Peneira "
                + "(Estado, Cidade, Rua, Numero, ClubeID) "
                + "VALUES (?, ?, ?, ?, ?)";

        try {

            PreparedStatement stmt =
                    conexao.getConexao().prepareStatement(sql);

            stmt.setString(1, peneira.getEstado());
            stmt.setString(2, peneira.getCidade());
            stmt.setString(3, peneira.getRua());
            stmt.setString(4, peneira.getNumero());
            stmt.setInt(5, peneira.getClubeID());

            stmt.executeUpdate();
            stmt.close();

            return true;

        } catch (SQLException e) {

            System.out.println("Erro ao cadastrar peneira: "
                    + e.getMessage());

            return false;

        } finally {

            conexao.desconectar();
        }
    }
}
