package br.edu.infnet.caiovincenzoprodutoapi.controller;

import br.edu.infnet.caiovincenzoprodutoapi.domain.model.Produto;
import br.edu.infnet.caiovincenzoprodutoapi.domain.service.ProdutoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping(value = "/api/produtos")
public class ProdutoController {
    ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @GetMapping("/codigo/{codigoDeBarras}")
    public ResponseEntity<Produto> obterProdutoPorCodigoDeBarras(
            @PathVariable String codigoDeBarras) {
        return ResponseEntity.ok(this.produtoService.obterProdutoPorCodigoDeBarras(codigoDeBarras));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produto> obterProdutoPorCodigoDeBarras(
            @PathVariable Integer id) {
        return ResponseEntity.ok(this.produtoService.obterProdutoPorId(id));
    }

    @PostMapping
    public ResponseEntity<Produto> incluir(@Validated @RequestBody Produto produto) {
        Produto novoProduto = this.produtoService.incluir(produto);

        return ResponseEntity.status(HttpStatus.CREATED).body(novoProduto);
    }
}
