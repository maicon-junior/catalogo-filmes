package br.edu.univille.poo.catalogo.model;

public enum TipoTitulo {
    FILME("Filme"),
    SERIE("Série");

    private final String descricao;

    TipoTitulo(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
