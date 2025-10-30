public class Pajaro extends animal implements Interfaz{

    @Override
    public void comer(){
        System.out.println("el ave esta comiendo");
    }
    @Override
    public void moverse()
        {
        System.out.println("el ave esta volando");
        }


    @Override
    public boolean Animales() {
        System.out.println("El pajaro esta vivo");
        return false;
    }
}
