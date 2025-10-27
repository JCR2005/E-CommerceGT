package e_comerce_gt.e_commerce_gt.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import e_comerce_gt.e_commerce_gt.model.pago;

@Repository
public interface PagoRepository extends JpaRepository<pago, Integer> {

    pago findById(int id);

}
