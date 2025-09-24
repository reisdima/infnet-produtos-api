package br.edu.infnet.caiovincenzoprodutoapi.domain.clients;

import br.edu.infnet.caiovincenzoprodutoapi.domain.model.ProdutoResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "openfood-products", url = "${api.openfood.url}")
public interface OpenFoodClient {

    @GetMapping("/product/{codigoDeBarras}.json")
    ProdutoResponse obterProduto(@PathVariable String codigoDeBarras);
}
