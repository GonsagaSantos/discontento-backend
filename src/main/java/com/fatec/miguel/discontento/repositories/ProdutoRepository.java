package com.fatec.miguel.discontento.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.fatec.miguel.discontento.entities.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long>{
    
    @Query(value="SELECT * FROM produto WHERE nome ILIKE %?1%", nativeQuery=true)
    public List<Produto> listaProdutoPorTermo(String termo);

    @Query(value="SELECT * FROM produto WHERE destaque > 0 ORDER BY destaque", nativeQuery=true)
    public List<Produto> listaProdutoVitrine();
    
    @Query(value="SELECT * FROM produto WHERE keywords LIKE %?1%", nativeQuery=true)
    public List<Produto> procuraProdutoKeyword(String keyword);

    @Query(value="SELECT * FROM produto WHERE curador = ?1", nativeQuery=true)
    public List<Produto> listaCurador(String curador);

    @Query(value="SELECT * FROM produto WHERE gravadora = ?1", nativeQuery = true)
    public List<Produto> findByGravadora(String gravadora);

    @Query(value="SELECT * FROM produto WHERE ano_lancamento = ?1", nativeQuery = true)
    public List<Produto> findByAno_Lancamento(String ano_lancamento);
    
    @Query(value="SELECT * FROM produto WHERE pais_origem = ?1", nativeQuery = true)
    public List<Produto> findByPais_Origem(String pais_origem);

    @Query(value="SELECT * FROM produto WHERE carrossel = 1", nativeQuery = true)
    public List<Produto> listaProdutoCarrossel();

    @Query(value="SELECT DISTINCT keywords FROM produto WHERE keywords <> 'NaN' AND keywords <> ''", nativeQuery=true)
    public List<String> listarGeneros();

    @Query(value="SELECT DISTINCT curador FROM produto WHERE curador <> 'NaN' AND curador <> ''", nativeQuery=true)
    public List<String> listarCuradores();

    @Query(value="SELECT DISTINCT pais_origem FROM produto WHERE pais_origem <> 'NaN' AND pais_origem <> ''", nativeQuery=true)
    public List<String> listarPaises();

    @Query(value="SELECT DISTINCT ano_lancamento FROM produto WHERE ano_lancamento <> 'NaN' AND ano_lancamento <> ''", nativeQuery=true)
    public List<String> listarAnoLancamentos();

    @Query(value="SELECT DISTINCT gravadora FROM produto WHERE gravadora <> 'NaN' AND gravadora <> ''", nativeQuery=true)
    public List<String> listarGravadoras();
}
