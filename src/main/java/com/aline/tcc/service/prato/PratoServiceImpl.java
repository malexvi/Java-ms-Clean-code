package com.aline.tcc.service.prato;

import static com.aline.tcc.mapper.prato.PratoMapper.toPrato;
import static com.aline.tcc.util.Utils.normalizar;

import com.aline.tcc.domain.dto.internal.CriarPratoRequest;
import com.aline.tcc.exception.ExceptionFactory;
import com.aline.tcc.repository.prato.PratoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PratoServiceImpl implements PratoService {

    private final PratoRepository pratoRepository;

    @Override
    public void save(CriarPratoRequest request) {

        var nomeNormalizado = normalizar(request.getName());

        pratoRepository.findByName(nomeNormalizado).ifPresent(prato -> {
            throw ExceptionFactory.entityAlreadyExistsException(nomeNormalizado);
        });
        pratoRepository.save(toPrato(request));
    }
}
