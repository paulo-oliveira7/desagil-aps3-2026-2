package br.edu.insper.desagil.aps3.listened;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class CombinadorTest {
    private static final double DELTA = 0.000001;
    private static final int DURACAO = 5;
    private Combinador c;
    private Perfil perfil1;
    private Perfil perfil2;
    private Video video1;
    private Video video2;
    private Video video3;

    @BeforeEach
    void setUp(){
        video1 = new Video(1, DURACAO);
        video2 = new Video(2, DURACAO);
        video3 = new Video(3, DURACAO);
        List<Perfil> perfis = new ArrayList<>();
        perfil1 = new Perfil(new Pessoa("joao", "123", 20));
        perfis.add(perfil1);
        perfil2 = new Perfil(new Pessoa("artur", "246", 29));
        perfis.add(perfil2);

        c = new Combinador(perfis);
    }

    @Test
    void perfis(){
        assertEquals(perfil1, c.perfil("123"));
        assertEquals(perfil2, c.perfil("246"));
        assertNull(c.perfil(""));
    }

    @Test
    void apenasPrimeiro(){
        perfil1.ama(video1);
        assertEquals(0.0, c.jaccard(perfil1.amados(), perfil2.amados()), DELTA);
    }

    @Test
    void apenasSegundo(){
        perfil2.ama(video1);
        assertEquals(0.0, c.jaccard(perfil1.amados(), perfil2.amados()), DELTA);
    }

    @Test
    void igual(){
        perfil1.ama(video1);
        perfil2.ama(video1);
        assertEquals(1.0, c.jaccard(perfil1.amados(), perfil2.amados()), DELTA);
    }

    @Test
    void disjunto(){
        perfil1.ama(video1);
        perfil2.ama(video2);
        assertEquals(0.0, c.jaccard(perfil1.amados(), perfil2.amados()), DELTA);
    }

    @Test
    void parcial(){
        perfil1.ama(video1);
        perfil1.ama(video3);
        perfil2.ama(video2);
        perfil2.ama(video3);
        assertEquals(0.333333, c.jaccard(perfil1.amados(), perfil2.amados()), DELTA);
    }
}
