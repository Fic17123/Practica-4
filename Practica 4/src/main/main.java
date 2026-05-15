package main;

import controller.AnalyzerController;
import model.AnalyzerModel;
import view.AnalyzerView;

public class main {

    public static void main(String[] args) {
        AnalyzerView vista =
                new AnalyzerView();
        AnalyzerModel modelo =
                new AnalyzerModel();
        AnalyzerController controlador =
                new AnalyzerController(
                        vista,
                        modelo);
        vista.setVisible(true);
    }
}