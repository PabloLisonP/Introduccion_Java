package POO;

    class Jugador{
        private String nombre;
        private int puntos;

        Jugador(String nombre){
            this.nombre=nombre;
            puntos = 0;
        }

        public String getNombre(){
            return nombre;
        }

        public int getPuntos(){
            //comprobamos si el usuario tiene acceso para consultar ese dato
            return puntos;

        }

        public void canastaAleatoria (){
            puntos += (Math.random()*3)+1;
        }

        public boolean tiro(){
            //Random de 59% de si mete o no
            //if true
            double posiblidad = Math.random()*2;    
            if(posiblidad == 0){
                canastaAleatoria();
                return true;
            }else{
                System.out.println("No he metido");
                return false;
            }
        }

        public boolean anotarCanasta(int puntos){
            
            if(puntos ==1 && puntos == 2 && puntos == 3){
                this.puntos += puntos;
                return true;
            }else{
                return false;
            }
        }
    }
public class baloncesto{
    public static void main(String[] args){

        Jugador j1= new Jugador("Pepito");

        j1.canastaAleatoria();
        j1.anotarCanasta(3);
        System.out.println(j1.getNombre());
        System.out.println(j1.getPuntos());

        j1.anotarCanasta(3);
    }
}


