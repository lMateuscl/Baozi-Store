package br.baozi.model;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.math.BigDecimal;
import com.fasterxml.jackson.annotation.JsonIgnore;
@Entity
public class Pedido {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional=false) @JoinColumn(nullable=false)
    private Cliente cliente;
    @ManyToOne(optional=false) @JoinColumn(nullable=false)
    private Produto produto;
    @Column(nullable=false)
    private Integer quantidade;
    protected Pedido() {}
    public Pedido(Cliente cliente, Produto produto, Integer quantidade) {
        this.cliente = cliente;
        this.produto = produto;
        this.quantidade = quantidade;
    }
    public Long getId() { return id; }
    public Long getClienteId() { return cliente.getId(); }
    public Long getProdutoId() { return produto.getId(); }
    public Integer getQuantidade() { return quantidade; }
}
