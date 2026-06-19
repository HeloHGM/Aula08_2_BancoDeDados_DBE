package br.nando.TesteDI.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import br.nando.TesteDI.Model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
