package e_comerce_gt.e_commerce_gt.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import e_comerce_gt.e_commerce_gt.model.ArticleCarrito;

@Repository
public interface ArticleCarritoRepository extends JpaRepository<ArticleCarrito, Integer> {

    List<ArticleCarrito> findByCarritoId(int idCarrito);

    ArticleCarrito findByIdAndCarritoId(int id, int idCarrito);

    ArticleCarrito findById(int id);

}
