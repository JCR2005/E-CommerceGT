package e_comerce_gt.e_commerce_gt.Logic.ClienteLogic;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import e_comerce_gt.e_commerce_gt.model.ArticleCarrito;
import e_comerce_gt.e_commerce_gt.model.Carrito;
import e_comerce_gt.e_commerce_gt.model.ItemCarrito;
import e_comerce_gt.e_commerce_gt.repository.ArticleCarritoRepository;
import e_comerce_gt.e_commerce_gt.repository.ArticleRepository;
import e_comerce_gt.e_commerce_gt.repository.CarritoRepository;
import io.jsonwebtoken.io.IOException;

@Service("carritoLogic")
public class CarritoLogic {

    @Autowired
    CarritoRepository carritoRepository;

    @Autowired
    ArticleCarritoRepository articleCarritoRepository;

    @Autowired
    ArticleRepository articleRepository;

    public CarritoLogic() {
    }

    public void iniciarCarrito(int idCliente, int idArticulo, int cantidadArticulos) {

        if (carritoRepository.findByIdCliente(idCliente) != null) {
            agregarArticuloAlCarrito(carritoRepository.findByIdCliente(idCliente).getId(), idArticulo, cantidadArticulos);
            System.out.println("Agregar artículo " + idArticulo + " al carrito del cliente " + idCliente);
        } else {

            System.out.println("Crear nuevo carrito para el cliente " + idCliente + " y agregar artículo " + idArticulo);
            crearCarrito(idCliente);
        }
    }

    private void crearCarrito(int idCliente) {
        Carrito nuevoCarrito = new Carrito(idCliente, true);
        carritoRepository.save(nuevoCarrito);
        System.out.println("Carrito creado para el cliente " + idCliente);
    }

    private void agregarArticuloAlCarrito(int idCarrito, int idArticulo, int cantidadArticulos) {
        System.out.println("entrando a agregar articulo al carrito");
        List<ArticleCarrito> articulosEnCarrito = articleCarritoRepository.findByCarritoId(idCarrito);
        System.out.println("Artículos en el carrito: " + articulosEnCarrito.size());

        ArticleCarrito articuloExistente = encontrarArticuloEnCarrito(articulosEnCarrito, idArticulo);
        if (articuloExistente != null) {
            actualizarCantidadArticulo(articuloExistente, cantidadArticulos, idArticulo);
            return;
        }

        boolean carritoVacio = articulosEnCarrito.isEmpty();
        crearArticuloEnCarrito(idCarrito, idArticulo, cantidadArticulos, carritoVacio);
    }

    private ArticleCarrito encontrarArticuloEnCarrito(List<ArticleCarrito> articulosEnCarrito, int idArticulo) {
        for (ArticleCarrito articulo : articulosEnCarrito) {
            if (articulo.getIdArticulo() == idArticulo) {
                return articulo;
            }
        }
        return null;
    }

    private void actualizarCantidadArticulo(ArticleCarrito articulo, int cantidadAdicional, int idArticulo) {

        int nuevaCantidad = articulo.getCantidad() + cantidadAdicional;
        if (nuevaCantidad > articleRepository.findById(idArticulo).getStock()) {
            System.out.println("No hay suficiente stock para el artículo " + idArticulo + ". Cantidad solicitada: " + nuevaCantidad + ", Stock disponible: " + articleRepository.findById(idArticulo).getStock());
            return;
        }

        articulo.setCantidad(nuevaCantidad);
        articleCarritoRepository.save(articulo);
        System.out.println("Cantidad del artículo " + articulo.getIdArticulo() + " actualizada a " + articulo.getCantidad());
    }

    private void crearArticuloEnCarrito(int idCarrito, int idArticulo, int cantidadArticulos, boolean carritoVacio) {
        if (carritoVacio) {
            System.out.println("Carrito vacío, agregando artículo " + idArticulo);
        } else {
            System.out.println("Agregando nuevo artículo " + idArticulo + " al carrito " + idCarrito);
        }
        if (cantidadArticulos > articleRepository.findById(idArticulo).getStock()) {
            System.out.println("No hay suficiente stock para el artículo " + idArticulo + ". Cantidad solicitada: " + cantidadArticulos + ", Stock disponible: " + articleRepository.findById(idArticulo).getStock());
            return;
        }
        ArticleCarrito nuevoArticuloCarrito = new ArticleCarrito();
        nuevoArticuloCarrito.setCarrito(carritoRepository.findById(idCarrito));
        nuevoArticuloCarrito.setIdArticulo(idArticulo);
        nuevoArticuloCarrito.setCantidad(cantidadArticulos);
        articleCarritoRepository.save(nuevoArticuloCarrito);
        System.out.println("Artículo " + idArticulo + " agregado al carrito " + idCarrito);
    }

    public int obtenerNumeroArticulosCarrito(int idCliente) {

        Carrito carrito = carritoRepository.findByIdCliente(idCliente);
        if (carrito == null) {
            return 0;
        }
        List<ArticleCarrito> articulosEnCarrito = articleCarritoRepository.findByCarritoId(carrito.getId());
        int totalArticulos = 0;
        for (ArticleCarrito articulo : articulosEnCarrito) {
            totalArticulos += articulo.getCantidad();
        }
        return totalArticulos;

    }

    public List<ItemCarrito> obtenerArticulosCarrito(int idCliente) throws java.io.IOException {

        Carrito carrito = carritoRepository.findByIdCliente(idCliente);
        if (carrito == null) {
            return null;
        }
        List<ItemCarrito> itemsCarrito = new ArrayList<>();

        List<ArticleCarrito> articulosEnCarrito = articleCarritoRepository.findByCarritoId(carrito.getId());

        for (ArticleCarrito item : articulosEnCarrito) {

            itemsCarrito.add(new ItemCarrito(calcularCantidadItemCarrito(item.getCantidad(), item.getIdArticulo(), item.getId()),
                    verDisponiblidad(item.getCantidad(),
                            item.getIdArticulo()),
                    item.getId(), item.getIdArticulo(),
                    obtenerImagenBase64(articleRepository.findById(item.getIdArticulo()).getUrlImage()),
                    articleRepository.findById(item.getIdArticulo()).getNombre(),
                    articleRepository.findById(item.getIdArticulo()).getPrecio(),
                    articleRepository.findById(item.getIdArticulo()).getStock()));
        }
        return itemsCarrito;
    }

    private int calcularCantidadItemCarrito(int cantidad, int idArticle, int idItemCarrito) {
        int stock = articleRepository.findById(idArticle).getStock();
        if (stock < cantidad) {
            ArticleCarrito articuloCarrito = articleCarritoRepository.findById(idItemCarrito);
            articuloCarrito.setCantidad(stock);
            articleCarritoRepository.save(articuloCarrito);
            return stock;
        }
        return cantidad;
    }

    private String obtenerImagenBase64(String url) throws java.io.IOException {
        if (url == null || url.isBlank()) {
            return "";
        }

        try (InputStream inputStream = new FileInputStream(new File(url))) {
            byte[] imageBytes = inputStream.readAllBytes();
            return Base64.getEncoder().encodeToString(imageBytes);
        } catch (IOException e) {
            System.err.println("No se pudo convertir la imagen a Base64 desde la ruta local " + url + ": " + e.getMessage());
            return "";
        }
    }

    boolean verDisponiblidad(int cantidad, int idArticle) {
        int stock = articleRepository.findById(idArticle).getStock();

        if (stock < cantidad) {
            return false;
        }
        return true;
    }

    private int obtenerIdCarritoPorIdUsuario(int idUsuario) {
        Carrito carrito = carritoRepository.findByIdCliente(idUsuario);
        if (carrito != null) {
            return carrito.getId();
        }
        return -1;
    }

    public boolean eliminarArticuloDelCarrito(int idArticleCarrito, int idUsuario) {
        int idCarrito = obtenerIdCarritoPorIdUsuario(idUsuario);
        if (idCarrito == -1) {
            return false;
        }
        ArticleCarrito articulo = articleCarritoRepository.findByIdAndCarritoId(idArticleCarrito, idCarrito);
        if (articulo != null) {
            articleCarritoRepository.delete(articulo);
            return true;
        }
        return false;
    }

    public void vaciarCarrito(int idUsuario) {
        int idCarrito = obtenerIdCarritoPorIdUsuario(idUsuario);
        if (idCarrito == -1) {
            return;
        }
        List<ArticleCarrito> articulosEnCarrito = articleCarritoRepository.findByCarritoId(idCarrito);
        articleCarritoRepository.deleteAll(articulosEnCarrito);
    }

    public boolean cambiarCantidadArticuloCarrito(int idArticleCarrito, int idUsuario, int nuevaCantidad) {
        int idCarrito = obtenerIdCarritoPorIdUsuario(idUsuario);
        if (idCarrito == -1) {
            return false;
        }
        ArticleCarrito articulo = articleCarritoRepository.findByIdAndCarritoId(idArticleCarrito, idCarrito);
        if (articulo != null) {
            articulo.setCantidad(nuevaCantidad);
            articleCarritoRepository.save(articulo);
            return true;
        }
        return false;
    }

    public boolean validarStockArticulos(int idUsuario) {
        int idCarrito = obtenerIdCarritoPorIdUsuario(idUsuario);
        if (idCarrito == -1) {
            return false;
        }
        List<ArticleCarrito> articulosEnCarrito = articleCarritoRepository.findByCarritoId(idCarrito);
        for (ArticleCarrito articulo : articulosEnCarrito) {
            int stockDisponible = articleRepository.findById(articulo.getIdArticulo()).getStock();
            if (articulo.getCantidad() > stockDisponible) {
                return false;
            }
        }
        return true;

    }

}
