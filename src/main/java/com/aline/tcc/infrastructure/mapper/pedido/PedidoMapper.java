package com.aline.tcc.infrastructure.mapper.pedido;

import static com.aline.tcc.infrastructure.mapper.prato.PratoMapper.toItemPedidoMesa;

import com.aline.tcc.application.dto.internal.CriarPedidoRequest;
import com.aline.tcc.application.dto.internal.PedidoRegistrationRequest;
import com.aline.tcc.domain.entity.*;

import java.util.List;
import java.util.stream.Collectors;

public class PedidoMapper {

    public static Pedido toPedido(Mesa mesa, CriarPedidoRequest request, List<Prato> pratos) {
        // 🍝 Cria o pedido sem os itens para depois associá-los
        Pedido pedido = Pedido.builder()
                .status(request.getStatus())
                .observacoes(request.getObservacoes())
                .mesa(mesa)
                .build();

        // 📝 Converte a lista de pratos em itens do pedido
        List<ItemPedido> itensPedido = pratos.stream()
                .map(prato -> new ItemPedido(prato, 1, pedido)) // Quantidade default = 1
                .collect(Collectors.toList());

        // Associa os itens ao pedido
        pedido.setItens(itensPedido);
        pedido.calcularPrecoTotal(); // 💸 Calcula o preço total

        return pedido;
    }
}