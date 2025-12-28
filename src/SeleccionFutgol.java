import java.util.ArrayList;

public abstract class SeleccionFutgol {
    int id;
    String nombre;
    String apellidos;
    int edad;
    ArrayList<SeleccionFutgol> integrantes = new ArrayList<SeleccionFutgol>();

    public SeleccionFutgol(int id, String nombre, String apellidos, int edad) {
        this.id = id;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.edad = edad;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getApellidos() {
        return apellidos;
    }
    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }
    public int getEdad() {
        return edad;
    }
    public void setEdad(int edad) {
        this.edad = edad;
    }
    public void crearEquipo() {
        integrantes.add(new Futgolista(1, "Vicente", "Alberola Yagüe",
                31, 1, "si"));
        integrantes.add(new Futgolista(2, "Miriam", "Alberola Yagüe",
                33, 2, "si"));
        integrantes.add(new Futgolista(3, "Vicente", "Alberola Cruz",
                69, 3, "si"));
        integrantes.add(new Futgolista(4, "Maria", "Yagüe Gil",
                71, 4, "si"));
        integrantes.add(new Futgolista(5, "Alberto", "Alberola Alcorcón",
                45, 5, "si"));
        integrantes.add(new Futgolista(6, "Nuria", "Caceres delValle",
                36, 6, "si"));
        integrantes.add(new Futgolista(7, "Antonio", "Calatayud Calle",
                17, 7, "si"));
        integrantes.add(new Futgolista(8, "Federico", "El Visigodo",
                78, 8, "si"));
        integrantes.add(new Futgolista(9, "Maria del Carmen", "Smith Hwan",
                39, 9, "si"));
        integrantes.add(new Futgolista(10, "Alejandro", "Garcia Perez",
                20, 10, "si"));
        integrantes.add(new Futgolista(11, "Sara", "Peñalves Ciudad",
                11, 11, "si"));
        integrantes.add(new Futgolista(12, "Humberto", "Hernandez delCampo",
                52, 12, "si"));
        integrantes.add(new Entrenador(13, "Manuel", "Pascual Pascual",
                45,1));
        integrantes.add(new Masajista(14, "Ramon", "Aramburu Urrutia",
                36,"Masajeador profesional", 25));
        integrantes.add(new Futgolista(15, "Oliver", "Atom",
                28, 10, "si"));
        integrantes.add(new Futgolista(16, "Benji", "Price",
                30, 1, "si"));
        integrantes.add(new Futgolista(17, "Tom", "Baker",
                27, 14, "si"));
        integrantes.add(new Futgolista(18, "Steve", "Hyuga",
                29, 9, "si"));
        integrantes.add(new Futgolista(19, "Julian", "Ross",
                28, 11, "si"));
        integrantes.add(new Futgolista(20, "Bruce", "Harper",
                29, 4, "si"));
        integrantes.add(new Futgolista(21, "Phil", "Callahan",
                30, 8, "si"));
        integrantes.add(new Futgolista(22, "Alan", "Pascal",
                26, 7, "si"));
        integrantes.add(new Futgolista(23, "Danny", "Mellow",
                31, 6, "si"));
        integrantes.add(new Futgolista(24, "Karl", "Heinz Schneider",
                32, 13, "si"));
        integrantes.add(new Futgolista(25, "Louis", "Napoleon",
                31, 5, "si"));
        integrantes.add(new Futgolista(26, "Juan", "Diaz",
                30, 15, "si"));
        integrantes.add(new Entrenador(27, "Roberto", "Sedinho",
                55, 2));
        integrantes.add(new Masajista(28, "Pedro", "Gómez",
                45, "Masajista deportivo", 20));
    }
}
