package model;

public class Medicion {

    private int hora;
    private double consumo;

    public Medicion(int hora, double consumo) {
        this.hora = hora;
        this.consumo = consumo;
    }

    public int getHora() {
        return hora;
    }

    public double getConsumo() {
        return consumo;
    }
}
