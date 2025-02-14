package com.aline.tcc.service.mesa;

import com.aline.tcc.domain.dto.internal.MesaPedidoRegistrationRequest;
import com.aline.tcc.domain.entity.Mesa;
import com.aline.tcc.domain.entity.Pedido;
import com.aline.tcc.domain.entity.Usuario;
import com.aline.tcc.mapper.mesa.MesaMapper;
import com.aline.tcc.repository.mesa.MesaRepository;
import com.aline.tcc.repository.pedido.PedidoRepository;
import com.aline.tcc.service.usuario.UsuarioService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MesaServiceImpl implements MesaService {

    private final MesaRepository mesaRepository;
    private final UsuarioService usuarioService;
    private final PedidoRepository pedidoRepository; // Utilizar o service depois... Inj Depend

    @Override
    public void cadastrar(MesaPedidoRegistrationRequest request) {

        Usuario usuario = usuarioService.encontraUsuarioPelaAutenticacao();
        List<Pedido> pedidosExistentes = pedidoRepository
                .findByUsuarioIdAndMesaIdentificador(usuario.getId(), request.getIdentificador())
                .orElseThrow(); // tratar excessao ao invés de deixar o orElseThrow vazzio

        if (pedidosExistentes.isEmpty()) {
            // Criar novo pedido
            Mesa mesa = MesaMapper.toMesa(request, usuario);
            mesa.setUsuarios(List.of(usuarioService.encontraUsuarioPelaAutenticacao()));
            mesaRepository.save(mesa);
        } else {
            // senão, adiciona mais um pedido na mesa
        }
    }
}
