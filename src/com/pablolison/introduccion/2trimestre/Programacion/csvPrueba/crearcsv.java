import java.io.IOException;
import java.io.*;
import java.nio.*;
import java.nio.file.Path;
import java.nio.file.Files;
import java.nio.charset.StandardCharsets;

public class crearcsv{

    static void guardar (String[] legion, int[] efectivos) throws IOException{
        Path ruta= Path.of("LegionesDelImperio.csv");  
    

    try(PrintWriter pw = new PrintWriter(Files.newBufferedWriter(ruta,StandardCharsets.UTF_8))){

        pw.println("legion;efectivos");

        for(int i =0;i< legion.length;i++){
            pw.println(legion[i] + ";" + efectivos[i]);
        }
    }

    }
    public static void main(String[] args){

    String[] legion={"Ultramarines",
                    "Lobos Espaciales",
                    "Salamandras",
                    "Puños Imperiales",
                    "Templarios Negros",
                    "Angeles Sangrientos"
                    };

    int[] efectivos={2500,
                    3000,
                    2000,
                    1500,
                    6000,
                    3000
                    };

        try{
            guardar(legion,efectivos);

            System.out.println("CSV guardado correctamente");

        }   catch(IOException e)   {

            System.out.println("No se pudo guardar correctamente" + e.getMessage());
        }
}
}