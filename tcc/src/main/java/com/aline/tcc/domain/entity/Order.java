package com.aline.tcc.domain.entity;

import com.aline.tcc.domain.enums.Status;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Entity(name = "order_table")
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_id")
    private Long id;

    @Column(name = "data_pedido")
    private LocalDate dataPedido;

    private Status status;

    @Column(name = "preco_total")
    private Double precoTotal;

    private String observacoes;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Prato> pratos;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User usuario;

}
