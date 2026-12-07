/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package beans;

import java.io.Serializable;

/**
 *
 * @author WIN11 ULTIMATE GAMER
 */
public class Peneira implements Serializable{
    private int Id;
    private String Estado;
    private String Cidade;
    private String Rua;
    private String Numero;
    private int ClubeID;
    
                public int getId() {
                    return Id;
                }
            
                public void setId(int Id) {
                    this.Id = Id;
                }
            
                public String getEstado() {
                    return Estado;
                }
            
                public void setEstado(String Estado) {
                    this.Estado = Estado;
                }    
                
                public String getCidade() {
                    return Cidade;
                }
            
                public void setCidade(String Cidade) {
                    this.Cidade = Cidade;
                }
                
                public String getRua() {
                    return Rua;
                }
            
                public void setRua(String Rua) {
                    this.Rua = Rua;
                }
            
                public String getNumero() {
                    return Numero;
                }
            
                public void setNumero(String Numero) {
                    this.Numero = Numero;
                }
                
                public int getClubeID() {
                    return ClubeID;
                }
            
                public void setClubeID(int ClubeID) {
                    this.ClubeID = ClubeID;
                }
}
