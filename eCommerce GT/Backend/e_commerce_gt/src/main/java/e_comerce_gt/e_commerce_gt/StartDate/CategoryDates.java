package e_comerce_gt.e_commerce_gt.StartDate;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import e_comerce_gt.e_commerce_gt.model.Category;
import e_comerce_gt.e_commerce_gt.repository.CategoryRepository;
import jakarta.annotation.PostConstruct;

@Component
public class CategoryDates {

    @Autowired
    CategoryRepository categoryRepository;

    @PostConstruct
    public void saveDate() {
        if (categoryRepository.findAll().isEmpty()) {
            categoryRepository.deleteAll();
            List<Category> categorias = List.of(
                    new Category("Tecnología y Electrónica"),
                    new Category("Moda y Accesorios"),
                    new Category("Hogar y Decoración"),
                    new Category("Deportes y Fitness"),
                    new Category("Automotriz y Vehículos"),
                    new Category("Arte, Libros y Entretenimiento"),
                    new Category("Salud y Belleza"),
                    new Category("Juguetes y Bebés"),
                    new Category("Servicios (No Productos Físicos)"),
                    new Category("Condición: Nuevo"),
                    new Category("Condición: Semi Nuevo"),
                    new Category("Condición: Usado Bueno"),
                    new Category("Condición: Usado con Detalle"),
                    new Category("Oferta Especial"),
                    new Category("Liquidación Final"),
                    new Category("Envío Gratis"),
                    new Category("Top Ventas"),
                    new Category("Preventa"),
                    new Category("Accesorios"),
                    new Category("Repuestos / Piezas"),
                    new Category("Artículo de Colección"),
                    new Category("Hecho a Mano / Artesanal"),
                    new Category("Producto Digital / Descargable")
            );

            categoryRepository.saveAll(categorias);
        }

    }

}
