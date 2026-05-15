package model;

import java.io.IOException;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class AnalyzerModel {

    ArchivoDAO dao = new ArchivoDAO();

    public void guardarTexto(String texto)
            throws IOException {

        dao.guardarTexto(texto);
    }

    public ArrayList<String> buscarPalabras(String expresion)
            throws IOException {

        String texto = dao.leerTexto();

        ArrayList<String> lista =
                new ArrayList<>();

        Pattern pattern =
                Pattern.compile(expresion);

        Matcher matcher =
                pattern.matcher(texto);

        while (matcher.find()) {

            lista.add(matcher.group());
        }

        return lista;
    }
}