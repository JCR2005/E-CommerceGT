package e_comerce_gt.e_commerce_gt.Logic.ClienteLogic;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import e_comerce_gt.e_commerce_gt.DTO.ArticleDTO;
import e_comerce_gt.e_commerce_gt.model.Article;
import e_comerce_gt.e_commerce_gt.model.CategoryArticle;
import e_comerce_gt.e_commerce_gt.model.Estatus;
import e_comerce_gt.e_commerce_gt.repository.ArticleRepository;
import e_comerce_gt.e_commerce_gt.repository.CategoryArticleRepository;
import e_comerce_gt.e_commerce_gt.repository.CategoryRepository;
import e_comerce_gt.e_commerce_gt.repository.UserRepository;
import io.jsonwebtoken.io.IOException;

@Service("getArticlesCliente")
public class getArticles {

    @Autowired
    private ArticleRepository articleRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CategoryArticleRepository categoryArticleRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    public List<ArticleDTO> obtenerArticulosEnRevisionPorCliente(int idCliente, String estado) {

        List<ArticleDTO> articulosEnRevisionDTO = new ArrayList<>();
        List<Article> articulosEnRevision = articleRepository.findByEstatusAndIdCliente(Estatus.valueOf(estado), idCliente);

        for (Article articulo : articulosEnRevision) {
            ArticleDTO dto = new ArticleDTO();
            dto.setIdArticulo(articulo.getId());
            dto.setNombre(articulo.getNombre());
            dto.setFecha(articulo.getFecha().toLocalDate());
            dto.setEstatus(articulo.getEstatus());
            articulosEnRevisionDTO.add(dto);
            System.out.println("Artículo en revisión: " + articulo.getNombre());
        }
        return articulosEnRevisionDTO;
    }

    public List<ArticleDTO> obtenerArticulosEnVenta(String estado) throws java.io.IOException {

        List<ArticleDTO> articulosEnVentaDTO = new ArrayList<>();
        List<Article> articulosEnVenta = articleRepository.findByEstatus(Estatus.valueOf(estado));

        for (Article articulo : articulosEnVenta) {
            ArticleDTO dto = new ArticleDTO();
            dto.setIdArticulo(articulo.getId());
            dto.setNombre(articulo.getNombre());
            dto.setFecha(articulo.getFecha().toLocalDate());
            dto.setPrecio(articulo.getPrecio());
            dto.setEstatus(articulo.getEstatus());

            dto.setImagenB64(obtenerImagenBase64(articulo.getUrlImage()));
            articulosEnVentaDTO.add(dto);
            System.out.println("Artículo en venta: " + articulo.getNombre());
        }
        return articulosEnVentaDTO;
    }

    public ArticleDTO obtenerArticuloPorID(int id) throws MalformedURLException, java.io.IOException {

        Article articulo = articleRepository.findById(id);

        ArticleDTO dto = new ArticleDTO();
        dto.setIdArticulo(articulo.getId());
        dto.setNombre(articulo.getNombre());
        dto.setFecha(articulo.getFecha().toLocalDate());
        dto.setNombreCliente(userRepository.findById(articulo.getIdCliente()).getNombre());
        dto.setDescripcion(articulo.getDescripcion());
        dto.setPrecio(articulo.getPrecio());
        dto.setStock(articulo.getStock());
        dto.setEstatus(articulo.getEstatus());
        dto.setEstado(articulo.getCondicion());
        dto.setImagenB64(obtenerImagenBase64(articulo.getUrlImage()));
        dto.setNombresCategorias(obtenerCategorias(articulo.getId()));

        return dto;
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

    private ArrayList<String> obtenerCategorias(int idArticulo) {

        List<CategoryArticle> categorias = categoryArticleRepository.findByIdArticulo(idArticulo);
        ArrayList<String> nombresCategorias = new ArrayList<>();
        for (CategoryArticle categoria : categorias) {
            nombresCategorias.add(categoryRepository.findById(categoria.getIdCategoria()).getNombre());
        }
        return nombresCategorias;
    }
}
