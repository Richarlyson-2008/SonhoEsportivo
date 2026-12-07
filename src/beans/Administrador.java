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
public class Administrador implements Serializable{
    private int Id;
    private String Nome;
    private String Senha;
    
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
            
                public String getSenha() {
                    return Senha;
                }
            
                public void setSenha(String Senha) {
                    this.Senha = Senha;
                }
}
