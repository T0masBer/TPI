package integrado.entities;

import integrado.enums.Estado;
import integrado.enums.FormaPago;
import integrado.interfaces.Calculable;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Pedido extends Base implements Calculable {
    private LocalDate fecha;
    private Estado estado;
    private Double total;
    private FormaPago formaPago;
    private final List<DetallePedido> detalles = new ArrayList<>();
    private Usuario usuario;

    public Pedido(Usuario usuario) {
        super();
        this.usuario = usuario;
        this.fecha = LocalDate.now();
        this.estado = Estado.PENDIENTE;
        this.total = 0.0;
    }



    public void addDetallePedido(int cantidad, Producto producto) {
        if(cantidad <= 0){
            throw new IllegalArgumentException("La cantidad debe ser mayor que 0");
        }

        DetallePedido detalle = new DetallePedido(cantidad,producto);
        detalles.add(detalle);
        this.total = calcularTotal();

    }



    @Override
    public double calcularTotal() {
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public void setFormaPago(FormaPago formaPago) {
        this.formaPago = formaPago;
    }

    public List<DetallePedido> getDetalles() {
        return detalles;
    }

    public Estado getEstado() {
        return estado;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public FormaPago getFormaPago() {
        return formaPago;
    }

    public Double getTotal() {
        return total;
    }


}
