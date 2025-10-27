package e_comerce_gt.e_commerce_gt.controller.controladoresAdministación;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import e_comerce_gt.e_commerce_gt.DTO.NotificationDTO;
import e_comerce_gt.e_commerce_gt.DTO.Top10CCMAEVDTO;
import e_comerce_gt.e_commerce_gt.DTO.Top10CCMPDTO;
import e_comerce_gt.e_commerce_gt.Logic.AdministracionLogic.ReportNotificationsLogic;
import e_comerce_gt.e_commerce_gt.Logic.AdministracionLogic.ReportTop10CCMP;
import e_comerce_gt.e_commerce_gt.Logic.AdministracionLogic.ReportTop10CCMPEV;

@RestController
@RequestMapping("/administration/reports")
public class ReportsController {

    @Autowired
    ReportNotificationsLogic reportNotificationsLogic;

    @Autowired
    ReportTop10CCMPEV reportTop10CCMPEV;

    @Autowired
    ReportTop10CCMP reportTop10CCMP;

    @GetMapping("/Notifications-report")
    public ResponseEntity<List<NotificationDTO>> getNotificationsReport() {

        List<NotificationDTO> notifications = reportNotificationsLogic.generarReporte();
        return ResponseEntity.ok().body(notifications);
    }

    @GetMapping("/Top10CCMPEV-report")
    public ResponseEntity<List<Top10CCMAEVDTO>> getTop10CCMPEVReport() {

        List<Top10CCMAEVDTO> report = reportTop10CCMPEV.generarReporte();
        return ResponseEntity.ok().body(report);
    }

    @GetMapping("/Top10CCMP-report")
    public ResponseEntity<List<Top10CCMPDTO>> getTop10CCMPReport() {

        List<Top10CCMPDTO> report = reportTop10CCMP.generarReporte();
        return ResponseEntity.ok().body(report);
    }

    @GetMapping("/Top10CCMP-report-filtrado")
    public ResponseEntity<List<Top10CCMPDTO>> getTop10CCMPReportFiltrado(
            @RequestParam("fechaInicio") String fechaInicio,
            @RequestParam("fechaFin") String fechaFin) {

        System.out.println("Fecha inicio: " + fechaInicio);
        System.out.println("Fecha fin: " + fechaFin);

        List<Top10CCMPDTO> report = reportTop10CCMP.generarReporteFiltrado(fechaInicio, fechaFin);
        return ResponseEntity.ok().body(report);
    }
}
