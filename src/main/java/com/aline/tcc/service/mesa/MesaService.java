package com.aline.tcc.service.mesa;

import com.aline.tcc.domain.dto.internal.MesaPedidoRegistrationRequest;

public interface MesaService {

    void cadastrar(MesaPedidoRegistrationRequest request);
}
