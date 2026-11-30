package br.edu.insper.desagil.aps3.listened;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public class Perfil {
    private Pessoa pessoa;
    private HashMap<Integer, Boolean> interacoes;

    public Perfil(Pessoa pessoa) {
        this.pessoa = pessoa;
        this.interacoes = new HashMap<>();
    }

    public Pessoa getPessoa() {
        return pessoa;
    }

    public void ama(Video video){
        interacoes.put(video.getIndice(), true);
    }

    public void odeia(Video video){
        interacoes.put(video.getIndice(), false);
    }

    public int total(){
        return interacoes.size();
    }

    public List<Integer> amados(){
        List<Integer> listaAmados = new ArrayList<>();
        for (Integer k : interacoes.keySet()){
            if (interacoes.get(k)){
                listaAmados.add(k);
            }
        }
        Collections.sort(listaAmados);
        return listaAmados;
    }

    public List<Integer> odiados(){
        List<Integer> listaOdiados = new ArrayList<>();
        for (Integer k : interacoes.keySet()){
            if (!interacoes.get(k)){
                listaOdiados.add(k);
            }
        }
        Collections.sort(listaOdiados);
        return listaOdiados;
    }
}
