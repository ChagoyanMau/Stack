import java.util.Stack;

public class StackEjercicio {
    public static void main(String[] args) {
        Stack<Accion> pila = new Stack<>();
        
        pila.push(new Accion(1, "Escribir título"));
        pila.push(new Accion(2, "Escribir párrafo"));
        pila.push(new Accion(3, "Borrar párrafo"));
        
        System.out.println("Acciones : " + pila);
        
        System.out.println("\nDeshaciendo la última acción: " + pila.pop());
        System.out.println("Siguiente acción a deshacer: " + pila.peek());
        System.out.println("Acciones restantes: " + pila);
    }
}

class Accion {
    int id;
    String accion;
    
    public Accion(int id, String accion) {
        this.id = id;
        this.accion = accion;
    }
    
    @Override
    public String toString() {
        return id + "-" + accion;
    }
}