package beans;

import java.io.Serializable;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author WIN11 ULTIMATE GAMER
 */
public class Atleta implements Serializable{
    private int Id;
    private String Nome;
    private int Idade;
    private String Esporte;
    private String Posicao;

                public int getId() {
                    return Id;
                }
            
                public void setId(int Id) {
                    this.Id = Id;
                }
            
                public String getNome() {
                    return Nome;
                }
            
                public void setNome(String Nome) {
                    this.Nome = Nome;
                }
                
                public int getIdade() {
                    return Idade;
                }
            
                public void setIdade(int Idade) {
                    this.Idade = Idade;
                }
            
                public String getEsporte() {
                    return Esporte;
                }
            
                public void setEsporte(String Esporte) {
                    this.Esporte = Esporte;
                }
                
                public String getPosicao() {
                    return Posicao;
                }
            
                public void setPosicao(String Posicao) {
                    this.Posicao = Posicao;
                }    
}
