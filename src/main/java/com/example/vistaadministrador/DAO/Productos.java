package com.example.vistaadministrador.DAO;

import lombok.ToString;

import javax.persistence.*;
import java.sql.Date;
import java.util.Objects;

@Entity
@ToString
public class Productos {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "id")
    private int id;
    @Basic
    @Column(name = "id_categoria", insertable = false, updatable = false)
    private Integer idCategoria;
    @Basic
    @Column(name = "nombre")
    private String nombre;
    @Basic
    @Column(name = "descripcion")
    private String descripcion;
    @Basic
    @Column(name = "precio")
    private Double precio;
    @Basic
    @Column(name = "stock")
    private Integer stock;
    @Basic
    @Column(name = "impuesto")
    private Double impuesto;
    @Basic
    @Column(name = "imagen")
    private String imagen;
    @Basic
    @Column(name = "baja")
    private Byte baja;
    @Basic
    @Column(name = "fecha_alta")
    private Date fechaAlta;

    @JoinColumn(name = "id_categoria", referencedColumnName = "id")
    @ManyToOne(optional = false)
    Categorias categoria;


    public Categorias getCategoria() {
        return categoria;
    }

    public void setCategoria(Categorias categoria) {
        this.categoria = categoria;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Integer getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(Integer idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public Double getImpuesto() {
        return impuesto;
    }

    public void setImpuesto(Double impuesto) {
        this.impuesto = impuesto;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

    public Byte getBaja() {
        return baja;
    }

    public void setBaja(Byte baja) {
        this.baja = baja;
    }

    public Date getFechaAlta() {
        return fechaAlta;
    }

    public void setFechaAlta(Date fechaAlta) {
        this.fechaAlta = fechaAlta;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Productos productos = (Productos) o;
        return id == productos.id && Objects.equals(idCategoria, productos.idCategoria) && Objects.equals(nombre, productos.nombre) && Objects.equals(descripcion, productos.descripcion) && Objects.equals(precio, productos.precio) && Objects.equals(stock, productos.stock) && Objects.equals(impuesto, productos.impuesto) && Objects.equals(imagen, productos.imagen) && Objects.equals(baja, productos.baja) && Objects.equals(fechaAlta, productos.fechaAlta);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, idCategoria, nombre, descripcion, precio, stock, impuesto, imagen, baja, fechaAlta);
    }
}
