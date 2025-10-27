package e_comerce_gt.e_commerce_gt.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import e_comerce_gt.e_commerce_gt.model.venta;

@Repository
public interface VentaRepository extends JpaRepository<venta, Integer> {

    venta findById(int id);

    List<venta> findByIdUsuario(int idUsuario);
}
