package com.aline.tcc.application.service.mesa;

import static com.aline.tcc.infrastructure.mapper.mesa.MesaMapper.toMesaGet;

import com.aline.tcc.application.dto.internal.MesaPedidoGetResponse;
import com.aline.tcc.application.dto.internal.MesaPedidoRegistrationRequest;
import com.aline.tcc.application.dto.internal.MesaRegistrationRequest;
import com.aline.tcc.application.service.atendente.AtendenteService;
import com.aline.tcc.config.exception.ExceptionFactory;
import com.aline.tcc.domain.entity.Atendente;
import com.aline.tcc.domain.entity.Mesa;
import com.aline.tcc.domain.entity.Pedido;
import com.aline.tcc.domain.enums.Status;
import com.aline.tcc.domain.repository.MesaRepository;
import com.aline.tcc.domain.repository.PedidoRepository;
import com.aline.tcc.infrastructure.mapper.mesa.MesaMapper;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MesaServiceImpl implements MesaService {

    private final MesaRepository mesaRepository;
    private final AtendenteService atendenteService;
    private final PedidoRepository pedidoRepository;

    /*@Override
    @Transactional
    public void cadastrar(MesaPedidoRegistrationRequest request) {

        Atendente atendente = atendenteService.encontraUsuarioPelaAutenticacao();

        List<Status> statusExcluidos = List.of(Status.CANCELADO, Status.CONCLUIDO);

        Mesa mesa = mesaRepository.encontrarMesaPorId(request.getMesaId()).orElseThrow(
                ExceptionFactory::resourceNotFoundException
        );
        List<Pedido> pedidosExistentes =
                pedidoRepository.encontraPorIdentificadorMesaEStatusNotIn(mesa.getIdentificador(), statusExcluidos);

        if (pedidosExistentes.isEmpty()) {
            Mesa mesaParaSalvarComPedido = MesaMapper.toMesa(request, atendente);
            mesaRepository.salvar(mesa);
        } else {
            throw ExceptionFactory.entityAlreadyExistsException("TODO: Já existe pedido paraa mesa");
        }
    }*/

    @Override
    public void criarNovaMesa(MesaRegistrationRequest request) {
        Optional<Mesa> existingMesa = mesaRepository.encontrarPorIdentificador(request.getIdentificador());
        if (existingMesa.isPresent()) {
            throw ExceptionFactory.entityAlreadyExistsException("TODO: Já existe pedido paraa mesa");
        }

        var novaMesa = Mesa.builder().identificador(request.getIdentificador()).build();

        mesaRepository.salvar(novaMesa);
    }

    @Override
    public void atualizarMesa(Long id, MesaRegistrationRequest request) {
        Mesa mesa = mesaRepository
                .encontrarMesaPorId(id)
                .orElseThrow(ExceptionFactory::resourceNotFoundException);

        mesa.setIdentificador(request.getIdentificador());

        mesaRepository.salvar(mesa);
    }

    @Override
    public void apagarMesa(Long mesaId) {
        Mesa mesa = mesaRepository.encontrarMesaPorId(mesaId).orElseThrow(ExceptionFactory::resourceNotFoundException);

        mesaRepository.remover(mesa);
    }

    @Override
    public MesaPedidoGetResponse obterTodosPedidosPorMesa(Long mesaId) {

        Mesa mesa = mesaRepository.encontrarMesaPorId(mesaId).orElseThrow(ExceptionFactory::resourceNotFoundException);

        return toMesaGet(mesa);
    }
}
