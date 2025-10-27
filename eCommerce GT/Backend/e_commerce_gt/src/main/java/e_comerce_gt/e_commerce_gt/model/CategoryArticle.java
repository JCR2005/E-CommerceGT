package e_comerce_gt.e_commerce_gt.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "categoria_articulo")
@IdClass(CategoryArticleId.class)
public class CategoryArticle {

    @Id
    @Column(name = "id_articulo")
    private int idArticulo;

    @Id
    @Column(name = "id_categoria")
    private int idCategoria;

    @ManyToOne
    @JoinColumn(
            name = "id_articulo",
            referencedColumnName = "id",
            insertable = false,
            updatable = false,
            foreignKey = @ForeignKey(name = "fk_categoria_articulo_articulo")
    )
    private Article articulo;

    @ManyToOne
    @JoinColumn(
            name = "id_categoria",
            referencedColumnName = "id",
            insertable = false,
            updatable = false,
            foreignKey = @ForeignKey(name = "fk_categoria_articulo_categoria")
    )

    private Category categoria;

    public CategoryArticle() {
    }

    public CategoryArticle(int idArticulo, int idCategoria) {
        this.idArticulo = idArticulo;
        this.idCategoria = idCategoria;
    }

    public int getIdArticulo() {
        return idArticulo;
    }

    public void setIdArticulo(int idArticulo) {
        this.idArticulo = idArticulo;
    }

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    public Article getArticulo() {
        return articulo;
    }

    public Category getCategoria() {
        return categoria;
    }
}
