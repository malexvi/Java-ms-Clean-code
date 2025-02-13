package com.aline.tcc.service.prato;

import com.aline.tcc.domain.dto.internal.CriarPratoRequest;
import java.util.List;

public interface PratoService {

    void save(CriarPratoRequest request);

    void saveAll(List<CriarPratoRequest> requests);
}
