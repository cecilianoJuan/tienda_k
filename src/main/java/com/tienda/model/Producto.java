package com.tienda.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name="producto")
public class Producto implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_producto")
    private Integer idProducto;
    //private Integer idCategoria; ya no se usa, está dentro del objeto categoría
    
    @Column(unique=true, nullable=false, length=50)
    @NotBlank
    @Size(max=50)
    private String descripcion;
    private String detalle;
    
    @Column(precision = 12, scale = 2)
    @NotNull(message="El precio no puede ser vacío")
    @DecimalMin(value="0.00", inclusive = true, message = "El precio debe ser mayor o igual a cero")
    private BigDecimal precio;
    
    @NotNull(message="Las existencias no pueden estar vacías")
    @Min(value=0, message = "Las existencias deben ser mayor o igual a cero")
    private Integer existencias;
    
    @Column(length = 1024)
    @Size(max = 1024)
    private String rutaImagen;
    
    private boolean activo;
    
    @ManyToOne
    @JoinColumn(name="id_categoria")
    private Categoria categoria;
    
}
