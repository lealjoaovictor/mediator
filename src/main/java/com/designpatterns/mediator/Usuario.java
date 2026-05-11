package com.designpatterns.mediator;

abstract class Usuario {
    ISalaDeChat iSalaDeChat;
    String nome;

    public Usuario(ISalaDeChat iSalaDeChat, String nome) {
        this.iSalaDeChat = iSalaDeChat;
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void enviar(String conteudo) {
        iSalaDeChat.enviarMensagem(this, conteudo);
    }

    public abstract void receber(Usuario remetente, String conteudo);
}
