package e_comerce_gt.e_commerce_gt.controller.controllersClientes;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import e_comerce_gt.e_commerce_gt.DTO.ArticleDTO;
import e_comerce_gt.e_commerce_gt.Logic.ClienteLogic.PublishArticleLogic;
import e_comerce_gt.e_commerce_gt.Logic.ClienteLogic.getArticles;
import e_comerce_gt.e_commerce_gt.Responces.ResponcesCliente.VentasResponce;
import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/cliente/ventas")
public class ventasController {

    @Autowired
    private PublishArticleLogic publishArticleLogic;

    @Autowired
    private getArticles getArticlesAprovate;

    @PostMapping("/publicar-articulo")
    public ResponseEntity<VentasResponce> signup(@RequestBody ArticleDTO dto, HttpServletRequest request) {

        Integer idUsuario = (Integer) request.getAttribute("userId");
        if (idUsuario == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        publishArticleLogic.iniciarProceso(dto, idUsuario);

        return ResponseEntity.status(HttpStatus.CREATED).body(publishArticleLogic.getResponce());

    }

    @GetMapping("/mis-articulos-publicados-aprobados")
    public ResponseEntity<List<ArticleDTO>> getArticulosPublicadorAprobados(HttpServletRequest request, @RequestParam String estado) {
        Integer idUsuario = (Integer) request.getAttribute("userId");

        List<ArticleDTO> articulos = getArticlesAprovate.obtenerArticulosEnRevisionPorCliente(idUsuario, estado);
        return ResponseEntity.ok(articulos);

    }

}
