package model;

import java.util.LinkedList;

public class ListaMediciones {

    private LinkedList<Medicion> mediciones;

    public ListaMediciones() {
        mediciones = new LinkedList<>();
    }

    public void agregar(Medicion m) {
        mediciones.add(m);
    }

    public LinkedList<Medicion> obtenerTodas() {
        return mediciones;
    }
}