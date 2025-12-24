package com.fatec.miguel.discontento.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.fatec.miguel.discontento.entities.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    @Query(value = "select * from cliente where email=?1 and senha=?2", nativeQuery = true)
    public Optional<Cliente> fazerLogin(String email, String senha);

    @Query(value = "select * from cliente where ativo=0", nativeQuery = true)
    public List<Cliente> listaInativos();
    
    @Query(value = "select * from cliente where ativo=1", nativeQuery = true)
    public List<Cliente> listaAtivos();

    @Query(value = "select * from cliente where destaque>0", nativeQuery = true)
    public List<Cliente> listaVitrine();

    public Optional<Cliente> findByEmail(String email);

    public List<Cliente> findAllByEmail(String email);
}
