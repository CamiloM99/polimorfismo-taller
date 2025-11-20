public class batalla {
    public static void main(String[] args) {
        
        personaje [] luchadores = {
            new heroe("luffy", 30, 100,"goma goma nu"),
            new villano("Barba negra", 25, 120,"black hole"),
            new heroe("Ace", 20, 120,"puño de fuego"),
            new villano("lucci", 23, 120,"disparo de dedos"),
            new gearfive("Luffy Gear Five", 40, 200, "Dios de la liberacion"),
            new villano("Kaido", 26, 400,"ataque papayo"),
        };

        System.out.println("Comienza la batalla de polimorfismo \n");
            
        for (int i = 0; i <= luchadores.length -1; i++){
            personaje atacante = luchadores [i];
            personaje enemigo = luchadores [i +1];

            atacante.atacar(enemigo);
            enemigo.mostrarEstado();
            System.out.println("-----------------------------------");

        }
        System.out.println("Fin de la batalla");
    }
    
    
}
