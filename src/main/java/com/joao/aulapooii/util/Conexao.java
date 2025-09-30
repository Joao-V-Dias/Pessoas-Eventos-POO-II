/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.joao.aulapooii.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author IFTM
 */
public class Conexao {
    private String drive = "org.postgresql.Driver";
    private String url =  "jdbc:postgresql://localhost:5432/bd_evento";
    private String usuario = "postgres";
    private String senha = "postgres";
    
    public Connection conectar(){
        Connection conn = null;
        try{
            Class.forName(drive);
            conn = DriverManager.getConnection(url, usuario, senha);
        }catch(SQLException e){
            e.printStackTrace();
        }catch(ClassNotFoundException e){
            e.printStackTrace();
        }
        return conn;
    }
}
