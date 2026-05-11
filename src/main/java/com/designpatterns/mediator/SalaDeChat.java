package com.designpatterns.mediator;

import java.util.ArrayList;
import java.util.List;

public class SalaDeChat implements ISalaDeChat {
    String nome;
    List<Usuario> usuarios;

    public SalaDeChat(String nome) {
        this.nome = nome;
        this.usuarios = new ArrayList<>();
    }

    @Override
    public void registrar(Usuario usuario) {
        usuarios.add(usuario);
    }

    @Override
    public void enviarMensagem(Usuario remetente, String conteudo) {
        for (Usuario usuario : usuarios) {
            if (usuario != remetente) {
                usuario.receber(remetente, conteudo);
            }
        }
    }

    public int getQuantidadeUsuarios() {
        return usuarios.size();
    }
}
