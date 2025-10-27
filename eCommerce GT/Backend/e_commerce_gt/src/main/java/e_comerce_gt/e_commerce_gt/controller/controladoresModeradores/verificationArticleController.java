package e_comerce_gt.e_commerce_gt.controller.controladoresModeradores;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import e_comerce_gt.e_commerce_gt.Logic.ModeradorLogic.VerificationArticle;

@RestController
@RequestMapping("/moderador/verificacion-articulos")
public class verificationArticleController {

    @Autowired
    private VerificationArticle verificationArticle;

    @PostMapping("/verificar-articulo")
    public ResponseEntity<String> verificarArticulo(@RequestBody Map<String, String> body) {
        int idArticulo = Integer.parseInt(body.get("idArticulo"));
        boolean aprobado = Boolean.parseBoolean(body.get("estatus"));
        verificationArticle.verifyArticle(idArticulo, aprobado);
        return ResponseEntity.ok("Proceso de verificación completado");
    }

}
