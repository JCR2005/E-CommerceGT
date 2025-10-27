package e_comerce_gt.e_commerce_gt.controller.controllersClientes;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import e_comerce_gt.e_commerce_gt.Logic.ClienteLogic.CarritoLogic;
import e_comerce_gt.e_commerce_gt.Logic.ClienteLogic.TarjetaLogic;
import e_comerce_gt.e_commerce_gt.Logic.ClienteLogic.VentaLogic;
import e_comerce_gt.e_commerce_gt.model.ItemCarrito;
import e_comerce_gt.e_commerce_gt.model.tarjeta;
import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/cliente/carrito")
public class carritoController {

    @Autowired
    private CarritoLogic carritoLogic;

    @Autowired
    TarjetaLogic tarjetaLogic;

    @Autowired
    private VentaLogic ventaLogic;

    @GetMapping("/numero de articulos-carro")
    public ResponseEntity<Integer> añadirArticuloCarro(HttpServletRequest request) {
        Integer idUsuario = (Integer) request.getAttribute("userId");

        int cantidadArticulos = carritoLogic.obtenerNumeroArticulosCarrito(idUsuario);
        return ResponseEntity.ok(cantidadArticulos);
    }

    @GetMapping("/items-carrito")
    public ResponseEntity<List<ItemCarrito>> getArticulosCarro(HttpServletRequest request) throws IOException {
        Integer idUsuario = (Integer) request.getAttribute("userId");

        List<ItemCarrito> articulos = carritoLogic.obtenerArticulosCarrito(idUsuario);
        return ResponseEntity.ok(articulos);
    }

    @PostMapping("/guardar-tarjeta")
    public ResponseEntity<String> guardarTarjeta(HttpServletRequest request, @RequestBody tarjeta tarjeta) {
        Integer idUsuario = (Integer) request.getAttribute("userId");
        tarjeta.setIdUsuario(idUsuario);
        Map<String, String> response = new HashMap<>();

        if (tarjetaLogic.registrarTarjeta(tarjeta)) {

            response.put("message", "Tarjeta guardada exitosamente");
            return ResponseEntity.status(HttpStatus.CREATED).build();
        } else {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("La tarjeta ya existe");
        }
    }

    /**
     * @param request
     * @return
     */
    @GetMapping("/mis-tarjetas")
    public ResponseEntity<List<tarjeta>> getMisTarjetas(HttpServletRequest request) {
        Integer idUsuario = (Integer) request.getAttribute("userId");
        List<tarjeta> tarjetas = tarjetaLogic.obtenerTarjetasPorUsuario(idUsuario);
        return ResponseEntity.ok(tarjetas);
    }

    @PostMapping("/eliminar-tarjeta")
    public ResponseEntity<String> eliminarTarjeta(@RequestBody Map<String, Integer> request) {
        System.out.println("ID Tarjeta recibido para eliminar: " + request.get("id"));
        int idTarjeta = request.get("id");

        if (tarjetaLogic.eliminarTarjeta(idTarjeta)) {
            return ResponseEntity.status(HttpStatus.OK).build();
        } else {

            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Tarjeta no encontrada");

        }

    }

    @PostMapping("/eliminar-item-carrito")
    public ResponseEntity<String> eliminarItemCarrito(HttpServletRequest request, @RequestBody Map<String, Integer> body) {

        Integer idUsuario = (Integer) request.getAttribute("userId");
        System.out.println("ID Item recibido para eliminar: " + body.get("id"));
        int idItem = body.get("id");

        if (carritoLogic.eliminarArticuloDelCarrito(idItem, idUsuario)) {
            return ResponseEntity.status(HttpStatus.OK).build();
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Item no encontrado");
        }
    }

    @PostMapping("/cambiar-cantidad-itemCarrito")
    public ResponseEntity<String> cambiarCantidadItemCarrito(HttpServletRequest request, @RequestBody Map<String, Integer> body) {

        Integer idUsuario = (Integer) request.getAttribute("userId");
        int idItem = body.get("id");
        int nuevaCantidad = body.get("cantidad");

        if (carritoLogic.cambiarCantidadArticuloCarrito(idItem, idUsuario, nuevaCantidad)) {
            return ResponseEntity.status(HttpStatus.OK).build();
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Item no encontrado o cantidad inválida");
        }
    }

    @PostMapping("/pago-carrito")
    public ResponseEntity<String> pagoCarrito(HttpServletRequest request, @RequestBody Map<String, String> body) {

        Integer idUsuario = (Integer) request.getAttribute("userId");
        String numeroTarjeta = body.get("numeroTarjeta");
        String fechaCompra = body.get("fechaCompra");
        if (!carritoLogic.validarStockArticulos(idUsuario)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        } else {
            ventaLogic.ejecutarPagoCarrito(idUsuario, numeroTarjeta, fechaCompra);
        }
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @GetMapping("/vaciar-carrito")
    public ResponseEntity<String> vaciarCarrito(HttpServletRequest request) {
        Integer idUsuario = (Integer) request.getAttribute("userId");
        carritoLogic.vaciarCarrito(idUsuario);
        System.out.println("entoroooooo");
        return ResponseEntity.status(HttpStatus.OK).build();
    }

}
