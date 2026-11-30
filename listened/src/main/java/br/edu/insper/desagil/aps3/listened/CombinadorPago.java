package br.edu.insper.desagil.aps3.listened;

import java.util.List;

public class CombinadorPago extends Combinador {

    public CombinadorPago(List<Perfil> perfis) {
        super(perfis);
    }

    @Override
    public double nota(String chave1, String chave2){
        return (double) (jaccard(perfil(chave1).amados(), perfil(chave2).amados()) + jaccard(perfil(chave1).odiados(), perfil(chave2).odiados()))/2;
    }
}
