package br.edu.insper.desagil.aps3.listened;

import java.util.List;

public class Combinador {
    private List<Perfil> perfis;

    public Combinador(List<Perfil> perfis) {
        this.perfis = perfis;
    }

    public Perfil perfil(String chave){
        for (Perfil p : perfis){
            if (p.getPessoa().getChave().equals(chave)){
                return p;
            }
        }
        return null;
    }

    public double jaccard (List<Integer> lista1, List<Integer> lista2){
        int intersecao = 0;
        if (lista1.isEmpty() || lista2.isEmpty()){
            return 0.0;
        } else{
            for (int i : lista1){
                if (lista2.contains(i)){
                    intersecao ++;
                }
            }
            return (double) intersecao / (lista1.size() + lista2.size() - intersecao);
        }
    }

    public double nota(String chave1, String chave2){
        return jaccard(perfil(chave1).amados(), perfil(chave2).amados());
    }
}
