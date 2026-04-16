package com.example.vistaadministrador.DAO;

import javax.persistence.*;
import java.sql.Date;
import java.util.Objects;

@Entity
public class Pedidos {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "id")
    private int id;
    @Basic
    @Column(name = "id_usuario", insertable = false, updatable = false)
    private Integer idUsuario;
    @Basic
    @Column(name = "fecha")
    private Date fecha;
    @Basic
    @Column(name = "metodo_pago")
    private String metodoPago;
    @Basic
    @Column(name = "estado")
    private String estado;
    @Basic
    @Column(name = "num_factura")
    private String numFactura;
    @Basic
    @Column(name = "total")
    private Double total;

    @JoinColumn(name = "id_usuario", referencedColumnName ="id")
    @ManyToOne(optional = false)
    Usuarios usuario;

    public  Usuarios getUsuario(){return usuario;}

    public void setUsuario(Usuarios usuario){this.usuario = usuario;}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Integer getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Integer idUsuario) {
        this.idUsuario = idUsuario;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getNumFactura() {
        return numFactura;
    }

    public void setNumFactura(String numFactura) {
        this.numFactura = numFactura;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Pedidos pedidos = (Pedidos) o;
        return id == pedidos.id && Objects.equals(idUsuario, pedidos.idUsuario) && Objects.equals(fecha, pedidos.fecha) && Objects.equals(metodoPago, pedidos.metodoPago) && Objects.equals(estado, pedidos.estado) && Objects.equals(numFactura, pedidos.numFactura) && Objects.equals(total, pedidos.total);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, idUsuario, fecha, metodoPago, estado, numFactura, total);
    }
}
