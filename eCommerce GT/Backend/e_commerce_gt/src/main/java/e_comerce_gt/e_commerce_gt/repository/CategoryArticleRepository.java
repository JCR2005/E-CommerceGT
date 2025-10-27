package e_comerce_gt.e_commerce_gt.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import e_comerce_gt.e_commerce_gt.model.CategoryArticle;
import e_comerce_gt.e_commerce_gt.model.CategoryArticleId;

@Repository
public interface CategoryArticleRepository extends JpaRepository<CategoryArticle, CategoryArticleId> {

    List<CategoryArticle> findByIdArticulo(int idArticulo);
}
