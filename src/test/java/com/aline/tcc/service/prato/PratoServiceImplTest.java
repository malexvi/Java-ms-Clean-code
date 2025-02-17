package com.aline.tcc.service.prato;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.*;

import com.aline.tcc.application.dto.internal.CriarPratoRequest;
import com.aline.tcc.application.service.prato.PratoServiceImpl;
import com.aline.tcc.application.util.Utils;
import com.aline.tcc.config.exception.exeptions.EntityAlreadyExistsException;
import com.aline.tcc.domain.entity.Prato;
import com.aline.tcc.infrastructure.repository.prato.JpaPratoRepository;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class PratoServiceImplTest {

    @Mock
    private JpaPratoRepository jpaPratoRepository;

    @InjectMocks
    private PratoServiceImpl pratoService;

    @Test
    void testSalvarPrato_whenPratoExistsByName_thenThrowEntityAlreadyExistsException() throws Exception {
        String name = "Carne Assada";
        String nomeNormalizado = Utils.normalizar(name);

        Prato prato = Prato.builder().name(nomeNormalizado).build();

        when(jpaPratoRepository.findByName(nomeNormalizado)).thenReturn(Optional.of(prato));

        assertThrows(
                EntityAlreadyExistsException.class,
                () -> pratoService.salvar(CriarPratoRequest.builder().name(name).build()));

        verify(jpaPratoRepository, never()).save(any(Prato.class));
    }

    @Test
    void testSavePrato_whenPratoDoesNotExistByName_thenSalvarPrato() throws Exception {
        String name = "Carne Assada";
        String nomeNormalizado = Utils.normalizar(name);

        when(jpaPratoRepository.findByName(nomeNormalizado)).thenReturn(Optional.empty());

        Prato prato = Prato.builder().name(nomeNormalizado).build();

        when(jpaPratoRepository.save(any(Prato.class))).thenReturn(prato);

        pratoService.salvar(CriarPratoRequest.builder().name(name).build());

        verify(jpaPratoRepository)
                .save(argThat(savedPrato -> savedPrato.getName().equals(nomeNormalizado)));
    }
}
