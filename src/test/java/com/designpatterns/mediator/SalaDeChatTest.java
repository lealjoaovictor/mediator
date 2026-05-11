package com.designpatterns.mediator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SalaDeChatTest {
    @Test
    void salaDeveIniciarSemUsuarios() {
        SalaDeChat sala = new SalaDeChat("Geral");
        assertEquals(0, sala.getQuantidadeUsuarios());
    }

    @Test
    void deveRegistrarUsuariosNaSala() {
        SalaDeChat sala = new SalaDeChat("Geral");
        UsuarioComum ana = new UsuarioComum(sala, "Ana");
        UsuarioComum bruno = new UsuarioComum(sala, "Bruno");
        sala.registrar(ana);
        sala.registrar(bruno);

        assertEquals(2, sala.getQuantidadeUsuarios());
    }

    @Test
    void mensagemEnviadaDeveChegarAosOutrosUsuarios() {
        SalaDeChat sala = new SalaDeChat("Geral");
        UsuarioComum ana = new UsuarioComum(sala, "Ana");
        UsuarioComum bruno = new UsuarioComum(sala, "Bruno");
        sala.registrar(ana);
        sala.registrar(bruno);

        ana.enviar("Oi pessoal!");

        assertEquals(1, bruno.getMensagensRecebidas().size());
        assertEquals("Ana: Oi pessoal!", bruno.getMensagensRecebidas().get(0));
    }

    @Test
    void remetenteNaoDeveReceberAPropriaMensagem() {
        SalaDeChat sala = new SalaDeChat("Geral");
        UsuarioComum ana = new UsuarioComum(sala, "Ana");
        UsuarioComum bruno = new UsuarioComum(sala, "Bruno");
        sala.registrar(ana);
        sala.registrar(bruno);

        ana.enviar("Oi pessoal!");

        assertEquals(0, ana.getMensagensRecebidas().size());
    }

    @Test
    void mensagemDeveSerDistribuidaParaTodosOsOutrosUsuarios() {
        SalaDeChat sala = new SalaDeChat("Geral");
        UsuarioComum ana = new UsuarioComum(sala, "Ana");
        UsuarioComum bruno = new UsuarioComum(sala, "Bruno");
        UsuarioComum carla = new UsuarioComum(sala, "Carla");
        sala.registrar(ana);
        sala.registrar(bruno);
        sala.registrar(carla);

        ana.enviar("Reuniao as 10h");

        assertEquals(1, bruno.getMensagensRecebidas().size());
        assertEquals(1, carla.getMensagensRecebidas().size());
        assertEquals(0, ana.getMensagensRecebidas().size());
    }

    @Test
    void moderadorDeveReceberMensagemComPrefixo() {
        SalaDeChat sala = new SalaDeChat("Geral");
        UsuarioComum ana = new UsuarioComum(sala, "Ana");
        UsuarioModerador admin = new UsuarioModerador(sala, "Admin");
        sala.registrar(ana);
        sala.registrar(admin);

        ana.enviar("Tudo bem por ai?");

        assertEquals("[MOD] Ana: Tudo bem por ai?", admin.getMensagensRecebidas().get(0));
    }

    @Test
    void diferentesTiposDeUsuarioDevemConviverNaMesmaSala() {
        SalaDeChat sala = new SalaDeChat("Geral");
        UsuarioComum ana = new UsuarioComum(sala, "Ana");
        UsuarioComum bruno = new UsuarioComum(sala, "Bruno");
        UsuarioModerador admin = new UsuarioModerador(sala, "Admin");
        sala.registrar(ana);
        sala.registrar(bruno);
        sala.registrar(admin);

        ana.enviar("Mensagem unica");

        assertTrue(bruno.getMensagensRecebidas().get(0).startsWith("Ana:"));
        assertTrue(admin.getMensagensRecebidas().get(0).startsWith("[MOD]"));
    }

    @Test
    void deveAcumularMultiplasMensagensDeRemetentesDiferentes() {
        SalaDeChat sala = new SalaDeChat("Geral");
        UsuarioComum ana = new UsuarioComum(sala, "Ana");
        UsuarioComum bruno = new UsuarioComum(sala, "Bruno");
        UsuarioComum carla = new UsuarioComum(sala, "Carla");
        sala.registrar(ana);
        sala.registrar(bruno);
        sala.registrar(carla);

        ana.enviar("Oi");
        bruno.enviar("Ola");
        carla.enviar("E ai");

        assertEquals(2, ana.getMensagensRecebidas().size());
        assertEquals(2, bruno.getMensagensRecebidas().size());
        assertEquals(2, carla.getMensagensRecebidas().size());
    }
}
