package com.clean.tcc.application.service.mesa;

import static com.clean.tcc.infrastructure.mapper.mesa.MesaMapper.toMesaGet;

import com.clean.tcc.application.dto.internal.MesaPedidoGetResponse;
import com.clean.tcc.application.dto.internal.MesaRegistrationRequest;
import com.clean.tcc.config.exception.ExceptionFactory;
import com.clean.tcc.domain.entity.Mesa;
import com.clean.tcc.domain.repository.MesaRepository;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MesaServiceImpl implements MesaService {

    private final MesaRepository mesaRepository;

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
        Mesa mesa = mesaRepository.encontrarMesaPorId(id).orElseThrow(ExceptionFactory::resourceNotFoundException);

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
