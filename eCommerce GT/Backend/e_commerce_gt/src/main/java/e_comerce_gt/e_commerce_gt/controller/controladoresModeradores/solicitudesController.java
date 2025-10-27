package e_comerce_gt.e_commerce_gt.controller.controladoresModeradores;

import java.io.IOException;
import java.net.MalformedURLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import e_comerce_gt.e_commerce_gt.DTO.ArticleDTO;
import e_comerce_gt.e_commerce_gt.Logic.ModeradorLogic.getArticles;
import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/moderador/solicitudes")
public class solicitudesController {

    @Autowired
    private getArticles getArticles;

    @GetMapping("/articulos-en-revision")
    public ResponseEntity<List<ArticleDTO>> getArticulosEnRevision(HttpServletRequest request, @RequestParam String estado) {

        List<ArticleDTO> articulos = getArticles.obtenerArticulosEnRevision(estado);
        return ResponseEntity.ok(articulos);

    }

    @GetMapping("/articulo-por-id")
    public ResponseEntity<ArticleDTO> getArticulos(HttpServletRequest request, @RequestParam int id) throws MalformedURLException, IOException {
        ArticleDTO articulo = getArticles.obtenerArticuloPorID(id);
        return ResponseEntity.ok(articulo);

    }

}
