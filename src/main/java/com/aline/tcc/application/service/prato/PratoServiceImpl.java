package com.aline.tcc.application.service.prato;

import static com.aline.tcc.application.util.Utils.normalizar;
import static com.aline.tcc.infrastructure.mapper.prato.PratoMapper.toPrato;

import com.aline.tcc.application.dto.internal.CriarPratoRequest;
import com.aline.tcc.config.exception.ExceptionFactory;
import com.aline.tcc.domain.entity.Prato;
import com.aline.tcc.domain.repository.PratoRepository;
import com.aline.tcc.infrastructure.repository.prato.JpaPratoRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PratoServiceImpl implements PratoService {

    private final PratoRepository pratoRepository;
    private final PratoHelper pratoHelper;

    @Override
    public void salvar(CriarPratoRequest request) {

        var nomeNormalizado = normalizar(request.getName());

        pratoRepository.encontrarPorNome(nomeNormalizado).ifPresent(prato -> {
            throw ExceptionFactory.entityAlreadyExistsException(nomeNormalizado);
        });
        pratoRepository.salvar(toPrato(request));
    }

    @Override
    public void salvarTodos(List<CriarPratoRequest> requests) {
        pratoHelper.validarPratosDuplicados(requests);
        pratoHelper.validarPratosExistentes(requests);

        List<Prato> pratos = pratoHelper.converterParaEntidades(requests);
        pratoRepository.salvarTodos(pratos);
    }
}
