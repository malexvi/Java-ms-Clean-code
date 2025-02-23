package com.aline.tcc.domain.entity;

import com.aline.tcc.domain.enums.Status;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "pedido")
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pedido_id")
    private Long id;

    @Column(name = "data_pedido")
    private LocalDate dataPedido;

    @Enumerated(EnumType.STRING)
    private Status status;

    @Column(name = "preco_total")
    private Double precoTotal;

    private String observacoes;

    @ManyToOne
    @JoinColumn(name = "atendente_id")
    private Atendente atendente;

    @ManyToOne
    @JoinColumn(name = "mesa_id")
    private Mesa mesa;

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<ItemPedido> itens;

    public void adicionarItem(ItemPedido item) {
        itens.add(item);
    }

    public void calcularPrecoTotal() {
        precoTotal = itens.stream().mapToDouble(ItemPedido::getPrecoTotal).sum();
    }
}
