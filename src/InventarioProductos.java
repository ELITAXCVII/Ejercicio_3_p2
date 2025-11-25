import java.util.ArrayList;
import java.util.List;

public class InventarioProductos {

    private List<Producto> productos;

    public InventarioProductos(){
        productos= new ArrayList<>();
        productosPredefinidos();
    }

    public void productosPredefinidos(){
        Producto p1= new Producto(22, "Rufles", 0.50);
        Producto p2= new Producto(35, "Coca-Cola", 1.25);
        Producto p3= new Producto(98, "Cheetos", 0.25);
        Producto p4= new Producto(88, "Beba", 0.35);
        Producto p5= new Producto(52, "Fuze tea", 1.50);

        productos.add(p1);
        productos.add(p2);
        productos.add(p3);
        productos.add(p4);
        productos.add(p5);
    }

    public void ordenarId(){
        Producto aux;
        for (int i=0; i<productos.size()-1; i++){
            for (int j=i+1; j<productos.size(); j++){
                if(productos.get(i).getId()>productos.get(j).getId()){
                    aux= productos.get(i);
                    productos.set(i, productos.get(j));
                    productos.set(j, aux);
                }
            }
        }
    }

    public void ordenarPorPrecio(){
        Producto aux;

        for (int i = 0; i<productos.size()-1; i++){
            for (int j=i+1; j<productos.size(); j++){
                if(productos.get(i).getPrecio()>productos.get(j).getPrecio()){
                    aux=productos.get(i);
                    productos.set(i, productos.get(j));
                    productos.set(j, aux);
                }
            }
        }
    }

    public boolean buscarId(int id) {

        int i = 0;                      // inicio del rango de búsqueda
        int s = productos.size() - 1;     // fin del rango de búsqueda
        int c;                          // punto medio

        // Búsqueda binaria
        while (i <= s) {

            c = (i + s) / 2;  // calcula la posición media

            // Compara el ID buscado con el ID del producto en el medio
            if (id == productos.get(c).getId()) {
                return true;

            } else if (id < productos.get(c).getId()) {
                // Si el ID buscado es menor, continúa en la mitad izquierda
                s = c - 1;

            } else {
                // Si el ID buscado es mayor, continúa en la mitad derecha
                i = c + 1;
            }
        }
        // Si sale del ciclo, significa que el ID no existe
        return false;
    }

    public boolean buscarNombre(String nombre) {
        for (Producto p: productos){
            if(nombre.equals(p.getNombre())){
                return true;
            }
        }
        return false;
    }

    public boolean VerificarId(int id) {

        int i = 0;                      // inicio del rango de búsqueda
        int s = productos.size() - 1;     // fin del rango de búsqueda
        int c;                          // punto medio

        // Búsqueda binaria
        while (i <= s) {

            c = (i + s) / 2;  // calcula la posición media

            // Compara el ID buscado con el ID del producto en el medio
            if (id == productos.get(c).getId()) {
                return false;

            } else if (id < productos.get(c).getId()) {
                // Si el ID buscado es menor, continúa en la mitad izquierda
                s = c - 1;

            } else {
                // Si el ID buscado es mayor, continúa en la mitad derecha
                i = c + 1;
            }
        }
        // Si sale del ciclo, significa que el ID no existe
        return true;
    }

    public void agregar(Producto producto){
        productos.add(producto);
    }

    public List<Producto> getProductos() {
        return productos;
    }
}
