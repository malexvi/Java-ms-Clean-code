package com.aline.tcc.domain.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;
import lombok.*;

@Entity(name = "atendente")
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Atendente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 255)
    private String nome;

    private String email;

    private String senha;

    private String telefone;

    @Column(name = "data_cadastro")
    private LocalDate dataCadastro;

    @ToString.Exclude
    @OneToMany(mappedBy = "atendente")
    private List<Pedido> pedidos;

    @ManyToOne
    @JoinColumn(name = "mesa_id")
    private Mesa mesa;

    @Column(name = "is_admin", updatable = false)
    private boolean isAdmin = false;
}
