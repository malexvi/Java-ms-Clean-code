package com.aline.tcc.service.pedido;

import com.aline.tcc.domain.dto.internal.PedidoRegistrationRequest;
import com.aline.tcc.domain.entity.Pedido;
import com.aline.tcc.exception.ExceptionFactory;
import com.aline.tcc.repository.pedido.PedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

@Service
@RequiredArgsConstructor
public class PedidoServiceImpl implements PedidoService {

    private final PedidoRepository pedidoRepository;

    @GetMapping("/teste")
    public String teste() {
        return "Está funcionando";
    }

    @Override
    public void cadastrar(PedidoRegistrationRequest pedido) {
        // var found = findById(pe)
    }

    @Override
    public Pedido findById(Long id) {
        return pedidoRepository.findById(id).orElseThrow(ExceptionFactory::resourceNotFoundException);
    }
}
