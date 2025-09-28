package br.edu.infnet.caiovincenzoprodutoapi;

import br.edu.infnet.caiovincenzoprodutoapi.domain.clients.OpenFoodClient;
import br.edu.infnet.caiovincenzoprodutoapi.domain.model.OpenFoodProductResponse;
import br.edu.infnet.caiovincenzoprodutoapi.domain.model.Produto;
import br.edu.infnet.caiovincenzoprodutoapi.domain.service.ProdutoService;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class ProdutoLoader implements ApplicationRunner {
    private final ProdutoService produtoService;

    public ProdutoLoader(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        String codigoDeBarras = "7896024761651";
        Produto produto = produtoService.obterProdutoPorCodigoDeBarras(codigoDeBarras);

        System.out.println(produto);
    }
}
