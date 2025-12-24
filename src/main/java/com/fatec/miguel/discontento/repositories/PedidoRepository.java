package com.fatec.miguel.discontento.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.fatec.miguel.discontento.entities.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long>{

    public Pedido findByHashPedido(String hashPedido); 

    List<Pedido> findByCliente_IdCliente(Long idCliente);
}
