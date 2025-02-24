package com.aline.tcc.application.dto.internal;

import java.time.LocalDate;

public record ResumoPedidosResponse(LocalDate data, Long quantidadePedidos, Double valorTotal) {}
