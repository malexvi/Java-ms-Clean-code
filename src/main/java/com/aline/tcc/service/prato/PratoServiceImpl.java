package com.aline.tcc.service.prato;

import static com.aline.tcc.mapper.prato.PratoMapper.toPrato;
import static com.aline.tcc.util.Utils.normalizar;

import com.aline.tcc.domain.dto.internal.CriarPratoRequest;
import com.aline.tcc.domain.entity.Prato;
import com.aline.tcc.exception.ExceptionFactory;
import com.aline.tcc.repository.prato.PratoRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PratoServiceImpl implements PratoService {

    private final PratoRepository pratoRepository;
    private final PratoHelper pratoHelper;

    @Override
    public void save(CriarPratoRequest request) {

        var nomeNormalizado = normalizar(request.getName());

        pratoRepository.findByName(nomeNormalizado).ifPresent(prato -> {
            throw ExceptionFactory.entityAlreadyExistsException(nomeNormalizado);
        });
        pratoRepository.save(toPrato(request));
    }

    @Override
    public void saveAll(List<CriarPratoRequest> requests) {
        pratoHelper.validarPratosDuplicados(requests);
        pratoHelper.validarPratosExistentes(requests);

        List<Prato> pratos = pratoHelper.converterParaEntidades(requests);
        pratoRepository.saveAll(pratos);
    }
}
