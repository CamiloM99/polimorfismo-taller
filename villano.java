public class villano extends personaje{
    
    public villano (String nombre, double poder, double vida, String nombreAtaque){
        super(nombre, poder, vida, nombreAtaque);
    }

    @Override
    public void atacar(personaje enemigo){
        System.out.println(getNombre()+" ataca con "+ getNombreAtaque());
        enemigo.setVida(enemigo.getVida()- getPoder()* 1.5);
        if (enemigo.getVida() < 0) {

            enemigo.setVida(0);
            
        }
    }
}
