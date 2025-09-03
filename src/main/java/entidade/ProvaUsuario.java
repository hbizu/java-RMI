package entidade;

import java.io.Serializable;

public class ProvaUsuario implements Serializable {
    private String nome;
    private String[] respostas;
    private int nota;

    public ProvaUsuario(String nome, String[] respostas) {
        this.nome = nome;
        this.respostas = respostas;
    }

    public String getNome() {
        return nome;
    }

    public String[] getRespostas() {
        return respostas;
    }

    public void setNota(int nota) {
        this.nota = nota;
    }

    public int getNota() {
        return nota;
    }
}