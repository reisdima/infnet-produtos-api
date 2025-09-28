package br.edu.infnet.caiovincenzoprodutoapi.domain;

import br.edu.infnet.caiovincenzoprodutoapi.domain.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Integer> {

    Optional<Produto> findByCodigoDeBarras(String codigoDeBarras);

    Optional<Produto> findById(Integer id);

}
