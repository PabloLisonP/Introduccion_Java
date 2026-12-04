import java.util.Scanner;
//scanner 
public class prueba1{

    static void leer(String texto){
        Scanner sc= new Scanner(texto);
        int total =0;
        int n =0;

        while(sc.hasNext()){
            String apellido =sc.next();
            int dorsal=sc.nextInt();
            int goles=sc.nextInt();
        System.out.println("Apellido= " + apellido + " dorsal= " + dorsal + " Goles= " + goles);
        
        total += goles;
        n++;
    }

    if(n == 0){
        System.out.println("Entrada vacia: nadie a quien leer");
    }
    System.out.println("Total: " + total + " goles de " + n + " jugadores.");
    sc.close();
        }

    public static void main(String[] args){

Scanner sc = new Scanner(System.in);
System.out.println("Entrada 1: ");
leer("Haalandd 9 21\n Cherki 8 3\nPepe 6 7");
System.out.println("Entrada 2: ");
leer("");

}    
}