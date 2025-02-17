package com.aline.tcc.application.service.mesa;

import com.aline.tcc.application.dto.internal.MesaPedidoRegistrationRequest;
import com.aline.tcc.application.service.atendente.AtendenteService;
import com.aline.tcc.domain.entity.Atendente;
import com.aline.tcc.domain.entity.Mesa;
import com.aline.tcc.domain.entity.Pedido;
import com.aline.tcc.infrastructure.mapper.mesa.MesaMapper;
import com.aline.tcc.infrastructure.repository.MesaRepository;
import com.aline.tcc.infrastructure.repository.PedidoRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MesaServiceImpl implements MesaService {

    private final MesaRepository mesaRepository;
    private final AtendenteService atendenteService;
    private final PedidoRepository pedidoRepository; // Utilizar o service depois... Inj Depend

    @Override
    public void cadastrar(MesaPedidoRegistrationRequest request) {

        Atendente atendente = atendenteService.encontraUsuarioPelaAutenticacao();

        List<Pedido> pedidosExistentes = pedidoRepository
                .findByMesa_Identificador(request.getIdentificador())
                .orElseThrow(); // tratar excessao ao invés de deixar o orElseThrow vazzio

        if (pedidosExistentes.isEmpty()) {
            // Criar novo pedido
            Mesa mesa = MesaMapper.toMesa(request, atendente);
            mesaRepository.save(mesa);
        } else {
            // senão, adiciona mais um pedido na mesa
        }
    }
}
