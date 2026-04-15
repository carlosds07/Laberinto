package practica3;

public class Sistema {
    public static void main(String[] args) {
        UnidadDeDisco discoC = new UnidadDeDisco("C:");
        Componente carpetaFotos = new Componente("Fotos_2024");
        Componente carpetaMusica = new Componente("Mis_Rolas");

        Componente subVacaciones = new Componente("Viaje_Mexico");
        subVacaciones.agregarHijo(new Componente("Playa.jpg"));
        subVacaciones.agregarHijo(new Componente("Cena.png"));

        carpetaFotos.agregarHijo(subVacaciones);
        carpetaFotos.agregarHijo(new Componente("Selfie.jpg"));

        discoC.nuevaCarpeta(carpetaFotos);
        discoC.nuevaCarpeta(carpetaMusica);

        discoC.mostrarTodo();
    }
}