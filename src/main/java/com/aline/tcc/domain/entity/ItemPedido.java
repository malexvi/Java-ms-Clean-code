package com.aline.tcc.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.CascadeType;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class ItemPedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_item_pedido")
    private Long idItemPedido;

    @Column(name = "quantidade")
    private Integer quantidade;

    @Column(name = "preco_total")
    private Double precoTotal;

    @ManyToOne
    @JoinColumn(name = "id_prato")
    @OnDelete(action = OnDeleteAction.CASCADE) // Adiciona comportamento de exclusão em cascata, por exemplo
    @Cascade(CascadeType.PERSIST) // Cascading para persistir automaticamente o prato
    private Prato prato;

    @ManyToOne
    @JoinColumn(name = "id_pedido")
    private Pedido pedido;

    public ItemPedido(Prato prato, Integer quantidade, Pedido pedido) {
        this.prato = prato;
        this.quantidade = quantidade;
        this.pedido = pedido;
        this.precoTotal = prato.getPreco() * quantidade;
    }
}
