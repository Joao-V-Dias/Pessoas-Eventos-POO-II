/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.joao.aulapooii.dao;

import com.joao.aulapooii.objetos.Pessoa;
import com.joao.aulapooii.util.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author IFTM
 */
public class PessoaDAO {
    private Connection conn;

    public PessoaDAO() {
        conn = new Conexao().conectar();
    }
    
    public Pessoa salvar(Pessoa p){
        try{
            PreparedStatement stmt = conn.prepareStatement("INSERT INTO pessoa "
                    + "(nome, email) VALUES (?, ?)", 
                    Statement.RETURN_GENERATED_KEYS);
            stmt.setString(1, p.getNome());
            stmt.setString(2, p.getEmail());
            stmt.executeUpdate();
            ResultSet rs = stmt.getGeneratedKeys(); 
            while(rs.next()){
                p.setId(rs.getInt(1));
            }
            rs.close();
            stmt.close();
        }catch(SQLException e){
            e.printStackTrace();
        }
        return p;
    }
    
    public List<Pessoa> buscarTodos(){
        List<Pessoa> pessoas = new ArrayList<>();
        try{
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM pessoas", 
                    Statement.RETURN_GENERATED_KEYS);
            ResultSet rs = stmt.getGeneratedKeys();
            stmt.executeQuery();
            while(rs.next()){
                pessoas.add(buscar(rs));
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
        return pessoas;
    }
    
    public Pessoa buscarPessoa(String nome){
        Pessoa p = new Pessoa();
        try{
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM "
                    + "pessoas WHERE nome ILIKE = ?", 
                    Statement.RETURN_GENERATED_KEYS);
            stmt.setString(1, nome);
            stmt.executeQuery();
            ResultSet rs = stmt.getGeneratedKeys();
            while(rs.next()){
                p = buscar(rs);
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
        return p;
    }
    
    private Pessoa buscar(ResultSet rs) throws SQLException{
        Pessoa result = new Pessoa();
        result.setId(rs.getInt("id"));
        result.setNome(rs.getString("nome"));
        result.setEmail(rs.getString("email"));
        return result;
    }
    
    public void deletar(int id){
        try{
            PreparedStatement stmt = conn.prepareStatement("DELETE FROM pessoa "
                    + "WHERE id = ?");
            stmt.setInt(1, id);
            stmt.executeUpdate();
            stmt.close();
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
}
