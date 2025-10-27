package e_comerce_gt.e_commerce_gt.Logic.ClienteLogic;

import java.sql.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import e_comerce_gt.e_commerce_gt.model.detallePago;
import e_comerce_gt.e_commerce_gt.model.pago;
import e_comerce_gt.e_commerce_gt.model.venta;
import e_comerce_gt.e_commerce_gt.repository.PagoRepository;
import e_comerce_gt.e_commerce_gt.repository.detallePagoRepository;
import e_comerce_gt.e_commerce_gt.utilis.TipoDestinatario;

@Service("pagoLogic")
public class pagoLogic {

    @Autowired
    PagoRepository pagoRepository;

    @Autowired
    detallePagoRepository detallePagoRepository;

    public void procesarPago(venta venta, double monto, Date fecha, String tarjetaAsociada) {
        pago nuevoPago = new pago(0, venta, monto, fecha, tarjetaAsociada);

        pagoRepository.save(nuevoPago);
        generarPagoPagina(nuevoPago, monto * 0.05);
        generarPagoVendedor(nuevoPago, monto * 0.95);
    }

    public void generarPagoPagina(pago pago, double monto) {
        detallePago detalle = new detallePago(0, pago, TipoDestinatario.PAGINA, monto);
        detallePagoRepository.save(detalle);

    }

    public void generarPagoVendedor(pago pago, double monto) {
        detallePago detalle = new detallePago(0, pago, TipoDestinatario.VENDEDOR, monto);
        detallePagoRepository.save(detalle);
    }

}
