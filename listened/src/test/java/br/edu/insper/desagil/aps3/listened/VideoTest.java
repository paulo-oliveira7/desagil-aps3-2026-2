package br.edu.insper.desagil.aps3.listened;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class VideoTest {
    private Video v;

    @Test
    void duracao5(){
        v = new Video(1, 5);
        assertEquals("[sem título] (0:05)", v.desccricao());
    }

    @Test
    void duracao25(){
        v = new Video(1, 25);
        assertEquals("[sem título] (0:25)", v.desccricao());
    }
    @Test
    void duracao65(){
        v = new Video(1, 65);
        assertEquals("[sem título] (1:05)", v.desccricao());
    }

    @Test
    void duracao85(){
        v = new Video(1, 85);
        assertEquals("[sem título] (1:25)", v.desccricao());
    }

    @Test
    void titulo(){
        v = new Video(1, 600);
        v.setTitulo("Algum Título");
        assertEquals("Algum Título (10:00)", v.desccricao());
    }
}
