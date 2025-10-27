package e_comerce_gt.e_commerce_gt.Logic.ClienteLogic;

import java.sql.Date;
import java.time.LocalDateTime;
import java.util.Calendar;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import e_comerce_gt.e_commerce_gt.model.Article;
import e_comerce_gt.e_commerce_gt.model.ArticleCarrito;
import e_comerce_gt.e_commerce_gt.model.Carrito;
import e_comerce_gt.e_commerce_gt.model.HistorialNotificaciones;
import e_comerce_gt.e_commerce_gt.model.User;
import e_comerce_gt.e_commerce_gt.model.venta;
import e_comerce_gt.e_commerce_gt.repository.ArticleCarritoRepository;
import e_comerce_gt.e_commerce_gt.repository.ArticleRepository;
import e_comerce_gt.e_commerce_gt.repository.CarritoRepository;
import e_comerce_gt.e_commerce_gt.repository.HistoryNotificationRepository;
import e_comerce_gt.e_commerce_gt.repository.UserRepository;
import e_comerce_gt.e_commerce_gt.repository.VentaRepository;
import e_comerce_gt.e_commerce_gt.service.EmailService;
import e_comerce_gt.e_commerce_gt.utilis.estadoVenta;

@Service("ventaLogic")
public class VentaLogic {

    @Autowired
    CarritoRepository carritoRepository;

    @Autowired
    ArticleCarritoRepository articleCarritoRepository;

    @Autowired
    ArticleRepository articleRepository;

    @Autowired
    private HistoryNotificationRepository historyNotificationRepository;

    @Autowired
    VentaRepository ventaRepository;

    @Autowired
    UserRepository userRepository;

    @Autowired
    private final pagoLogic pagoLogic = new pagoLogic();

    private final EmailService emailService;

    public VentaLogic(EmailService emailService) {
        this.emailService = emailService;
    }

    public void ejecutarPagoCarrito(int idUsuario, String numeroTarjeta, String fechaCompra) {
        Date fecha = Date.valueOf(fechaCompra);
        registrarVenta(numeroTarjeta, idUsuario, fecha);
    }

    public void registrarVenta(String numeroTarjeta, int idUsuario, Date fechaCompra) {

        int idCarrito = obtenerIdCarritoPorIdUsuario(idUsuario);
        List<ArticleCarrito> articulosEnCarrito = articleCarritoRepository.findByCarritoId(idCarrito);

        for (ArticleCarrito articulo : articulosEnCarrito) {
            venta nuevaVenta = new venta(0, articulo.getIdArticulo(), idUsuario, articulo.getCantidad(), fechaCompra, estadoVenta.EN_RUTA);
            ventaRepository.save(nuevaVenta);
            actualizarStockArticulos(articulo);
            generarPago(articulo, nuevaVenta, numeroTarjeta);

            enviarNotificacionCompra(idUsuario, idCarrito, fechaCompra);
            vaciarCarrito(idUsuario);
        }

    }

    public void vaciarCarrito(int idUsuario) {
        int idCarrito = obtenerIdCarritoPorIdUsuario(idUsuario);
        List<ArticleCarrito> articulosEnCarrito = articleCarritoRepository.findByCarritoId(idCarrito);
        for (ArticleCarrito articulo : articulosEnCarrito) {
            articleCarritoRepository.delete(articulo);
        }
    }

    public void generarPago(ArticleCarrito articulo, venta nuevaVenta, String numeroTarjeta) {
        double montoTotal = calcularMontoTotalVenta(articulo);
        pagoLogic.procesarPago(nuevaVenta, montoTotal, nuevaVenta.getFechaVenta(), numeroTarjeta);
    }

    public void actualizarStockArticulos(ArticleCarrito articulo) {

        int stockActual = articleRepository.findById(articulo.getIdArticulo()).getStock();
        int nuevoStock = stockActual - articulo.getCantidad();
        articleRepository.findById(articulo.getIdArticulo()).setStock(nuevoStock);
        articleRepository.save(articleRepository.findById(articulo.getIdArticulo()));

    }

    private double calcularMontoTotalVenta(ArticleCarrito articulo) {
        double precioArticulo = articleRepository.findById(articulo.getIdArticulo()).getPrecio();
        return precioArticulo * articulo.getCantidad();

    }

    private int obtenerIdCarritoPorIdUsuario(int idUsuario) {
        Carrito carrito = carritoRepository.findByIdCliente(idUsuario);
        if (carrito != null) {
            return carrito.getId();
        }
        return -1;
    }

    private String generarSubjectNotificacion(int idUsuario) {
        User user = userRepository.findById(idUsuario);
        return "Confirmación de compra - ¡Gracias por tu compra, " + user.getNombre() + "!";
    }

    private void enviarNotificacionCompra(int idUsuario, int idCarrito, Date fechaCompra) {
        String subject = generarSubjectNotificacion(idUsuario);
        String body = generarBodyNotificacion(idUsuario, idCarrito, fechaCompra);
        sendEmail(userRepository.findById(idUsuario).getCorreo(), subject, body);
        addNotificationToHistory(idUsuario, "exito", body);
    }

    private String generarBodyNotificacion(int idUsuario, int idCarrito, Date fechaCompra) {
        User user = userRepository.findById(idUsuario);
        StringBuilder body = new StringBuilder();

        body.append("¡Felicidades ").append(user.getNombre()).append("!\n\n")
                .append("Tu compra ha sido procesada con éxito.\n")
                .append("Gracias por comprar con nosotros.\n\n")
                .append("Detalles de tu compra:\n");

        List<ArticleCarrito> articulosEnCarrito = articleCarritoRepository.findByCarritoId(idCarrito);

        for (ArticleCarrito articulo : articulosEnCarrito) {
            Article art = articleRepository.findById(articulo.getIdArticulo());
            Date fechaEstimadaEntrega = calcularFechaEstimadaEntrega(fechaCompra);

            body.append("- Artículo: ").append(art.getNombre())
                    .append("\n  Cantidad: ").append(articulo.getCantidad())
                    .append("\n  Precio unitario: ").append(art.getPrecio())
                    .append("\n  Monto total: ").append(calcularMontoTotalVenta(articulo))
                    .append("\n  Estado de entrega: ").append(estadoVenta.EN_RUTA)
                    .append("\n  Fecha estimada de entrega: ").append(fechaEstimadaEntrega)
                    .append("\n--------------------------------------------------\n");
        }

        body.append("\nAtentamente,\nEl equipo de e-Commerce GT.");
        System.out.println("DEBUG generarBodyNotificacion -> body=" + body.toString());
        return body.toString();
    }

    public void sendEmail(String to, String subject, String body) {
        emailService.sendSimpleEmail(to, subject, body);
    }

    private Date calcularFechaEstimadaEntrega(Date fechaCompra) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(fechaCompra);
        cal.add(Calendar.DAY_OF_MONTH, 5);
        return new Date(cal.getTimeInMillis());
    }

    private void addNotificationToHistory(int idCliente, String subject, String body) {
        HistorialNotificaciones historial = new HistorialNotificaciones(idCliente, subject, body, Date.valueOf(LocalDateTime.now().toLocalDate()));
        historyNotificationRepository.save(historial);
    }
}
