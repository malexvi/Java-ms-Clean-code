package com.clean.tcc.domain.entity;

import com.clean.tcc.domain.enums.Categoria;
import jakarta.persistence.*;
import java.util.List;
import lombok.*;

@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Prato {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_prato")
    private Long id;

    private String name;

    private String description;

    private Double preco;

    private boolean disponivel;

    @Enumerated(EnumType.STRING)
    private Categoria categoria;

    // Relacionamento com item de pedido
    @OneToMany(mappedBy = "prato", fetch = FetchType.LAZY)
    private List<ItemPedido> itensPedido;
}
