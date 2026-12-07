/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import beans.Atleta;
import conexao.Conexao;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 *
 * @author WIN11 ULTIMATE GAMER
 */
public class AtletaDAO {
     public boolean cadastrar(Atleta atleta) {

        Conexao conexao = new Conexao();

        if (!conexao.conectar()) {
            return false;
        }

        String sql = "INSERT INTO Atleta "
                + "(Nome, Idade, Esporte, Posicao) "
                + "VALUES (?, ?, ?, ?)";

        try {

            PreparedStatement stmt =
                    conexao.getConexao().prepareStatement(sql);

            stmt.setString(1, atleta.getNome());
            stmt.setInt(2, atleta.getIdade());
            stmt.setString(3, atleta.getEsporte());
            stmt.setString(4, atleta.getPosicao());

            stmt.executeUpdate();

            stmt.close();

            return true;

        } catch (SQLException e) {

            System.out.println("Erro ao cadastrar atleta: "
                    + e.getMessage());

            return false;

        } finally {
            conexao.desconectar();
        }
    }
}
