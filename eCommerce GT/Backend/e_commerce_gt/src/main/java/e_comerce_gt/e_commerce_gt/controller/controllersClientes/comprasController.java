package e_comerce_gt.e_commerce_gt.controller.controllersClientes;

import java.io.IOException;
import java.net.MalformedURLException;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import e_comerce_gt.e_commerce_gt.DTO.ArticleDTO;
import e_comerce_gt.e_commerce_gt.Logic.ClienteLogic.CarritoLogic;
import e_comerce_gt.e_commerce_gt.Logic.ClienteLogic.getArticles;
import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/cliente/compras")
public class comprasController {

    @Autowired
    private getArticles getArticles;

    @Autowired
    private CarritoLogic carritoLogic;

    @GetMapping("/articulos-en-venta")
    public ResponseEntity<List<ArticleDTO>> getArticulosEnVenta(HttpServletRequest request, @RequestParam String estado) throws IOException {

        List<ArticleDTO> articulos = getArticles.obtenerArticulosEnVenta(estado);
        return ResponseEntity.ok(articulos);

    }

    @GetMapping("/articulos-en-venta-por-categorias")
    public ResponseEntity<List<ArticleDTO>> getArticulosEnVentaPorCategorias(HttpServletRequest request, @RequestParam String estado) throws IOException {

        List<ArticleDTO> articulos = getArticles.obtenerArticulosEnVenta(estado);
        return ResponseEntity.ok(articulos);

    }

    @GetMapping("/compra-articulo")
    public ResponseEntity<ArticleDTO> getArticulo(HttpServletRequest request, @RequestParam int id) throws MalformedURLException, IOException {
        ArticleDTO articulo = getArticles.obtenerArticuloPorID(id);
        return ResponseEntity.ok(articulo);

    }

    @PostMapping("/añadir-articulo-carro")
    public ResponseEntity<String> añadirArticuloCarro(HttpServletRequest request, @RequestBody Map<String, Integer> body) {
        Integer idUsuario = (Integer) request.getAttribute("userId");
        Integer idArticulo = body.get("idArticulo");
        Integer cantidadArticulos = body.get("cantidadArticulos");

        System.out.println("ID Usuario: " + idUsuario);
        System.out.println("ID Articulo: " + idArticulo);
        System.out.println("Cantidad Articulos: " + cantidadArticulos);
        carritoLogic.iniciarCarrito(idUsuario, idArticulo, cantidadArticulos);
        return ResponseEntity.ok("Articulo añadido al carro de compras");
    }

}
