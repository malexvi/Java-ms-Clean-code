package com.aline.tcc.service.prato;

import static com.aline.tcc.util.Utils.normalizar;

import com.aline.tcc.domain.dto.internal.CriarPratoRequest;
import com.aline.tcc.domain.entity.Prato;
import com.aline.tcc.exception.ExceptionFactory;
import com.aline.tcc.mapper.prato.PratoMapper;
import com.aline.tcc.repository.prato.PratoRepository;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PratoHelper {

    private final PratoRepository pratoRepository;

    /**
     * Valida se há pratos duplicados na lista de requests
     */
    public void validarPratosDuplicados(List<CriarPratoRequest> requests) {
        List<String> nomesNormalizados =
                requests.stream().map(request -> normalizar(request.getName())).toList();

        Set<String> nomesUnicos = new HashSet<>(nomesNormalizados);
        if (nomesUnicos.size() < nomesNormalizados.size()) {
            throw ExceptionFactory.entityAlreadyExistsException("Há pratos duplicados no batch.");
        }
    }

    /**
     * Valida se já existem pratos com os mesmos nomes no banco de dados
     */
    public void validarPratosExistentes(List<CriarPratoRequest> requests) {
        Set<String> nomesNormalizados =
                requests.stream().map(request -> normalizar(request.getName())).collect(Collectors.toSet());

        List<Prato> pratosExistentes = pratoRepository.findByNameIn(nomesNormalizados);
        if (!pratosExistentes.isEmpty()) {
            String nomesExistentes =
                    pratosExistentes.stream().map(Prato::getName).collect(Collectors.joining(", "));
            throw ExceptionFactory.entityAlreadyExistsException("Pratos já existentes: " + nomesExistentes);
        }
    }

    /**
     * Converte lista de CriarPratoRequest para lista de Prato
     */
    public List<Prato> converterParaEntidades(List<CriarPratoRequest> requests) {
        return requests.stream().map(PratoMapper::toPrato).collect(Collectors.toList());
    }
}
