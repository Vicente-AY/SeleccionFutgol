import java.util.ArrayList;

public class Entrenador extends SeleccionFutgol implements IntegranteSeleccionFutbol{
    int idFederacion;
    public Entrenador(int id, String nombre, String apellidos, int edad,int idFederacion) {
        super(id, nombre, apellidos, edad);
        this.idFederacion = idFederacion;
    }

    public void planificarEntrenamiento(){
        System.out.println("Planificado");
    }

    @Override
    public void concentrarse(){
        System.out.println("Concentrado en tacticas");
    }

    @Override
    public void viajar(){
        System.out.println("Viajar con el equipo");
    }

    @Override
    public void entrenar(){
        System.out.println("Entrenando al equipo");
    }

    @Override
    public void jugarPartido(){
        System.out.println("Dar ordenes");
    }
}
