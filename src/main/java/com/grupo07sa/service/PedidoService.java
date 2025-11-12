package com.grupo07sa.service;

import com.grupo07sa.dato.ResponseDTO;
import com.grupo07sa.dato.User.UserRepositoryImpl;
import com.grupo07sa.dato.User.dto.UserDTO;
import com.grupo07sa.pedidos.PedidoDTO;
import com.grupo07sa.pedidos.PedidoRepositoryImpl;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PedidoService {

    private final PedidoRepositoryImpl pedidoRepository;
    private final UserRepositoryImpl userRepository;

    public PedidoService() {
        this.pedidoRepository = new PedidoRepositoryImpl();
        this.userRepository = new UserRepositoryImpl();
    }

    public ResponseDTO all() {
        List<PedidoDTO> lista = null;
        String error = null;
        try {
            lista = pedidoRepository.getAllPedidos();
        } catch (Exception e) {
            error = "Error al obtener pedidos: " + e.getMessage();
        }

        String title = "Lista de Pedidos";
        String[][] data = null;
        if (lista != null) {
            data = new String[lista.size() + 1][6];
            data[0] = new String[]{"ID", "FECHA", "HORA", "TOTAL", "USER_ID", "TIENDA_ID"};
            for (int i = 0; i < lista.size(); i++) {
                PedidoDTO p = lista.get(i);
                data[i + 1][0] = p.getId();
                data[i + 1][1] = p.getFecha();
                data[i + 1][2] = p.getHora();
                data[i + 1][3] = p.getTotal();
                data[i + 1][4] = p.getUserId();
                data[i + 1][5] = p.getTiendaId();
            }
        }
        return new ResponseDTO(title, data, error);
    }

    public ResponseDTO listAtr(String[] atributos, String atrs) {
        List<String[]> lista = null;
        String error = null;
        try {
            lista = pedidoRepository.getAtrPedidos(atributos, atrs);
        } catch (Exception e) {
            error = "Error al obtener pedidos: " + e.getMessage();
        }

        String[][] data = null;
        if (lista != null) {
            data = new String[lista.size() + 1][atributos.length];
            for (int i = 0; i < atributos.length; i++) {
                data[0][i] = atributos[i].toUpperCase();
            }
            for (int i = 0; i < lista.size(); i++) {
                System.arraycopy(lista.get(i), 0, data[i + 1], 0, atributos.length);
            }
        }
        return new ResponseDTO("Lista de Pedidos por Atributos", data, error);
    }

    public ResponseDTO find(String[][] atributosValor) {
        PedidoDTO dto = new PedidoDTO();
        String error = null;
        for (String[] av : atributosValor) {
            dto.setAttribute(av[0], av[1]);
        }
        if (!dto.isValidId()) {
            return new ResponseDTO("Buscar pedido", null, "ID inválido para búsqueda");
        }

        try {
            dto = pedidoRepository.findPedido(dto.getId());
        } catch (Exception e) {
            error = "Error al buscar pedido: " + e.getMessage();
            dto = null;
        }

        return new ResponseDTO("Mostrar pedido", dto != null ? dto.PedidoToMatriz() : null, error);
    }

    public ResponseDTO create(String[][] atributosValor) {
        PedidoDTO dto = new PedidoDTO();
        String error = null;
        for (String[] av : atributosValor) {
            dto.setAttribute(av[0], av[1]);
        }

        try {
            if (dto.isValidCreate()) {
                dto = pedidoRepository.createPedido(
                        dto.getFecha(), dto.getHora(), Double.parseDouble(dto.getTotal()),
                        dto.getUserId(), dto.getTiendaId()
                );
            } else {
                error = "Datos inválidos para crear pedido";
            }
        } catch (Exception e) {
            error = "Error al crear pedido: " + e.getMessage();
        }

        return new ResponseDTO("Crear pedido", dto.PedidoToMatriz(), error);
    }

    public ResponseDTO update(String[][] atributosValor) {
        PedidoDTO dtoRequest = new PedidoDTO();
        String error = null;
        for (String[] av : atributosValor) {
            dtoRequest.setAttribute(av[0], av[1]);
        }
        if (!dtoRequest.isValidUpdate()) {
            return new ResponseDTO("Actualizar pedido", null, "Error de validación para actualización");
        }

        try {
            PedidoDTO dto = pedidoRepository.findPedido(dtoRequest.getId());
            if (dto == null) {
                return new ResponseDTO("Actualizar pedido", null, "Pedido no encontrado");
            }

            if (dtoRequest.getFecha() != null) {
                dto.setFecha(dtoRequest.getFecha());
            }
            if (dtoRequest.getHora() != null) {
                dto.setHora(dtoRequest.getHora());
            }
            if (dtoRequest.getTotal() != null) {
                dto.setTotal(dtoRequest.getTotal());
            }
            if (dtoRequest.getUserId() != null) {
                dto.setUserId(dtoRequest.getUserId());
            }
            if (dtoRequest.getTiendaId() != null) {
                dto.setTiendaId(dtoRequest.getTiendaId());
            }

            dto = pedidoRepository.updatePedido(dto);
            return new ResponseDTO("Actualizar pedido", dto.PedidoToMatriz(), error);

        } catch (Exception e) {
            error = "Error al actualizar pedido: " + e.getMessage();
            return new ResponseDTO("Actualizar pedido", null, error);
        }
    }

    public ResponseDTO delete(String[][] atributosValor) {
        PedidoDTO dto = new PedidoDTO();
        String error = null;
        for (String[] av : atributosValor) {
            dto.setAttribute(av[0], av[1]);
        }
        if (!dto.isValidId()) {
            return new ResponseDTO("Eliminar pedido", null, "ID inválido para eliminación");
        }

        try {
            boolean deleted = pedidoRepository.deletePedidoById(dto.getId());
            if (!deleted) {
                error = "No se pudo eliminar el pedido";
            }
        } catch (Exception e) {
            error = "Error al eliminar pedido: " + e.getMessage();
        }

        return new ResponseDTO("Eliminar pedido", null, error);
    }

    public String[][] clientesFrecuentes() {
        // Lista de todos los pedidos
        List<PedidoDTO> pedidos = pedidoRepository.getAllPedidos();

        // HashMap para contar cantidad de pedidos por usuario
        Map<String, Integer> pedidosPorCliente = new HashMap<>();

        for (PedidoDTO pedido : pedidos) {
            String userId = pedido.getUserId();
            pedidosPorCliente.put(userId, pedidosPorCliente.getOrDefault(userId, 0) + 1);
        }

        // Crear matriz para la interfaz
        String[][] matriz = new String[pedidosPorCliente.size() + 1][2];
        matriz[0] = new String[]{"CLIENTE", "TOTAL_PEDIDOS"};

        int i = 1;
        for (Map.Entry<String, Integer> entry : pedidosPorCliente.entrySet()) {
            // Obtener nombre del usuario
            UserDTO user = userRepository.findUser(entry.getKey());
            String nombreCliente = (user != null) ? user.getNombres(): entry.getKey();

            matriz[i][0] = nombreCliente;
            matriz[i][1] = entry.getValue().toString();
            i++;
        }

        return matriz;
    }
}
