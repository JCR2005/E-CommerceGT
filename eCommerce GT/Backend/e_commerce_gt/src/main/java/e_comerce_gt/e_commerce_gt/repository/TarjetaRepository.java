package e_comerce_gt.e_commerce_gt.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import e_comerce_gt.e_commerce_gt.model.tarjeta;

public interface TarjetaRepository extends JpaRepository<tarjeta, Integer> {

    tarjeta findByNumeroTarjeta(String numeroTarjeta);
}
