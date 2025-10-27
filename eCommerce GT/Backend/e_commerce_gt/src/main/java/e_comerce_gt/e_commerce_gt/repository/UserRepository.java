package e_comerce_gt.e_commerce_gt.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import e_comerce_gt.e_commerce_gt.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

    User findById(int id);

    Optional<User> findByCorreo(String correo);

    /**
     * Busca un usuario por su correo electrónico.
     *
     * @param correo correo a buscar
     * @return Optional con el usuario si existe
     * @author Carlos Rodirguez
     */
    Optional<User> findByIdGoogle(String idGoogle);

    /**
     * Busca un usuario por su id de Google.
     *
     * @param idGoogle id de Google a buscar
     * @return Optional con el usuario si existe
     * @author Carlos Rodirguez
     */
    Optional<User> findByNombre(String nombre);

    /**
     * Busca un usuario por su nombre.
     *
     * @param nombre nombre a buscar
     * @return Optional con el usuario si existe
     * @author Carlos Rodirguez
     */
}
