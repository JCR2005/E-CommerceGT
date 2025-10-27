package e_comerce_gt.e_commerce_gt.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import e_comerce_gt.e_commerce_gt.model.HistorialNotificaciones;

@Repository
public interface HistoryNotificationRepository extends JpaRepository<HistorialNotificaciones, Integer> {

    HistorialNotificaciones findById(int id);
}
