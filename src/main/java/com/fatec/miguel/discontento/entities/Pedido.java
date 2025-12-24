package com.fatec.miguel.discontento.entities;

import java.time.LocalDate;
import java.util.List;

import org.hibernate.annotations.ColumnDefault;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;


@Entity
public class Pedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPedido;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idCliente")
    private Cliente cliente;

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<ItemPedido> itens;

    @ColumnDefault("'não confirmado'")
    private String status = "não confirmado"; // não confirmado, confirmado, em andamento, enviado, entregue, cancelado
    
    @ColumnDefault("0")
    private float valorTotal = 0;

    @ColumnDefault("CURRENT_DATE")
    private String dataPedido = LocalDate.now().toString();

    private String hashPedido;

    @Column(name = "cep_entrega", length = 9)
    private String cepEntrega;
    
    @Column(name = "logradouro_entrega") // Rua/Avenida
    private String logradouroEntrega;
    
    @Column(name = "numero_entrega")
    private String numeroEntrega;
    
    @Column(name = "bairro_entrega")
    private String bairroEntrega;
    
    @Column(name = "cidade_entrega")
    private String cidadeEntrega;

    @Column(name = "telefone_contato_entrega", length = 15)
    private String telefoneContatoEntrega;


    public Long getIdPedido() {
        return idPedido;
    }
    public void setIdPedido(Long idPedido) {
        this.idPedido = idPedido;
    }
    public float getValorTotal() {
        return valorTotal;
    }
    public void setValorTotal(float valorTotal) {
        this.valorTotal = valorTotal;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public String getDataPedido() {
        return dataPedido;
    }
    public void setDataPedido(String dataPedido) {
        this.dataPedido = dataPedido;
    }
    public Cliente getCliente() {
        return cliente;
    }
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    public String getHashPedido() {
        return hashPedido;
    }
    public void setHashPedido(String hashPedido) {
        this.hashPedido = hashPedido;
    }
    public List<ItemPedido> getItens() {
        return itens;
    }

    public void setItens(List<ItemPedido> itens) {
        this.itens = itens;
    }

    public void adicionarItem(ItemPedido item) {
        itens.add(item);
        item.setPedido(this);
    }
    public String getCepEntrega() {
        return cepEntrega;
    }
    public void setCepEntrega(String cepEntrega) {
        this.cepEntrega = cepEntrega;
    }
    public String getLogradouroEntrega() {
        return logradouroEntrega;
    }
    public void setLogradouroEntrega(String logradouroEntrega) {
        this.logradouroEntrega = logradouroEntrega;
    }
    public String getNumeroEntrega() {
        return numeroEntrega;
    }
    public void setNumeroEntrega(String numeroEntrega) {
        this.numeroEntrega = numeroEntrega;
    }
    public String getBairroEntrega() {
        return bairroEntrega;
    }
    public void setBairroEntrega(String bairroEntrega) {
        this.bairroEntrega = bairroEntrega;
    }
    public String getCidadeEntrega() {
        return cidadeEntrega;
    }
    public void setCidadeEntrega(String cidadeEntrega) {
        this.cidadeEntrega = cidadeEntrega;
    }
    public String getTelefoneContatoEntrega() {
        return telefoneContatoEntrega;
    }
    public void setTelefoneContatoEntrega(String telefoneContatoEntrega) {
        this.telefoneContatoEntrega = telefoneContatoEntrega;
    }

    
}
