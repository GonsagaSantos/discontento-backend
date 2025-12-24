package com.fatec.miguel.discontento.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.fatec.miguel.discontento.entities.Produto;
import com.fatec.miguel.discontento.repositories.ProdutoRepository;
import com.fatec.miguel.discontento.services.GeneroService;

@RestController
@CrossOrigin(origins = "*")
public class ProdutoController {
    @Autowired
    ProdutoRepository bd;

    @Autowired
    private GeneroService generoService;

    Map<String, String> mensagem = new HashMap<>(); 

    @PostMapping("/api/produto/lista")
    public Map<String, String> gravarLista(@RequestBody List<Produto> produtos) {
        try {
            bd.saveAll(produtos);
            mensagem.put("message", "Produtos salvos com sucesso!");
            return mensagem;
        } catch (Exception e) {
            mensagem.put("error", "Erro ao salvar produtos: "+e);
            return mensagem;
        }
     }

    @PostMapping("/api/produto")
    public Map<String, String> gravar(@RequestBody Produto obj){
        bd.save(obj);
        mensagem.put("mensagem", "Produto gravado com sucesso!");
        return mensagem;
    }
   
    @GetMapping("/api/produto/{codigo:\\d+}")
    public Produto carregar(@PathVariable("codigo") Long c){
        if(bd.existsById(c)){
            return bd.findById(c).get();    
        } else {
            return new Produto();
        }
    }
    
    @PutMapping("/api/produto")
    public String alterar(@RequestBody Produto obj){
        if(bd.existsById(obj.getIdProduto())){
            bd.save(obj);
            return "Produto alterado com sucesso!";
        }
        return "Erro ao alterar produto.";
    }
    
    @DeleteMapping("/api/produto/{codigo}")
    public String remover(@PathVariable("codigo") Long codigo){
        if(bd.existsById(codigo)){
            bd.deleteById(codigo);
            return "Produto removido com sucesso!";
        }
        return "Erro ao remover produto.";
    }
    
    @GetMapping("/api/produto")
    public List<Produto> listar(){ return bd.findAll();}

    @GetMapping("/api/produto/buscar/{keyword}")
    public List<Produto> listaProdutoVitrine(@PathVariable("keyword") String keyword) { return bd.procuraProdutoKeyword(keyword); }

    @GetMapping("/api/produto/vitrine")
    public List<Produto> listaProdutoVitrine() { return bd.listaProdutoVitrine(); }

    @GetMapping("/api/produto/curador/{curador}")
    public List<Produto> listarPorCurador(@PathVariable("curador") String curador) { return bd.listaCurador(curador); }

    @GetMapping("/api/produto/carrossel")
    public List<Produto> listaProdutoCarrossel() { return bd.listaProdutoCarrossel(); }

    @GetMapping("/api/produto/listar/generos")
    public List<String> listarGeneros() { 
        List<String> generos = bd.listarGeneros();
        return generoService.formatarGenerosUnicos(generos);       
    }

    @GetMapping("/api/produto/listar/curadores")
    public List<String> listarCuradores() { return bd.listarCuradores(); }

    @GetMapping("/api/produto/listar/gravadoras")
    public List<String> listarGravadoras() { return bd.listarGravadoras(); }

    @GetMapping("/api/produto/listar/anos")
    public List<String> listarAnosLancamento() { return bd.listarAnoLancamentos(); }

    @GetMapping("/api/produto/listar/paises")
    public List<String> listarPaises() { return bd.listarPaises(); }



    @GetMapping("/api/produto/pais/{pais}")
    public List<Produto> buscarPorPais(@PathVariable("pais") String pais) { return bd.findByPais_Origem(pais); }

    @GetMapping("/api/produto/gravadora/{gravadora}")
    public List<Produto> buscarPorGravadora(@PathVariable("gravadora") String gravadora) { return bd.findByGravadora(gravadora); }

    @GetMapping("/api/produto/ano/{ano}")
    public List<Produto> buscarPorProduto(@PathVariable("ano") String ano) { return bd.findByAno_Lancamento(ano); }
    
    @GetMapping("/api/produto/nome/{termo}")
    public List<Produto> buscarPorTermo(@PathVariable("termo") String termo) { return bd.listaProdutoPorTermo(termo); }
    
}