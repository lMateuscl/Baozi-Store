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
@RequestMapping("/api/pedidos")
public class PedidoController {
    private final PedidoRepository registros;
    private final ClienteRepository clientes;
    private final ProdutoRepository produtos;

    public PedidoController(PedidoRepository registros, ClienteRepository clientes, ProdutoRepository produtos) {
        this.registros = registros;
        this.clientes = clientes;
        this.produtos = produtos;
    }

    public record Entrada(@NotNull @Positive Long clienteId, @NotNull @Positive Long produtoId, @NotNull @Positive Integer quantidade) {}

    @PostMapping
    public ResponseEntity<Pedido> criar(@Valid @RequestBody Entrada dados) {
        Cliente cliente = clientes.findById(dados.clienteId()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente inexistente"));
        Produto produto = produtos.findById(dados.produtoId()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Produto inexistente"));
        if (!produto.getEstoque()) throw new ResponseStatusException(HttpStatus.CONFLICT, "Produto indisponível");
        Pedido salvo = registros.save(new Pedido(cliente, produto, dados.quantidade()));
        return ResponseEntity.created(URI.create("/api/pedidos/" + salvo.getId())).body(salvo);
    }

    @GetMapping
    public List<Pedido> listar() { return registros.findAll(); }

    @GetMapping("/{id}")
    public Pedido consultar(@PathVariable Long id) {
        return registros.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) { registros.delete(consultar(id)); }
}
