package com.tienda.repository;

import com.tienda.model.Producto;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Integer> {
    
    // Se crea una consulta derivada para recuperar solo los productos activos
    public List<Producto> findByActivoTrue();
    
    // Se crea una consulta derivada para recuperar los productos activos de una categoría específica
    public List<Producto> findByCategoriaIdCategoriaAndActivoTrueOrderByDescripcionAsc(Integer idCategoria);
    
    // Consulta derivada
    // Ejemplo de una consulta derivada para recuperar los productos de un rango de precios ordenados por precio
    public List<Producto> findByPrecioBetweenOrderByPrecioAsc(double precioTnf, double precioSup);
    
    // Consulta JPQL para recuperar los productos de un rango de precios ordenados por precio
    @Query(value="SELECT p from Producto p where p.precio BETWEEN :precioInf AND :precioSup ORDER by p.precio ASC")
    public List<Producto> consultaJPQL(@Param("precioInf") double precioInf, @Param("precioSup") double precioSup);

    // Consulta SQL para recuperar los productos de un rango de precios ordenados por precio
    @Query(nativeQuery=true,
            value="SELECT * from producto p WHERE p.precio BETWEEN :precioInf AND :precioSup ORDER by p.precio ASC")
    public List<Producto> consultaSQL(@Param("precioInf") double precioInf, @Param("precioSup") double precioSup);

    // Práctica #2
    @Query(value = "SELECT p FROM Producto p WHERE p.existencias BETWEEN :existenciasInf AND :existenciasSup ORDER BY p.existencias ASC")
    public List<Producto> consultaExistenciasJPQL(@Param("existenciasInf") int existenciasInf, @Param("existenciasSup") int existenciasSup);
    
}
