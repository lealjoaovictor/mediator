package com.designpatterns.mediator;

public interface ISalaDeChat {
    void registrar(Usuario usuario);
    void enviarMensagem(Usuario remetente, String conteudo);
}
