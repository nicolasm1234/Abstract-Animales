public class Perro extends animal implements Interfaz{

    public Perro (){
        super();
        setNombre("Perro");
    }
public void moverse(){
    System.out.println("El perro esta caminan");
}

    @Override
    public boolean Animales() {
        System.out.println("El perro esta vivo");
        return false;
    }
}
