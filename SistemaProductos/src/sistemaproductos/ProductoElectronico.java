
package sistemaproductos;


public class ProductoElectronico extends Producto{
    private String marca;
    private int mesesGarantia;
    
    public ProductoElectronico(int id, String nombre, double precio, String marca, int mesesGarantia)
    {
        super(id, nombre, precio);
        this.marca = marca;
        this.mesesGarantia = mesesGarantia; 
    }
    
    @Override
        public void mostrarInfo()
        {
            System.out.println(this);
        }
        
    @Override 
        public String toString()
        {
            return "ProductoElectronico{" +
                    "id= " + getId() +
                    ", nombre= " + getNombre() +
                    ", precio= " + getPrecio() +
                    ", marca= " + marca +
                    ", meses garantia= " + mesesGarantia +
                    '}';
        }
}
