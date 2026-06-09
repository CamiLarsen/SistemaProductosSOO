
package sistemaproductos;

public class Producto {
    private int id;
    private String nombre;
    private double precio;
    
    public Producto(int id, String nombre, double precio)
    {
            this.id = id;
            this.nombre = nombre;
            this.precio = precio;
    }
    
    //set
    public int setId (int id)
    {
        return this.id;
    }
    
    public String setNombre (String nombre)
    {
        return this.nombre;
    }
    
    public double setPrecio (double precio)
    {
        return this.precio;
    }
    
    //get
    public int getId()
    {
          return id;      
    }
    
    public String getNombre()
    {
        return nombre;
    }
    
    public double getPrecio()
    {
        return precio;
    }
    
    public void mostrarInfo()
    {
        System.out.print("Id: " + id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: " + precio);
    }
    
    //sobreescribir equals
    @Override
    public boolean equals (Object o)
    {
        if( o == this) return true;
        if (o == null || o.getClass()!= this.getClass()) //verifica q el obj no sea null y sea  de la mimsa clase persona 
            return false;
   
        Producto p = (Producto)o;
        
        if(this.id != p.id)
            return false;
        
        if(!this.nombre.equals(p.nombre)) 
            return false;
        
        if(this.precio != p.precio)
            return false;
            
        return true;
    }
    
    //sobreescribir ToString
    
       @Override
       public String toString() {
       return "Producto{" +
               "id = " + id  +
               ", nombre = " + nombre + '\'' +
               ", precio = " + precio +
               '}';
   }
       
       
     
}

    
