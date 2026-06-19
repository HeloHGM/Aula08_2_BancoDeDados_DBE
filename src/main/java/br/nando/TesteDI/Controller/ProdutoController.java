package br.nando.TesteDI.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.nando.TesteDI.Exceptions.UnsupportedServiceException;
import br.nando.TesteDI.Model.Produto;
import br.nando.TesteDI.Services.ProdutoServices;
import br.nando.TesteDI.Services.ValidaIdService;

@RestController
@RequestMapping("/produto")
public class ProdutoController {

    @Autowired
    private ProdutoServices service;

    @Autowired
    private ValidaIdService valida;

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public Produto findById(@PathVariable(value = "id") String id) throws Exception {
        if (!valida.validaId(id)) {
            throw new UnsupportedServiceException("ID nao e valido");
        }
        Long idBD = valida.convertToLong(id);
        return service.findByID(idBD);
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Produto> findAllProdutos() {
        return service.findAllProdutos();
    }

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE)
    public Produto create(@RequestBody Produto produto) {
        return service.create(produto);
    }

    @PutMapping(produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE)
    public Produto update(@RequestBody Produto produto) {
        return service.update(produto);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<?> delete(@PathVariable(value = "id") String id) throws Exception {
        if (!valida.validaId(id)) {
            throw new UnsupportedServiceException("ID nao e valido");
        }
        Long idBD = valida.convertToLong(id);
        service.delete(idBD);
        return ResponseEntity.noContent().build();
    }
}
