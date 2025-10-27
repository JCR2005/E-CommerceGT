package e_comerce_gt.e_commerce_gt.Logic.AdministracionLogic;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import e_comerce_gt.e_commerce_gt.DTO.Top10CCMPDTO;
import e_comerce_gt.e_commerce_gt.model.User;
import e_comerce_gt.e_commerce_gt.repository.UserRepository;
import e_comerce_gt.e_commerce_gt.repository.VentaRepository;

@Service
public class ReportTop10CCMP {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private VentaRepository ventaRepository;

    public List<Top10CCMPDTO> generarReporte() {
        List<Integer> idsClientes = getIdsClientes();
        List<Top10CCMPDTO> reporte = new ArrayList<>();
        for (Integer idCliente : idsClientes) {
            int id = idCliente;
            String nombreCliente = userRepository.findById(id).getNombre();
            int cantidadComprasRealizadas = ventaRepository.findByIdUsuario(id).size();
            Top10CCMPDTO dto = new Top10CCMPDTO(id, nombreCliente, cantidadComprasRealizadas);
            reporte.add(dto);
        }
        return ordenarPorCantidadCompras(reporte);

    }

    private List<Top10CCMPDTO> ordenarPorCantidadCompras(List<Top10CCMPDTO> reporte) {
        return reporte.stream()
                .sorted((a, b) -> Integer.compare(b.getCantidadCompras(), a.getCantidadCompras()))
                .limit(10)
                .collect(Collectors.toList());
    }

    public List<Integer> getIdsClientes() {

        List<Integer> idsClientes = userRepository.findAll().stream()
                .filter(user -> "cliente".equals(user.getRol()))
                .map(User::getId)
                .collect(Collectors.toList());

        return idsClientes;
    }

    public List<Top10CCMPDTO> generarReporteFiltrado(String fechaInicio, String fechaFin) {
        List<Integer> idsClientes = getIdsClientes();
        List<Top10CCMPDTO> reporte = new ArrayList<>();
        for (Integer idCliente : idsClientes) {
            int id = idCliente;
            String nombreCliente = userRepository.findById(id).getNombre();
            int cantidadComprasRealizadas = ventaRepository.findByIdUsuario(id).stream()
                    .filter(venta -> venta.getFechaVenta().toString().compareTo(fechaInicio) >= 0
                    && venta.getFechaVenta().toString().compareTo(fechaFin) <= 0
                    )
                    .toList()
                    .size();
            Top10CCMPDTO dto = new Top10CCMPDTO(id, nombreCliente, cantidadComprasRealizadas);
            reporte.add(dto);
        }
        return ordenarPorCantidadCompras(reporte);
    }

}
