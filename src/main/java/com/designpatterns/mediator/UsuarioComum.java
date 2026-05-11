package com.designpatterns.mediator;

import java.util.ArrayList;
import java.util.List;

public class UsuarioComum extends Usuario {
    List<String> mensagensRecebidas;

    public UsuarioComum(ISalaDeChat iSalaDeChat, String nome) {
        super(iSalaDeChat, nome);
        this.mensagensRecebidas = new ArrayList<>();
    }

    @Override
    public void receber(Usuario remetente, String conteudo) {
        mensagensRecebidas.add(remetente.getNome() + ": " + conteudo);
    }

    public List<String> getMensagensRecebidas() {
        return mensagensRecebidas;
    }
}
