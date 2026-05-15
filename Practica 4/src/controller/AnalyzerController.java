package controller;

import model.AnalyzerModel;
import view.AnalyzerView;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.ArrayList;

import javax.swing.*;

public class AnalyzerController
        implements ActionListener {

    private AnalyzerView vista;
    private AnalyzerModel modelo;

    public AnalyzerController(
            AnalyzerView vista,
            AnalyzerModel modelo) {

        this.vista = vista;
        this.modelo = modelo;

        vista.btn_guardar
                .addActionListener(this);

        vista.btn_buscar
                .addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // GUARDAR TEXTO
        if (e.getSource()
                == vista.btn_guardar) {
            try {
                modelo.guardarTexto(
                        vista.txt_area.getText());

                JOptionPane.showMessageDialog(
                        null,
                        "Texto guardado correctamente");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(
                        null,
                        "Error al guardar");
            }
        }
        if (e.getSource()
                == vista.btn_buscar) {
            try {
                String regex =
                        vista.txt_regex.getText();
                ArrayList<String> palabras =
                        modelo.buscarPalabras(regex);
                DefaultListModel<String> modelo_lista =
                        new DefaultListModel<>();

                for (String palabra : palabras) {

                    modelo_lista.addElement(palabra);
                }
                vista.lista_palabras
                        .setModel(modelo_lista);
                vista.txt_cantidad.setText(
                        String.valueOf(
                                palabras.size()));
            } catch (IOException ex) {

                JOptionPane.showMessageDialog(
                        null,
                        "Error al leer archivo");
            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        null,
                        "Expresión regular inválida");
            }
        }
    }
}