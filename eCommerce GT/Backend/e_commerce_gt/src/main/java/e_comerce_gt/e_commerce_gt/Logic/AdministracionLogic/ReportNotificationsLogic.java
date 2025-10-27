package e_comerce_gt.e_commerce_gt.Logic.AdministracionLogic;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import e_comerce_gt.e_commerce_gt.DTO.NotificationDTO;
import e_comerce_gt.e_commerce_gt.model.HistorialNotificaciones;
import e_comerce_gt.e_commerce_gt.repository.HistoryNotificationRepository;
import e_comerce_gt.e_commerce_gt.repository.UserRepository;

@Service("reportNotificationsLogic")
public class ReportNotificationsLogic {

    @Autowired
    HistoryNotificationRepository historyNotificationRepository;

    @Autowired
    UserRepository userRepository;

    public List<NotificationDTO> generarReporte() {
        List<HistorialNotificaciones> notificaciones = historyNotificationRepository.findAll();
        List<NotificationDTO> reporte = new ArrayList<>();
        for (HistorialNotificaciones notificacion : notificaciones) {
            String nombreUsuarioReceptor = userRepository.findById(notificacion.getIdUsuario()).getNombre();
            NotificationDTO dto = new NotificationDTO(notificacion.getId(), nombreUsuarioReceptor, notificacion.getTipoNotificacion(), notificacion.getMensaje(), notificacion.getFecha().toString(), false);
            reporte.add(dto);
        }
        return ordenarPorId(reporte);
    }

    private List<NotificationDTO> ordenarPorId(List<NotificationDTO> lista) {
        lista.sort((n1, n2) -> Integer.compare(n1.getId(), n2.getId()));
        return lista;
    }

}
