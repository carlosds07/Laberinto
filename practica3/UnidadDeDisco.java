package practica3;

import java.util.ArrayList;
import java.util.List;

public class UnidadDeDisco {
    private String letra;
    private List<Componente> carpetasRaiz;

    public UnidadDeDisco(String letra) {
        this.letra = letra;
        this.carpetasRaiz = new ArrayList<>();
    }

    public void nuevaCarpeta(Componente c) {
        this.carpetasRaiz.add(c);
    }

    public void mostrarTodo() {
        System.out.println("Explorando Unidad " + letra);
        for (Componente c : carpetasRaiz) {
            c.listar(""); 
        }
    }
}
