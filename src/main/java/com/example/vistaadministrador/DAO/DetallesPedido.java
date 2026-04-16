package com.example.vistaadministrador.DAO;

import javax.persistence.*;
import java.util.Objects;

@Entity
@Table(name = "detalles_pedido", schema = "tienda", catalog = "")
public class DetallesPedido {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "id")
    private int id;
    @Basic
    @Column(name = "id_pedido", insertable = false, updatable = false)
    private Integer idPedido;
    @Basic
    @Column(name = "id_producto", insertable = false, updatable = false)
    private Integer idProducto;
    @Basic
    @Column(name = "id_descuento")
    private Integer idDescuento;
    @Basic
    @Column(name = "unidades")
    private Integer unidades;
    @Basic
    @Column(name = "precio_unidad")
    private Double precioUnidad;
    @Basic
    @Column(name = "impuesto")
    private Double impuesto;
    @Basic
    @Column(name = "total")
    private Double total;
    @Basic
    @Column(name = "descuento")
    private Double descuento;

    @JoinColumn(name="id_pedido", referencedColumnName = "id")
    @ManyToOne(optional = false)
    Pedidos pedido;

    @JoinColumn(name="id_producto", referencedColumnName = "id")
     @ManyToOne(optional = false)
    Productos producto;

    public Productos getProducto() {
        return producto;
    }

    public void setProducto(Productos producto) {
        this.producto = producto;
    }

    public Pedidos getPedido() {
        return pedido;
    }

    public void setPedido(Pedidos pedido) {
        this.pedido = pedido;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Integer getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(Integer idPedido) {
        this.idPedido = idPedido;
    }

    public Integer getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(Integer idProducto) {
        this.idProducto = idProducto;
    }

    public Integer getIdDescuento() {
        return idDescuento;
    }

    public void setIdDescuento(Integer idDescuento) {
        this.idDescuento = idDescuento;
    }

    public Integer getUnidades() {
        return unidades;
    }

    public void setUnidades(Integer unidades) {
        this.unidades = unidades;
    }

    public Double getPrecioUnidad() {
        return precioUnidad;
    }

    public void setPrecioUnidad(Double precioUnidad) {
        this.precioUnidad = precioUnidad;
    }

    public Double getImpuesto() {
        return impuesto;
    }

    public void setImpuesto(Double impuesto) {
        this.impuesto = impuesto;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public Double getDescuento() {
        return descuento;
    }

    public void setDescuento(Double descuento) {
        this.descuento = descuento;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DetallesPedido that = (DetallesPedido) o;
        return id == that.id && Objects.equals(idPedido, that.idPedido) && Objects.equals(idProducto, that.idProducto) && Objects.equals(idDescuento, that.idDescuento) && Objects.equals(unidades, that.unidades) && Objects.equals(precioUnidad, that.precioUnidad) && Objects.equals(impuesto, that.impuesto) && Objects.equals(total, that.total) && Objects.equals(descuento, that.descuento);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, idPedido, idProducto, idDescuento, unidades, precioUnidad, impuesto, total, descuento);
    }
}
