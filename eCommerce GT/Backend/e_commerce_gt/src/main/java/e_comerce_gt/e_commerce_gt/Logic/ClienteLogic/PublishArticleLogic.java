package e_comerce_gt.e_commerce_gt.Logic.ClienteLogic;

import java.io.FileOutputStream;
import java.io.OutputStream;
import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import e_comerce_gt.e_commerce_gt.DTO.ArticleDTO;
import e_comerce_gt.e_commerce_gt.Responces.ResponcesCliente.VentasResponce;
import e_comerce_gt.e_commerce_gt.model.Article;
import e_comerce_gt.e_commerce_gt.model.CategoryArticle;
import e_comerce_gt.e_commerce_gt.model.Estatus;
import e_comerce_gt.e_commerce_gt.repository.ArticleRepository;
import e_comerce_gt.e_commerce_gt.repository.CategoryArticleRepository;

@Service
public class PublishArticleLogic {

    @Autowired
    private ArticleRepository articleRepository;

    @Autowired
    private CategoryArticleRepository categoryArticleRepository;

    private Article article;
    private final String ruta = "/home/carlos/Documentos/Manejo-e-Implementaci-n-de-Archivos/eCommerce GT/imagenesArticulos";
    private String nombre = "";
    private int idCliente = 0;
    private String descripcion = "";
    private double precio = 0.0;
    private int stock = 0;
    private String imageB64 = "";
    private List<Integer> categorias = new ArrayList();
    private String estado = "";
    private LocalDate fecha = null;

    private final VentasResponce ventasResponce = new VentasResponce();

    public PublishArticleLogic() {

    }

    public void iniciarProceso(ArticleDTO dto, int idCliente) {

        this.obtenerDatos(dto, idCliente);

        if (!this.addArticulo()) {
            return;

        } else if (!this.agregarCategorias()) {
            return;

        } else if (!this.combertirImagen()) {
            return;

        }
        this.ventasResponce.setMensaje("El articulo fue regitrado exitosamente, ");
    }

    private void obtenerDatos(ArticleDTO dto, int idCliente) {
        this.nombre = dto.getNombre();
        this.idCliente = idCliente;
        this.descripcion = dto.getDescripcion();
        this.precio = dto.getPrecio();
        this.stock = dto.getStock();
        this.imageB64 = dto.getImagenB64();
        this.categorias = dto.getCategorias();
        this.estado = dto.getEstado();
        this.fecha = dto.getFecha();
    }

    public boolean addArticulo() {
        try {
            Article atc = new Article(
                    this.idCliente,
                    this.nombre,
                    this.descripcion,
                    this.precio,
                    this.stock,
                    "",
                    this.estado,
                    Estatus.revisando,
                    Date.valueOf(this.fecha));
            this.article = articleRepository.save(atc);
            return true;
        } catch (Exception e) {
            this.ventasResponce.setMensaje("Error al registrar articulo, intenta de nuevo.");
            System.err.println(e.getMessage());
            return false;
        }
    }

    public void guardarImagen(byte[] imagenBytes, String rutaSalida) {
        rutaSalida = rutaSalida + "/" + this.article.getId() + "_" + this.article.getNombre() + ".png";
        try (OutputStream out = new FileOutputStream(rutaSalida)) {
            out.write(imagenBytes);
            this.article.setUrlImage(rutaSalida);
            articleRepository.save(this.article);
        } catch (Exception e) {
            this.ventasResponce.setMensaje("Error al guardar la imagen.");
        }
    }

    public boolean combertirImagen() {
        try {
            if (this.imageB64.contains(",")) {
                this.imageB64 = this.imageB64.split(",")[1];
            }

            byte[] imagenBytes = Base64.getDecoder().decode(this.imageB64);

            this.guardarImagen(imagenBytes, this.ruta);
            return true;
        } catch (Exception e) {
            this.ventasResponce.setMensaje(" Error al trata la imagen.");
            return false;
        }
    }

    public boolean agregarCategorias() {

        if (categorias.isEmpty()) {
            this.ventasResponce.setMensaje("Debe seleccionar por lo menos una categoria");
            return false;
        } else {
            for (int id_categoria : categorias) {
                CategoryArticle categoryArticle = new CategoryArticle(this.article.getId(), id_categoria);
                categoryArticleRepository.save(categoryArticle);
            }
            return true;
        }
    }

    public void crearCategorias() {

    }

    public VentasResponce getResponce() {

        return this.ventasResponce;
    }

    public List<Integer> getCategorias() {
        return categorias;
    }

    public void setCategorias(List<Integer> categorias) {
        this.categorias = categorias;
    }
}
