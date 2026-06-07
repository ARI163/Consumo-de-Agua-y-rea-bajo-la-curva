package model;

import java.util.LinkedList;

public class Integrador {

    public double trapecio(LinkedList<Medicion> datos) {

        double area = 0;

        for (int i = 0; i < datos.size() - 1; i++) {

            double x1 = datos.get(i).getHora();
            double x2 = datos.get(i + 1).getHora();

            double y1 = datos.get(i).getConsumo();
            double y2 = datos.get(i + 1).getConsumo();

            area += ((y1 + y2) / 2.0) * (x2 - x1);
        }

        return area;
    }
}