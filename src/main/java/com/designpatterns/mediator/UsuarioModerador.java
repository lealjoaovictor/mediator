package com.designpatterns.mediator;

import java.util.ArrayList;
import java.util.List;

public class UsuarioModerador extends Usuario {
    List<String> mensagensRecebidas;

    public UsuarioModerador(ISalaDeChat iSalaDeChat, String nome) {
        super(iSalaDeChat, nome);
        this.mensagensRecebidas = new ArrayList<>();
    }

    @Override
    public void receber(Usuario remetente, String conteudo) {
        mensagensRecebidas.add("[MOD] " + remetente.getNome() + ": " + conteudo);
    }

    public List<String> getMensagensRecebidas() {
        return mensagensRecebidas;
    }
}
