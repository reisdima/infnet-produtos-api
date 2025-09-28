package br.edu.infnet.caiovincenzoprodutoapi.domain.service;

import br.edu.infnet.caiovincenzoprodutoapi.domain.ProdutoRepository;
import br.edu.infnet.caiovincenzoprodutoapi.domain.clients.OpenFoodClient;
import br.edu.infnet.caiovincenzoprodutoapi.domain.exceptions.EntidadeInvalidaException;
import br.edu.infnet.caiovincenzoprodutoapi.domain.model.OpenFoodProductResponse;
import br.edu.infnet.caiovincenzoprodutoapi.domain.model.Produto;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class ProdutoService {

    OpenFoodClient openFoodClient;
    ProdutoRepository produtoRepository;

    public ProdutoService(OpenFoodClient openFoodClient, ProdutoRepository produtoRepository) {
        this.openFoodClient = openFoodClient;
        this.produtoRepository = produtoRepository;
    }

    public Produto incluir(Produto produto) {
        validarProduto(produto);
        if (this.produtoRepository.findByCodigoDeBarras(produto.getCodigoDeBarras()).isPresent()) {
            throw new IllegalArgumentException("Este produto, de código de barras " + produto.getCodigoDeBarras() + " já existe");
        }
        return this.produtoRepository.save(produto);
    }

    public Produto obterProdutoPorId(Integer id) {
        return this.produtoRepository.findById(id).orElseThrow(() -> new RuntimeException("Produto de id " + id + " não existe."));
    }

    public Produto obterProdutoPorCodigoDeBarras(String codigoDeBarras) {
        Produto produto = new Produto();
        System.out.println("Procurando no banco...");
        Optional<Produto> produtoDoBanco = this.produtoRepository.findByCodigoDeBarras(codigoDeBarras);
        if (produtoDoBanco.isPresent()) {
            System.out.println("Achou no banco");
            produto = produtoDoBanco.get();
        } else {
            System.out.println("Buscando no client...");
            OpenFoodProductResponse clientResponse = this.openFoodClient.obterProduto(codigoDeBarras);
            produto.setCodigoDeBarras(codigoDeBarras);
            produto.setMarca(clientResponse.getMarca());
            produto.setNome(clientResponse.getNome());
            produto.setUnidade(clientResponse.getUnidade());
            produto.setQuantidade(clientResponse.getQuantidade());
//            produto.setId(UUID.randomUUID());

            this.produtoRepository.save(produto);

        }

        return produto;
    }

    private void validarProduto(Produto produto) {
        if (produto == null) {
            throw new IllegalArgumentException("O produto não pode estar nulo!");
        }
        if (produto.getNome() == null || produto.getNome().isBlank()) {
            throw new EntidadeInvalidaException("O nome do produto não pode estar vazio!");
        }
    }
}
