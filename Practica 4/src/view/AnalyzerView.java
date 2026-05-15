package view;

import javax.swing.*;

public class AnalyzerView extends JFrame {

    public JTextArea txt_area;

    public JTextField txt_regex;
    public JTextField txt_cantidad;

    public JButton btn_guardar;
    public JButton btn_buscar;

    public JList<String> lista_palabras;

    public AnalyzerView() {

        setTitle("Practica 4 - Analizador de expresiones regulares");
        setSize(800,600);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel lbl_archivo =
                new JLabel("Archivo de texto");

        lbl_archivo.setBounds(40,20,200,30);

        add(lbl_archivo);

        txt_area = new JTextArea();

        JScrollPane scroll =
                new JScrollPane(txt_area);

        scroll.setBounds(40,60,700,200);

        add(scroll);

        btn_guardar = new JButton("GUARDAR");

        btn_guardar.setBounds(600,270,140,35);

        add(btn_guardar);

        JLabel lbl_regex =
                new JLabel("Expresion regular");

        lbl_regex.setBounds(40,330,200,30);

        add(lbl_regex);

        txt_regex = new JTextField();

        txt_regex.setBounds(220,330,300,30);

        add(txt_regex);

        btn_buscar = new JButton("...");

        btn_buscar.setBounds(530,330,60,30);

        add(btn_buscar);

        JLabel lbl_cantidad =
                new JLabel("Cantidad encontrada");

        lbl_cantidad.setBounds(40,390,200,30);

        add(lbl_cantidad);

        txt_cantidad = new JTextField();

        txt_cantidad.setBounds(240,390,100,30);

        txt_cantidad.setEditable(false);

        add(txt_cantidad);

        JLabel lbl_lista =
                new JLabel("Listado:");

        lbl_lista.setBounds(40,450,100,30);

        add(lbl_lista);

        lista_palabras = new JList<>();

        JScrollPane scroll_lista =
                new JScrollPane(lista_palabras);

        scroll_lista.setBounds(220,440,300,100);

        add(scroll_lista);
    }
}