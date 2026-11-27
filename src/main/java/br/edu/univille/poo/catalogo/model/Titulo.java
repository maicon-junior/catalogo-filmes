package br.edu.univille.poo.catalogo.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Entity
public class Titulo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String nome;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private TipoTitulo tipo;

    private Integer anoLancamento;

    @Column(length = 120)
    private String direcao;

    @Column(length = 2000)
    private String sinopse;

    @Column(length = 300)
    private String posterUrl;

    @Column(length = 300)
    private String fundoUrl;

    @ManyToMany
    @JoinTable(name = "titulo_genero",
            joinColumns = @JoinColumn(name = "titulo_id"),
            inverseJoinColumns = @JoinColumn(name = "genero_id"))
    private Set<Genero> generos = new LinkedHashSet<>();

    @OneToMany(mappedBy = "titulo")
    private List<Avaliacao> avaliacoes = new ArrayList<>();

    public Double getMediaNotas() {
        if (avaliacoes.isEmpty()) {
            return null;
        }
        return avaliacoes.stream().mapToInt(Avaliacao::getNota).average().orElse(0);
    }

    public String getGenerosTexto() {
        return generos.stream().map(Genero::getNome).sorted().collect(Collectors.joining(", "));
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public TipoTitulo getTipo() {
        return tipo;
    }

    public void setTipo(TipoTitulo tipo) {
        this.tipo = tipo;
    }

    public Integer getAnoLancamento() {
        return anoLancamento;
    }

    public void setAnoLancamento(Integer anoLancamento) {
        this.anoLancamento = anoLancamento;
    }

    public String getDirecao() {
        return direcao;
    }

    public void setDirecao(String direcao) {
        this.direcao = direcao;
    }

    public String getSinopse() {
        return sinopse;
    }

    public void setSinopse(String sinopse) {
        this.sinopse = sinopse;
    }

    public String getPosterUrl() {
        return posterUrl;
    }

    public void setPosterUrl(String posterUrl) {
        this.posterUrl = posterUrl;
    }

    public String getFundoUrl() {
        return fundoUrl;
    }

    public void setFundoUrl(String fundoUrl) {
        this.fundoUrl = fundoUrl;
    }

    public Set<Genero> getGeneros() {
        return generos;
    }

    public void setGeneros(Set<Genero> generos) {
        this.generos = generos;
    }

    public List<Avaliacao> getAvaliacoes() {
        return avaliacoes;
    }

    public void setAvaliacoes(List<Avaliacao> avaliacoes) {
        this.avaliacoes = avaliacoes;
    }
}
