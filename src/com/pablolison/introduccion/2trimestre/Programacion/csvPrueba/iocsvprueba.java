import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class iocsvprueba {

static final String ARCHIVO = "LegionesDelImperio.csv";
static final int MAX = 6;

static String[] legion = new String[MAX];
static int[] efectivos = new int[MAX];
static int[] capitanes = new int[MAX];
static int[] primarcas = new int[MAX];
// Cuántas legiones se han cargado de verdad
static int total = 0;
static Scanner teclado = new Scanner(System.in);

static boolean leerCsv(String nombreArchivo) {
Path ruta = Path.of(nombreArchivo);
try (BufferedReader br = Files.newBufferedReader(ruta, StandardCharsets.UTF_8)) {
String cabecera = br.readLine();
if (cabecera == null) {
System.out.println("El archivo está vacío.");
return false;
}
// Quita el BOM por si el CSV se guardó desde Excel
cabecera = cabecera.replace("\uFEFF", "").trim();
if (!cabecera.equalsIgnoreCase("legion;efectivos;capitanes;primarcas")) {
System.out.println("La cabecera no tiene el formato esperado: legion;efectivos;capitanes;primarcas");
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
System.out.println("Formato incorrecto en la línea " + numeroLinea);
continue;
}
if (total >= MAX) {
System.out.println("Hay más legiones de las que caben, se ignora la línea " + numeroLinea);
continue;
}
try {
// Primero convierte todo, y solo si va bien lo guarda en los arrays
String nombre = campos[0].trim();
int numEfectivos = Integer.parseInt(campos[1].trim());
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
}
} catch (IOException e) {
System.out.println("No se pudo leer el archivo: " + e.getMessage());
return false;
}
// Si no se cargó ninguna legión, tampoco se puede continuar
return total > 0;
}

// Pide un número entero entre min y max, y repite hasta que sea válido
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
// No era un número, se avisa abajo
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

static void verDetalle() {
mostrarLegiones();
int eleccion = leerTeclado("Elige una legión", 1, total);
int i = eleccion - 1;
System.out.println("--- " + legion[i] + " ---");
System.out.println("Efectivos: " + efectivos[i]);
System.out.println("Capitanes: " + capitanes[i]);
System.out.println("Primarcas: " + primarcas[i]);
}

static void estadisticas() {
int sumaEfectivos = 0;
int sumaCapitanes = 0;
int mayor = 0;
for (int i = 0; i < total; i++) {
sumaEfectivos += efectivos[i];
sumaCapitanes += capitanes[i];
if (efectivos[i] > efectivos[mayor]) {
mayor = i;
}
}
System.out.println("--- Estadísticas ---");
System.out.println("Total de efectivos: " + sumaEfectivos);
System.out.println("Total de capitanes: " + sumaCapitanes);
System.out.println("Legión más numerosa: " + legion[mayor] + " (" + efectivos[mayor] + ")");
}

public static void main(String[] args) {
String ruta = args.length > 0 ? args[0] : ARCHIVO;
if (!leerCsv(ruta)) {
System.out.println("No se puede continuar sin datos validos. Fin del programa.");
return;
}
System.out.println("Se han cargado " + total + " legiones.");
int eleccionMenu;
try {
do {
menu();
eleccionMenu = leerTeclado("Selecciona una opcion", 1, 4);
switch (eleccionMenu) {
case 1:
mostrarLegiones();
break;
case 2:
verDetalle();
break;
case 3:
estadisticas();
break;
case 4:
System.out.println("Hasta la proxima!");
break;
}
} while (eleccionMenu != 4);
} finally {
// Cierra el scanner al salir del programa
teclado.close();
}
}
}