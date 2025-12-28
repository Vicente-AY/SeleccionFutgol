import java.util.ArrayList;

public class Futgolista extends SeleccionFutgol implements IntegranteSeleccionFutbol{
    int dorsal;
    String demarcacion;

    public Futgolista(int id, String nombre, String apellidos, int edad, int dorsal,
                      String demarcacion) {
        super(id, nombre, apellidos, edad);
        this.dorsal = dorsal;
        this.demarcacion = demarcacion;
    }

    public void entrevista(){
        System.out.println("Da entrevista");
    }

    @Override
    public void jugarPartido() {
        int contadorJugadores = 0;
        int contadorEntrenadores = 0;
        for(SeleccionFutgol integrante : integrantes){
            if(integrante instanceof Futgolista){
                contadorJugadores++;
            }
        }
        for(SeleccionFutgol integrante : integrantes){
            if(integrante instanceof Entrenador){
                contadorEntrenadores++;
            }
        }
        if(contadorJugadores >= 22 && contadorEntrenadores >= 2) {
            System.out.println("Jugando partido");
        }
        else{
            System.out.println("Sin suficientes jugadores");
        }
    }

    @Override
    public void concentrarse(){
        System.out.println("Concentrando en partido");
    }

    @Override
    public void viajar(){
        System.out.println("Viajar");
    }

    @Override
    public void entrenar(){
        System.out.println("Entrenando");
    }
}
