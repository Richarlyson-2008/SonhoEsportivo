/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import beans.Olheiro;
import conexao.Conexao;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Types;

/**
 *
 * @author WIN11 ULTIMATE GAMER
 */
public class OlheiroDAO {
    public boolean cadastrar(Olheiro olheiro) {

        Conexao conexao = new Conexao();

        if (!conexao.conectar()) {
            return false;
        }

        String sql = "INSERT INTO Olheiro "
                + "(Nome, Idade, Esporte, ClubeID) "
                + "VALUES (?, ?, ?, ?)";

        try {

            PreparedStatement stmt =
                    conexao.getConexao().prepareStatement(sql);

            stmt.setString(1, olheiro.getNome());
            stmt.setInt(2, olheiro.getIdade());
            stmt.setString(3, olheiro.getEsporte());

            if (olheiro.getClubeID() > 0) {
                stmt.setInt(4, olheiro.getClubeID());
            } else {
                stmt.setNull(4, Types.INTEGER);
            }

            stmt.executeUpdate();

            stmt.close();

            return true;

        } catch (SQLException e) {

            System.out.println("Erro ao cadastrar olheiro: "
                    + e.getMessage());

            return false;

        } finally {
            conexao.desconectar();
        }
    }
}
