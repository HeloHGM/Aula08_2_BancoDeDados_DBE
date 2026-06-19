package br.nando.TesteDI.Services;

import java.util.List;
import java.util.logging.Logger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.nando.TesteDI.Exceptions.ResourceNotFoundException;
import br.nando.TesteDI.Model.Produto;
import br.nando.TesteDI.Repositories.ProdutoRepository;

@Service
public class ProdutoServices {

    private Logger logger = Logger.getLogger(ProdutoServices.class.getName());

    @Autowired
    ProdutoRepository repository;

    public Produto findByID(Long id) {
        logger.info("Procurando um produto!!!");

        return repository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Nao ha registros para esse ID"));
    }

    public List<Produto> findAllProdutos() {
        logger.info("Buscando uma lista de produtos!!!");

        return repository.findAll();
    }

    public Produto create(Produto produto) {
        logger.info("Criando uma nova entidade na base de dados");

        return repository.save(produto);
    }

    public Produto update(Produto produto) {
        logger.info("Atualizando entidade na base de dados");

        var entity = repository.findById(produto.getId()).orElseThrow(
                () -> new ResourceNotFoundException("Nao ha registros para esse ID"));

        entity.setNome(produto.getNome());
        entity.setDescricao(produto.getDescricao());
        entity.setPreco(produto.getPreco());
        entity.setQuantidade(produto.getQuantidade());
        entity.setPeso(produto.getPeso());
        entity.setTamanho(produto.getTamanho());

        return repository.save(entity);
    }

    public void delete(Long id) {
        logger.info("Removendo entidade na base de dados ID..: " + id);

        var entity = repository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Nao ha registros com esse ID"));

        repository.delete(entity);
    }
}
