package br.baozi.controller;
import br.baozi.model.*;
import br.baozi.repository.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.net.URI;
import java.util.List;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {
    private final ProdutoRepository registros;

    public ProdutoController(ProdutoRepository registros) {
        this.registros = registros;
    }

    public record Entrada(@NotBlank @Size(max=120) String nome, @NotNull @Positive @Digits(integer=10, fraction=2) BigDecimal preco, @NotNull Boolean estoque) {}

    @PostMapping
    public ResponseEntity<Produto> criar(@Valid @RequestBody Entrada dados) {
        Produto salvo = registros.save(new Produto(dados.nome(), dados.preco(), dados.estoque()));
        return ResponseEntity.created(URI.create("/api/produtos/" + salvo.getId())).body(salvo);
    }

    @GetMapping
    public List<Produto> listar() { return registros.findAll(); }

    @GetMapping("/{id}")
    public Produto consultar(@PathVariable Long id) {
        return registros.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) { registros.delete(consultar(id)); }
}
