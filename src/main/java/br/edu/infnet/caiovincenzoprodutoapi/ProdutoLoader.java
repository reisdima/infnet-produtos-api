package br.edu.infnet.caiovincenzoprodutoapi;

import br.edu.infnet.caiovincenzoprodutoapi.domain.clients.OpenFoodClient;
import br.edu.infnet.caiovincenzoprodutoapi.domain.model.ProdutoResponse;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class ProdutoLoader implements ApplicationRunner {
    private final OpenFoodClient openFoodClient;

    public ProdutoLoader(OpenFoodClient openFoodClient) {
        this.openFoodClient = openFoodClient;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        String codigoDeBarras = "7896024761651";
        ProdutoResponse produtoResponse = openFoodClient.obterProduto(codigoDeBarras);

        System.out.println(produtoResponse);
    }
}
