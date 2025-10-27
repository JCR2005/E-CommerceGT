package e_comerce_gt.e_commerce_gt.Logic.AdministracionLogic;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import e_comerce_gt.e_commerce_gt.DTO.Top10CCMAEVDTO;
import e_comerce_gt.e_commerce_gt.model.User;
import e_comerce_gt.e_commerce_gt.repository.ArticleRepository;
import e_comerce_gt.e_commerce_gt.repository.UserRepository;

/**
 * Servicio para generación del reporte Top 10 con mas articulos en venta.
 * Implementa la lógica dentro de la clase ReportTop10CCMPEV.
 */
@Service("reportTop10CCMPEV")
public class ReportTop10CCMPEV {

    @Autowired
    UserRepository userRepository;

    @Autowired
    ArticleRepository articleRepository;

    public List<Integer> getIdsClientes() {

        List<Integer> idsClientes = userRepository.findAll().stream()
                .filter(user -> "cliente".equals(user.getRol()))
                .map(User::getId)
                .collect(Collectors.toList());

        return idsClientes;
    }

    public List<Top10CCMAEVDTO> generarReporte() {

        List<Integer> idsClientes = getIdsClientes();
        List<Top10CCMAEVDTO> reporte = new ArrayList<>();
        for (Integer idCliente : idsClientes) {
            int id = idCliente;
            String nombreCliente = userRepository.findById(id).getNombre();
            int cantidadArticulosEnVenta = articleRepository.findByIdCliente(id).size();
            Top10CCMAEVDTO dto = new Top10CCMAEVDTO(id, nombreCliente, cantidadArticulosEnVenta);
            reporte.add(dto);
        }

        return obtenerTop10(reporte);
    }

    public List<Top10CCMAEVDTO> obtenerTop10(List<Top10CCMAEVDTO> reporte) {
        return reporte.stream()
                .sorted((a, b) -> Integer.compare(b.getCantidadArticulosEnVenta(), a.getCantidadArticulosEnVenta()))
                .limit(10)
                .collect(Collectors.toList());
    }

}
