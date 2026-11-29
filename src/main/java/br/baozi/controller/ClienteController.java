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
@RequestMapping("/api/clientes")
public class ClienteController {
    private final ClienteRepository registros;

    public ClienteController(ClienteRepository registros) {
        this.registros = registros;
    }

    public record Entrada(@NotBlank @Size(max=120) String nome, @NotNull LocalDate clienteDesde) {}

    @PostMapping
    public ResponseEntity<Cliente> criar(@Valid @RequestBody Entrada dados) {
        Cliente salvo = registros.save(new Cliente(dados.nome(), dados.clienteDesde()));
        return ResponseEntity.created(URI.create("/api/clientes/" + salvo.getId())).body(salvo);
    }

    @GetMapping
    public List<Cliente> listar() { return registros.findAll(); }

    @GetMapping("/{id}")
    public Cliente consultar(@PathVariable Long id) {
        return registros.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) { registros.delete(consultar(id)); }
}
