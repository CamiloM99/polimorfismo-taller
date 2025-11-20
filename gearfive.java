public class gearfive extends heroe {

    public gearfive(String nombre, double poder, double vida, String nombreAtaque) {
        super(nombre, poder, vida, nombreAtaque); 
        
    }

    @Override
    public void atacar(personaje enemigo){
        System.out.println(getNombre() + " activa GEAR FIVE!!!"+ " ataca con "+ getNombreAtaque());
        enemigo.setVida(enemigo.getVida() - (getPoder() * 3));

        if (enemigo.getVida() < 0) {
            enemigo.setVida(0);
        }
        setVida(getVida() - 15);

    }


    
}
