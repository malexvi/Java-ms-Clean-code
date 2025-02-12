package com.aline.tcc.service.prato;

import com.aline.tcc.domain.dto.internal.CriarPratoRequest;
import com.aline.tcc.exception.ExceptionFactory;
import com.aline.tcc.repository.prato.PratoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import static com.aline.tcc.mapper.prato.PratoMapper.toPrato;
import static com.aline.tcc.util.Utils.normalizar;

@Service
@RequiredArgsConstructor
public class PratoServiceImpl implements PratoService {

    private final PratoRepository pratoRepository;

    @Override
    public void save(CriarPratoRequest request) {

        var nomeNormalizado = normalizar(request.getName());

        pratoRepository.findByName(nomeNormalizado)
                .ifPresent(prato -> {
                    throw ExceptionFactory.entityAlreadyExistsException(nomeNormalizado);
                });
        pratoRepository.save(toPrato(request));
    }

}
