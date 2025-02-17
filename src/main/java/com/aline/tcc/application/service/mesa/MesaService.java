package com.aline.tcc.application.service.mesa;

import com.aline.tcc.application.dto.internal.MesaPedidoRegistrationRequest;

public interface MesaService {

    void cadastrar(MesaPedidoRegistrationRequest request);
}
