package com.example;

public interface CrudDAO {
    String cadastrar(String nome);
    String excluirPorId(int id);
    String exibirPorId(int id);
    String alterar(int id, String novoNome);
    String exibirTodos();
}