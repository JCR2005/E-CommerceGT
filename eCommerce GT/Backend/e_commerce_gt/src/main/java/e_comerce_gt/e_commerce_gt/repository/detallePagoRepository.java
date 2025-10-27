package e_comerce_gt.e_commerce_gt.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import e_comerce_gt.e_commerce_gt.model.detallePago;

@Repository
public interface detallePagoRepository extends JpaRepository<detallePago, Integer> {

}
