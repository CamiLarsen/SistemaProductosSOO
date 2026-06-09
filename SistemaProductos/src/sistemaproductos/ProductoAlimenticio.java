
package sistemaproductos;

public class ProductoAlimenticio extends Producto {
    private String fechaVencimiento;
    private int calorias;
    
    public ProductoAlimenticio (int id, String nombre, double precio, String fechaVencimiento, int calorias)
    {
        super(id, nombre, precio);
        this.fechaVencimiento = fechaVencimiento;
        this.calorias = calorias;
    }
    
    @Override
        public void mostrarInfo(){
        System.out.println(this);
        }
     
    @Override
        public String toString(){
        return "ProductoAlimenticio{" +
                "id= " + getId() +
                ", nombre= " + getNombre() +
                ", precio= " + getPrecio() +
                ", fecha vencimiento= " + fechaVencimiento+
                ", calorias= " + calorias +
                '}';
        }
        
    
}
