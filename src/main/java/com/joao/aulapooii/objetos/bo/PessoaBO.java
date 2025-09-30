/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.joao.aulapooii.objetos.bo;

import com.joao.aulapooii.dao.PessoaDAO;
import com.joao.aulapooii.objetos.Pessoa;
import java.util.List;

/**
 *
 * @author IFTM
 */
public class PessoaBO {
    private PessoaDAO pDAO;

    public PessoaBO() {
        pDAO = new PessoaDAO();
    }
    
    public Pessoa salvar(Pessoa p){
        return pDAO.salvar(p);
    }
    
    public List<Pessoa> buscarTodos(){
        return pDAO.buscarTodos();
    }
    
    public void deletar(int id){
        pDAO.deletar(id);
    }
}
