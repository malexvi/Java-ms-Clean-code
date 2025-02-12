package com.aline.tcc.domain.dto.internal;

import com.aline.tcc.domain.entity.Prato;
import com.aline.tcc.domain.enums.Status;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
@AllArgsConstructor
public class OrderRegistrationRequest {

    private Long userId;

    private Status status;

    private String observacoes;

    private List<Prato> pratos;
}
