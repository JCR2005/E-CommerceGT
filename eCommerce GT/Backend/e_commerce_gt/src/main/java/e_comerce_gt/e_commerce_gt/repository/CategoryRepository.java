package e_comerce_gt.e_commerce_gt.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import e_comerce_gt.e_commerce_gt.model.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Integer> {

    Category findById(int id);
}
