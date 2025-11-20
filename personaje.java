public class personaje{
    private String nombre;
    private double poder;
    private double vida;
    private String nombreAtaque;

    public personaje (String nombre, double poder, double vida, String nombreAtaque){
        this.nombre = nombre;
        this.poder = poder;
        this.vida = vida;
        this.nombreAtaque = nombreAtaque;

    }

    public void atacar (personaje enemigo){
        System.out.println(nombre+" ataca con "+nombreAtaque);
        enemigo.vida -= poder;
        System.out.println("esto es poder"+poder);
        if (enemigo.vida < 0) {
            enemigo.vida = 0;
            
        }
    }

    public void mostrarEstado(){
        System.out.println(nombre+" tiene "+ vida+ " puntos de vida");

    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public double getPoder() {
        return poder;
    }
    public void setPoder(double poder) {
        this.poder = poder;
    }
    public double getVida() {
        return vida;
    }
    public void setVida(double vida) {
        this.vida = vida;
    }

    public String getNombreAtaque() {
        return nombreAtaque;
    }
    
    public void setNombreAtaque(String nombreAtaque) {
        this.nombreAtaque = nombreAtaque;
    }
}