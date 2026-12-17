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
    // Declara un método llamado leerCsv.
    // Recibe el nombre del archivo como texto; por ejemplo: "jugadores.csv".

    static String[] legion = new String[6];
    static int[] efectivos = new int[6];
    static int[] capitanes = new int[6];
    static int[] primarcas = new int[6];
    static Scanner teclado = new Scanner(System.in);

static Jefe elegirJefe(){
    System.out.println("""
                futuras opciones
                        """);

        eleccionJefe = leerTeclado();
        
        switch (eleccionJefe) {
            case 1:
                return new Jefe("Rey Goblin de la Caverna", 150, 150);
            case 2:
                return new Jefe("Ser No-Muerto Ancestral", 175, 175);
            default:
                return new Jefe("Dragon Descamado", 200, 200);
        }}
    static boolean leerCsv(String prueba) {

        // Crea una ruta para encontrar el archivo cuyo nombre recibimos.
        Path archivo = Path.of(nombreArchivo);

        // Abre el archivo para leerlo usando caracteres UTF-8.
        // El try-with-resources cierra el archivo automáticamente al terminar.
        try (BufferedReader br =
                     Files.newBufferedReader(ruta, StandardCharsets.UTF_8)) {

            // Lee la primera línea del archivo, que debería ser la cabecera.
            String cabecera = br.readLine();

            // Si cabecera es null, significa que no había ninguna línea que leer.
            if (cabecera == null) {

                // Muestra un mensaje indicando que el archivo está vacío.
                System.out.println("El archivo está vacío.");

                // Termina el método; no hay nada más que leer.
                return;
            }

            // Comprueba que la primera línea sea "nombre;goles".
            // equalsIgnoreCase no distingue entre mayúsculas y minúsculas.
            if (!cabecera.equalsIgnoreCase("legion;efectivos")) {

                // Avisa de que la primera línea no tiene el formato esperado.
                System.out.println(
                    "La cabecera no tiene el formato esperado: legion;efectivos"
                );

                // Termina el método porque el archivo no tiene la cabecera correcta.
                return;
            }

            // Declara una variable para guardar cada línea que vayamos leyendo.
            String linea;

            // Empieza en 1 porque la cabecera ocupa la primera línea del archivo.
            int numeroLinea = 1;

            // Lee una línea cada vez.
            // El bucle continúa mientras readLine() no devuelva null,
            // que es lo que ocurre cuando se llega al final del archivo.
            while ((linea = br.readLine()) != null) {

                // Aumenta el contador porque acabamos de leer otra línea.
                numeroLinea++;

                // Comprueba si la línea está vacía o solo contiene espacios.
                if (linea.isBlank()) {

                    // Salta esta línea y pasa a leer la siguiente.
                    continue;
                }

                // Separa la línea por el punto y coma.
                // Por ejemplo, "Haaland;21" se convierte en {"Haaland", "21"}.
                // El -1 permite conservar campos vacíos al final de la línea.
                String[] campos = linea.split(";", -1);

                // Comprueba que haya exactamente dos campos
                // y que el campo del nombre no esté vacío.
                if (campos.length != 2 || campos[0].isBlank()) {

                    // Avisa de que esta línea tiene un formato incorrecto.
                    System.out.println(
                        "Formato incorrecto en la línea " + numeroLinea
                    );

                    // Salta esta línea y continúa con la siguiente.
                    continue;
                }

                // Intenta convertir los datos de esta línea a sus tipos correctos.
                try {

                    // Guarda el primer campo como nombre.
                    // trim() elimina espacios al principio y al final.
                    String nombre = campos[0].trim();

                    // Convierte el segundo campo de texto a un número entero.
                    // Por ejemplo, convierte "21" en el número 21.
                    int goles = Integer.parseInt(campos[1].trim());

                    // Muestra en pantalla el nombre y el número de goles.
                    System.out.println(
                        "Nombre: " + nombre + ", goles: " + goles
                    );

                // Si el segundo campo no es un número válido, se ejecuta este catch.
                } catch (NumberFormatException e) {

                    // Avisa de que el número de goles de esa línea no es válido.
                    System.out.println(
                        "Goles no válidos en la línea " + numeroLinea
                    );
                }
            }

        // Si ocurre un error al abrir o leer el archivo, se ejecuta este catch.
        } catch (IOException e) {

            // Muestra el motivo del error, por ejemplo, si no encuentra el archivo.
            System.out.println(
                "No se pudo leer el archivo: " + e.getMessage()
            );
        }
    }

    static int leerTeclado(){}
    // Este es el método principal: Java empieza a ejecutar el programa aquí.
    public static void main(String[] args) {

        String prueba = args.length > 0 ? args[0] : archivo;
        String eleccionmenu = leerTeclado();
        

        if(!leercsv(prueba)){
            System.out.println("No se puede continuar sin datos validos. Fin del programa.");
            return;
        }
        System.out.println("Se han cargado bien");
        leerCsv("LegionesDelImperio.csv");
        try{
        do{menu();
            eleccionmenu = leerTeclado("Selecciona una opcion. 1-2-3", 1, 3);

            switch (eleccionmenu) 
            {
                case 1:
                    // elegirJefe() devuelve el jefe y combate() lo recibe como parametro.
                    combate(elegirJefe());
                    break;
                case 2:
                    instrucciones();
                    break;
                case 3:
                    System.out.println("Hasta la proxima!");
                    break;  
            }
        }while(eleccionmenu != 3);
        //Finally devuelve al final del buce que cuando decidimos salir literalmente del juego cerremos el scanner que se queda abierto durante toda la partida
    }finally{teclado.close();}
    }
}