package model;

import java.io.*;

public class ArchivoDAO {

    private final String ruta = "practica04/archivo.txt";


    public void guardarTexto(String texto)
            throws IOException {

        File carpeta = new File("practica04");

        if (!carpeta.exists()) {

            carpeta.mkdir();
        }

        BufferedWriter bw =
                new BufferedWriter(
                        new FileWriter(ruta));

        bw.write(texto);

        bw.close();
    }

 
    public String leerTexto()
            throws IOException {

        BufferedReader br =
                new BufferedReader(
                        new FileReader(ruta));

        String linea;
        String texto = "";

        while ((linea = br.readLine()) != null) {

            texto += linea + "\n";
        }

        br.close();

        return texto;
    }
}