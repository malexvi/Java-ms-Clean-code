package com.aline.tcc.application.service.prato;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import com.aline.tcc.application.dto.internal.CriarPratoRequest;
import com.aline.tcc.application.util.Utils;
import com.aline.tcc.config.exception.exeptions.EntityAlreadyExistsException;
import com.aline.tcc.config.exception.exeptions.ResourceNotFoundException;
import com.aline.tcc.domain.entity.Prato;
import com.aline.tcc.domain.repository.PratoRepository;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class PratoServiceImplTest {

    @Mock
    /*Cria um mock (uma versão falsa) de um objeto, que pode ser usado
    para simular o comportamento de dependencias

    Ou seja, quando a classe PratoServiceImpl chamar métodos desse
    repositório durante os testes, ela usará um mock em vez de uma
    instãncia real. Assim, podemos definir respostas específicas
    para simular diferentes cenários, sem acessar o banco de dados real
    */
    private PratoRepository pratoRepository;

    @InjectMocks
    /*Cria uma instância real da classe que queremos testar e injeta os
     * mocks automaticamente nos seus atributos. Isso faz com que o Mockito
     * crie uma instância de PratoServiceImpl e injete os mocks nos atributos
     * pratoRepository e pratoHelper*/
    private PratoServiceImpl pratoService;

    @Test
    void testSalvarPrato_whenPratoExistsByName_thenThrowEntityAlreadyExistsException() {
        String name = "Carne Assada";
        String nomeNormalizado = Utils.normalizar(name);
        Prato prato = Prato.builder().name(nomeNormalizado).build();

        when(pratoRepository.encontrarPorNome(nomeNormalizado)).thenReturn(Optional.of(prato));

        assertThrows(
                EntityAlreadyExistsException.class,
                () -> pratoService.salvar(CriarPratoRequest.builder().name(name).build()));

        verify(pratoRepository, never()).salvar(any(Prato.class));
    }

    @Test
    void testSalvarPrato_whenPratoDoesNotExistByName_thenSalvarPrato() {
        String name = "Carne Assada";
        String nomeNormalizado = Utils.normalizar(name);

        when(pratoRepository.encontrarPorNome(nomeNormalizado)).thenReturn(Optional.empty());

        Prato prato = Prato.builder().name(nomeNormalizado).build();

        doNothing().when(pratoRepository).salvar(any(Prato.class));

        pratoService.salvar(CriarPratoRequest.builder().name(name).build());

        verify(pratoRepository)
                .salvar(argThat(savedPrato -> savedPrato.getName().equals(nomeNormalizado)));
    }

    @Test
    void testEditarPrato_whenPratoDontExists_thenThrowEntityNotFoundException() {
        Long id = 1L;

        when(pratoRepository.encontraPorId(id)).thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> pratoService.editarPrato(id, CriarPratoRequest.builder().build()));

        verify(pratoRepository, never()).salvar(any(Prato.class));
    }

    @Test
    void testEditarPrato_whenPratoExists_thenEditarPrato() {
        Long id = 1L;
        String name = "Carne Assada";
        String nomeNormalizado = Utils.normalizar(name);

        Prato prato = Prato.builder().name(nomeNormalizado).build();

        when(pratoRepository.encontraPorId(id)).thenReturn(Optional.of(prato));

        doNothing().when(pratoRepository).salvar(any(Prato.class));

        pratoService.editarPrato(id, CriarPratoRequest.builder().name(name).build());

        verify(pratoRepository)
                .salvar(argThat(savedPrato -> savedPrato.getName().equals(nomeNormalizado)));
    }

    @Test
    void testDesativarPrato_whenPratoDontExists_thenThrowEntityNotFoundException() {
        Long id = 1L;

        when(pratoRepository.encontraPorId(id)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> pratoService.desativarPrato(id));

        verify(pratoRepository, never()).salvar(any(Prato.class));
    }

    @Test
    void testDesativarPrato_whenPratoExists_thenDesativarPrato() {
        Long id = 1L;

        Prato prato = Prato.builder().build();

        when(pratoRepository.encontraPorId(id)).thenReturn(Optional.of(prato));

        doNothing().when(pratoRepository).salvar(any(Prato.class));

        pratoService.desativarPrato(id);

        verify(pratoRepository).salvar(argThat(savedPrato -> !savedPrato.isDisponivel()));
    }

    @Test
    void testDeletarPrato_whenPratoDontExists_thenThrowEntityNotFoundException() {
        Long id = 1L;

        when(pratoRepository.encontraPorId(id)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> pratoService.deletarPrato(id));

        verify(pratoRepository, never()).deletar(any(Prato.class));
    }

    @Test
    void testDeletarPrato_whenPratoExists_thenDeletarPrato() {
        Long id = 1L;

        Prato prato = Prato.builder().build();

        when(pratoRepository.encontraPorId(id)).thenReturn(Optional.of(prato));

        doNothing().when(pratoRepository).deletar(any(Prato.class));

        pratoService.deletarPrato(id);

        verify(pratoRepository).deletar(argThat(deletedPrato -> deletedPrato.equals(prato)));
    }
}
