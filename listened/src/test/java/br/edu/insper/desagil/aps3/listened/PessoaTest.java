package br.edu.insper.desagil.aps3.listened;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PessoaTest {
    private Pessoa p;

    @BeforeEach
    void setUp(){
        p = new Pessoa("joao", "abc", 20);
    }

    @Test
    void constroi(){
        assertEquals("joao", p.getNome());
        assertEquals("abc", p.getChave());
        assertEquals(20, p.getIdade());
    }

    @Test
    void mudaNome(){
        p.setNome("artur");
        assertEquals("artur", p.getNome());
    }

    @Test
    void menos(){
        p.menos();
        assertEquals(19, p.getIdade());
    }

    @Test
    void mais(){
        p.mais();
        assertEquals(21, p.getIdade());
    }
}
