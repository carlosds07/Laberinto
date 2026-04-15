package practica3;

import java.util.ArrayList;
import java.util.List;

public class Componente {
    private String nombre;
    private List<Componente> hijos;

    public Componente(String nombre) {
        this.nombre = nombre;
        this.hijos = new ArrayList<>();
    }

    public void agregarHijo(Componente c) {
        this.hijos.add(c);
    }

    public void listar(String prefijo) {
        System.out.println(prefijo + "|-- " + nombre);
        for (Componente hijo : hijos) {
            hijo.listar(prefijo + "    "); 
        }
    }
}
