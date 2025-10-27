package e_comerce_gt.e_commerce_gt.model;

public class CategoryArticleId {

    private int idArticulo;
    private int idCategoria;

    public CategoryArticleId() {
    }

    @Override
    public int hashCode() {
        return idArticulo + idCategoria;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CategoryArticleId)) {
            return false;
        }
        CategoryArticleId other = (CategoryArticleId) obj;
        return idArticulo == other.idArticulo && idCategoria == other.idCategoria;
    }
}
