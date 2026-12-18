// Importa BufferedReader, que permite leer un archivo línea por línea.
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;



// Declara una clase llamada iocsvreal.
// El nombre del archivo debe ser iocsvreal.java, respetando mayúsculas y minúsculas.
public class iocsvreal {

    static final String archivo ="LegionesDelImperio.csv";
    static final int MAX = 6;

static String[] legion = new String[MAX];
static int[] efectivos = new int[MAX];
static int[] capitanes = new int[MAX];
static int[] primarcas = new int[MAX];
static int total = 0;
static Scanner teclado = new Scanner(System.in);

    static boolean leerCsv(String nombreArchivo) {

Path archivo = Path.of(nombreArchivo);

        
    try (BufferedReader br = Files.newBufferedReader(archivo, StandardCharsets.UTF_8)) {
          
        String cabecera = br.readLine();

          if (cabecera == null) {
                System.out.println("El archivo está vacío.");
                return false;
            }
            cabecera = cabecera.replace("\uFEFF", "").trim();
            if (!cabecera.equalsIgnoreCase("legion;efectivos;capitanes;primarcas")) {

                System.out.println(
                    "La cabecera no tiene el formato esperado: legion;efectivos"
                );
                return false;
            }

            String linea;
            int numeroLinea = 1;
            total = 0;
           
            while ((linea = br.readLine()) != null) {
                numeroLinea++;

                if (linea.isBlank()) {
                    continue;
                }

                String[] campos = linea.split(";", -1);

                if (campos.length != 4 || campos[0].isBlank()) {
                    System.out.println(
                        "Formato incorrecto en la línea " + numeroLinea
                    );
                    continue;
                }
                if (total >= MAX) {
                    System.out.println("Hay más legiones de las que caben, se ignora la línea " + numeroLinea);
                continue;
                // Intenta convertir los datos de esta línea a sus tipos correctos.
                try {

                    String nombre = campos[0].trim();

                    int goles = Integer.parseInt(campos[1].trim());
                    int numCapitanes = Integer.parseInt(campos[2].trim());
                    int numPrimarcas = Integer.parseInt(campos[3].trim());
                    legion[total] = nombre;
                    efectivos[total] = numEfectivos;
                    capitanes[total] = numCapitanes;
                    primarcas[total] = numPrimarcas;
                    total++;

                } catch (NumberFormatException e) {
                    System.out.println("Números no válidos en la línea " + numeroLinea);
                    
            }

        // Si ocurre un error al abrir o leer el archivo, se ejecuta este catch.
        } catch (IOException e) {

            System.out.println("No se pudo leer el archivo: " + e.getMessage());
                return false;
        }
        return total > 0;
    }

    static int leerTeclado(String mensaje, int min, int max) {
        while (true) {
            System.out.print(mensaje + " (" + min + "-" + max + "): ");
    String texto = teclado.nextLine().trim();
    
    try {
        int numero = Integer.parseInt(texto);
            if (numero >= min && numero <= max) {
        return numero;
    }
        } catch (NumberFormatException e) {
}


System.out.println("Opción no válida, prueba otra vez.");
}
}

    static void menu() {
        System.out.println("""

=== LEGIONES DEL IMPERIO ===
1. Ver todas las legiones
2. Ver detalle de una legión
3. Estadísticas
4. Salir
""");
}

    static void mostrarLegiones() {
        System.out.println("--- Legiones cargadas ---");
            for (int i = 0; i < total; i++) {
            System.out.println((i + 1) + ". " + legion[i] + " | Efectivos: " + efectivos[i]);
        }
    }   

    

    public static void main(String[] args) {

        String prueba = args.length > 0 ? args[0] : archivo;
        String eleccion = teclado();
        

        if(!leercsv(prueba)){
            System.out.println("No se puede continuar sin datos validos. Fin del programa.");
            return;
        }
        System.out.println("Se han cargado bien");
        leerCsv("LegionesDelImperio.csv");
        try{
        do{menu();
            eleccion = teclado();

            switch (eleccion) 
            {
                case 1:
                    
                    break;
                case 2:
                
                    break;
                case 3:
                    System.out.println("Hasta la proxima!");
                    break;  
            }
        }while(eleccion != 3);
        //Finally devuelve al final del buce que cuando decidimos salir literalmente del juego cerremos el scanner que se queda abierto durante toda la partida
    }finally{teclado.close();}
    }
}