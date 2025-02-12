package com.aline.tcc.service.prato;

import com.aline.tcc.domain.dto.internal.CriarPratoRequest;
import com.aline.tcc.domain.entity.Prato;
import com.aline.tcc.exception.exeptions.EntityAlreadyExistsException;
import com.aline.tcc.repository.prato.PratoRepository;
import com.aline.tcc.util.Utils;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PratoServiceImplTest {

    @Mock
    private PratoRepository pratoRepository;

    @InjectMocks
    private PratoServiceImpl pratoService;

    @Test
    void testSavePrato_whenPratoExistsByName_thenThrowEntityAlreadyExistsException() throws Exception {
        String name = "Carne Assada";
        String nomeNormalizado = Utils.normalizar(name);

        Prato prato = Prato.builder()
                .name(nomeNormalizado)
                .build();

        when(pratoRepository.findByName(nomeNormalizado)).thenReturn(Optional.of(prato));

        assertThrows(EntityAlreadyExistsException.class, () -> pratoService.save(CriarPratoRequest.builder()
                .name(name)
                .build()));

        verify(pratoRepository, never()).save(any(Prato.class));
    }

    @Test
    void testSavePrato_whenPratoDoesNotExistByName_thenSavePrato() throws Exception {
        String name = "Carne Assada";
        String nomeNormalizado = Utils.normalizar(name);

        when(pratoRepository.findByName(nomeNormalizado)).thenReturn(Optional.empty());

        Prato prato = Prato.builder()
                .name(nomeNormalizado)
                .build();

        when(pratoRepository.save(any(Prato.class))).thenReturn(prato);

        pratoService.save(CriarPratoRequest.builder()
                .name(name)
                .build());

        verify(pratoRepository).save(argThat(savedPrato ->
                savedPrato.getName().equals(nomeNormalizado)
        ));
    }
}
