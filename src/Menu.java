import java.util.Scanner;

public class Menu {
    Futgolista futgolistaInst = new Futgolista();
    Entrenador entrenadorInst = new Entrenador();
    Masajista masajistaInst = new Masajista();
    Scanner sc = new Scanner(System.in);

    public void menu(){
        while (true){
            System.out.println("--- Type your option ---");
            System.out.println("1. Cargar Equipo 2. Jugar Partido 3. Salir");
            String option = sc.nextLine();
            switch (option){
                case "1":
            }


        }
    }
}
