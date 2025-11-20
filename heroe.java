public class heroe extends personaje {
    

    public heroe (String nombre, double poder, double vida, String nombreAtaque){
        super(nombre, poder, vida, nombreAtaque);
        
    }
    @Override
    public void atacar (personaje enemigo){
        System.out.println(getNombre()+" ataca con "+getNombreAtaque());
        enemigo.setVida(enemigo.getVida()- getPoder() *2);
        

        if (enemigo.getVida() < 0) {

            enemigo.setVida(0);
            
            
        }
    }

    public void ataqueDown(heroe enemigo){
        System.out.println(getNombre()+" ataca ");

    }
    
}
