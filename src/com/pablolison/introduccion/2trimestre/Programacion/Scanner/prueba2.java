import java.util.Locale;

public class prueba2 {
    
    static void mostrar(String[] videojuegos, int[] vendidos, int[] alquilados,int[] pirateados){

        if(videojuegos.length == 0){
            System.out.println("Sin videojuegos de mostrar.");
            return;
        }

        int totalVideojuegos=0;
        System.out.printf("%-25s|%9s|%7s|%5s%n",
                            "Videojuegos",
                            "Vendidos", 
                            "Alquilados", 
                            "Pirateados");
        System.out.println("-------------------------+---------+----------+---------+. ");
        for(int i =0; i< videojuegos.length;i++){
            

             System.out.printf(Locale.ROOT, 
                "%-25s|%9d|%,10d|%05d%n",videojuegos[i],
                                        vendidos[i],
                                        alquilados[i],
                                        pirateados[i]);
            totalVideojuegos++;
        }

        System.out.printf(Locale.ROOT, "Total videojuegos: %,d%n", 
totalVideojuegos);
    }
    


public static void main (String[] args){
    System.out.println("Tabla 1: ");
    mostrar(
        new String[]{"Elden ring","Baldurs Gate 3", "Warhammer: 40.000"},
        new int[]{12,9,10},
        new int[]{5,7,4},
        new int[]{6,4,5}
    );
    System.out.println("Tabla 2: ");
    mostrar(
        new String[]{},
        new int[]{},
        new int[]{},
        new int[]{}
    );

}
}