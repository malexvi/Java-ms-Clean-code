package com.aline.tcc.application.service.prato;

import static com.aline.tcc.application.util.Utils.normalizar;
import static com.aline.tcc.infrastructure.mapper.prato.PratoMapper.toPrato;
import static com.aline.tcc.infrastructure.mapper.prato.PratoMapper.toPratoEditar;

import com.aline.tcc.application.dto.internal.CriarPratoRequest;
import com.aline.tcc.config.exception.ExceptionFactory;
import com.aline.tcc.domain.entity.Prato;
import com.aline.tcc.domain.repository.PratoRepository;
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
    public void salvarTodosPratos(List<CriarPratoRequest> requests) {
        pratoHelper.validarPratosDuplicados(requests);
        pratoHelper.validarPratosExistentes(requests);

        List<Prato> pratos = pratoHelper.converterParaEntidades(requests);
        pratoRepository.salvarTodos(pratos);
    }

    @Override
    public void editarPrato(Long id, CriarPratoRequest request) {
        Prato prato = encontrarPorId(id);
        pratoRepository.salvar(toPratoEditar(request, prato));
    }

    @Override
    public void desativarPrato(Long id) {
        Prato prato = encontrarPorId(id);
        prato.setDisponivel(false);
        pratoRepository.salvar(prato);
    }

    @Override
    public void deletarPrato(Long pratoId) {
        Prato prato = encontrarPorId(pratoId);
        pratoRepository.deletar(prato);
    }

    public Prato encontrarPorId(Long id) {
        return pratoRepository.encontraPorId(id).orElseThrow(ExceptionFactory::resourceNotFoundException);
    }
}
