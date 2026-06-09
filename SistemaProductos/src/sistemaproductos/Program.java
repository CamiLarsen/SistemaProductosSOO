
package sistemaproductos;
public class Program {
  
    public static void main(String[] args) {
       
     ProductoAlimenticio alimento =
        new ProductoAlimenticio(
             1,
             "Galletitas",
             1500,
             "10/12/26",
             250);
      
    ProductoElectronico celular =
            new ProductoElectronico(
            2,
            "ceular",
            450000,
            "Samsung",
            12);
    
    alimento.mostrarInfo();
    celular.mostrarInfo();
    }
    
}
