package com.fatec.miguel.discontento.entities;

import org.hibernate.annotations.ColumnDefault;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Produto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idProduto;
    private String nome;
    private String descritivo;
    private double valor;
    private double promo;
    private int quantidade;
    private String keywords;
    private String urlImagem; // o backend vai guardar uma imagem numa pasta local e isso vai salvar o caminho na hora de retornar
    @Column(name = "artista", nullable=true)
    private String artista; // artista ou banda 

    @Column(name = "anoLancamento", nullable=true)
    private String anoLancamento; // ano de lancamento do disco

    @Column(name = "curador", nullable=true)
    private String curador; 
    // ideia para colocar alguns curadores dos produtos (amgs)

    @Column(name = "paisOrigem", nullable=true)
    private String paisOrigem; // pais de origem do disco habibi funk ts

    @Column(name = "gravadora", nullable=true)
    private String gravadora; // gravadora ou selo do disco
    
    @Column(name = "genero", nullable=true)
    private String genero;

    @ColumnDefault("0")
    private int destaque; // booleano para setar se vai estar na pag inicial

    @ColumnDefault("0")
    private int carrossel; // booleano para setar se vai estar no carrossel da pag inicial
    
    @ColumnDefault("0")
    private int underground; // booleano para saber se eh underground

    @ColumnDefault("0")
    private int emPromo; // booleano para saber se o item está em promoção


    public int getDestaque() {
        return destaque;
    }
    public void setDestaque(int destaque) {
        this.destaque = destaque;
    }
    public Long getIdProduto() {
        return idProduto;
    }
    public void setIdProduto(Long idProduto) {
        this.idProduto = idProduto;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getDescritivo() {
        return descritivo;
    }
    public void setDescritivo(String descritivo) {
        this.descritivo = descritivo;
    }
    public double getValor() {
        return valor;
    }
    public void setValor(double valor) {
        this.valor = valor;
    }
    public double getPromo() {
        return promo;
    }
    public void setPromo(double promo) {
        this.promo = promo;
    }
    public int getQuantidade() {
        return quantidade;
    }
    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }
    public String getKeywords() {
        return keywords;
    }
    public void setKeywords(String keywords) {
        this.keywords = keywords;
    }
    public String getUrlImagem() {
        return urlImagem;
    }
    public void setUrlImagem(String urlImagem) {
        this.urlImagem = urlImagem;
    }
    public String getArtista() {
        return artista;
    }
    public void setArtista(String artista) {
        this.artista = artista;
    }
    public String getAnoLancamento() {
        return anoLancamento;
    }
    public void setAnoLancamento(String anoLancamento) {
        this.anoLancamento = anoLancamento;
    }
    public String getCurador() {
        return curador;
    }
    public void setCurador(String curador) {
        this.curador = curador;
    }
    public String getPaisOrigem() {
        return paisOrigem;
    }
    public void setPaisOrigem(String paisOrigem) {
        this.paisOrigem = paisOrigem;
    }
    public String getGravadora() {
        return gravadora;
    }
    public void setGravadora(String gravadora) {
        this.gravadora = gravadora;
    }
    public int getCarrossel() {
        return carrossel;
    }
    public void setCarrossel(int carrossel) {
        this.carrossel = carrossel;
    }
    public int getUnderground() {
        return underground;
    }
    public void setUnderground(int underground) {
        this.underground = underground;
    }
    public int getEmPromo() {
        return emPromo;
    }
    public void setEmPromo(int emPromo) {
        this.emPromo = emPromo;
    }
    public String getGenero() {
        return genero;
    }
    public void setGenero(String genero) {
        this.genero = genero;
    } 
    
 
    public void decrementarQuantidade(int qtdeComprada) {
        this.quantidade = this.quantidade - qtdeComprada;
    }
}