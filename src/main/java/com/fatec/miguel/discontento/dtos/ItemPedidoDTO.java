package com.fatec.miguel.discontento.dtos;

import com.fatec.miguel.discontento.entities.ItemPedido;

public class ItemPedidoDTO {

    private Long idItem;
    private int quantidade;
    private Long idProduto;
    private String nomeProduto;
    private double precoUnitarioProduto;

    public ItemPedidoDTO() {
    }

    public ItemPedidoDTO(ItemPedido itemPedido) {
        this.idItem = itemPedido.getIdItem();
        this.quantidade = itemPedido.getQuantidade();
        
        // Mapeia o produto para o DTO
        if (itemPedido.getProduto() != null) {
            this.idProduto = itemPedido.getProduto().getIdProduto();
            this.nomeProduto = itemPedido.getProduto().getNome();
            this.precoUnitarioProduto = itemPedido.getProduto().getValor();
        }
    }

    public Long getIdItem() {
        return idItem;
    }

    public void setIdItem(Long idItem) {
        this.idItem = idItem;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public Long getIdProduto() {
        return idProduto;
    }

    public void setIdProduto(Long idProduto) {
        this.idProduto = idProduto;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public void setNomeProduto(String nomeProduto) {
        this.nomeProduto = nomeProduto;
    }

    public double getPrecoUnitarioProduto() {
        return precoUnitarioProduto;
    }

    public void setPrecoUnitarioProduto(double precoUnitarioProduto) {
        this.precoUnitarioProduto = precoUnitarioProduto;
    }
}