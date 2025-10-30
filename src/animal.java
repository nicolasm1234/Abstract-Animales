public abstract class animal {

    private String nombre;
    public animal() {}

    public void moverse() {}

    public String getNombre() {
        return nombre;
    }

    public void comer() {
        System.out.println("El "+nombre+" esta comiendo");
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}