package br.edu.insper.desagil.aps3.listened;

public class Video {
    private int indice;
    private int duracao;
    private String titulo;

    public Video(int indice, int duracao) {
        this.indice = indice;
        this.duracao = duracao;
        this.titulo = "";
    }

    public int getIndice() {
        return indice;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String desccricao(){
        String s = "";
        int minutos = duracao / 60;
        int segundos = duracao % 60;

        if (titulo.isEmpty()){
            s = "[sem título]";
        } else{
            s = titulo;
        }
        if (segundos < 10){
            s += " (" + minutos + ":" + "0" + segundos + ")";
        } else {
            s += " (" + minutos + ":" + segundos + ")";
        }
        return s;
    }
}
