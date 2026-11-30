package br.edu.insper.desagil.aps3.listened;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class PerfilTest {
    private Pessoa pessoa;
    private Perfil perfil;
    private Video video1;
    private Video video2;

    List<Integer> interacoes = List.of(0,1,2);

    @BeforeEach
    void setUp(){
        pessoa = new Pessoa("artur", "123", 20);
        perfil = new Perfil(pessoa);
        video1 = new Video(1, 5);
        video2 = new Video(2, 25);
    }

    @Test
    void constroi(){
        assertEquals(0, perfil.total());
        assertEquals(List.of(), perfil.amados());
        assertEquals(List.of(), perfil.odiados());
    }

    @Test
    void ama(){
        perfil.ama(video1);
        assertEquals(1, perfil.total());
        assertEquals(List.of(1), perfil.amados());
        assertEquals(List.of(), perfil.odiados());
    }

    @Test
    void amaAma(){
        perfil.ama(video1);
        perfil.ama(video2);
        assertEquals(2, perfil.total());
        assertEquals(List.of(1, 2), perfil.amados());
        assertEquals(List.of(), perfil.odiados());
    }

    @Test
    void amaOdeia(){
        perfil.ama(video1);
        perfil.odeia(video2);
        assertEquals(2, perfil.total());
        assertEquals(List.of(1), perfil.amados());
        assertEquals(List.of(2), perfil.odiados());
    }

    @Test
    void odeia(){
        perfil.odeia(video1);
        assertEquals(1, perfil.total());
        assertEquals(List.of(), perfil.amados());
        assertEquals(List.of(1), perfil.odiados());
    }

    @Test
    void odeiaAma(){
        perfil.odeia(video1);
        perfil.ama(video2);
        assertEquals(2, perfil.total());
        assertEquals(List.of(2), perfil.amados());
        assertEquals(List.of(1), perfil.odiados());
    }

    @Test
    void odeiaOdeia(){
        perfil.odeia(video1);
        perfil.odeia(video2);
        assertEquals(2, perfil.total());
        assertEquals(List.of(), perfil.amados());
        assertEquals(List.of(1, 2), perfil.odiados());
    }
}
