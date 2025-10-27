package e_comerce_gt.e_commerce_gt.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import e_comerce_gt.e_commerce_gt.model.Article;
import e_comerce_gt.e_commerce_gt.model.Estatus;

@Repository
public interface ArticleRepository extends JpaRepository<Article, Integer> {

    List<Article> findByEstatusAndIdCliente(Estatus estatus, int idCliente);

    List<Article> findByEstatus(Estatus estatus);

    Article findById(int id);

    List<Article> findByIdCliente(int idCliente);
}
