package com.clean.tcc.application.dto.internal;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class MesaPedidoGetResponse {

    private String identificador;

    List<PedidoRegistrationResponse> pedidos;
}
