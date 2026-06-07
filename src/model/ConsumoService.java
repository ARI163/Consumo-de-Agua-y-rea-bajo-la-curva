package model;
public class ConsumoService {

    private ListaMediciones lista;
    private Integrador integrador;

    public ConsumoService() {
        lista = new ListaMediciones();
        integrador = new Integrador();
    }


    public void mostrarMediciones() {

    for(Medicion m : lista.obtenerTodas()) {

        System.out.println(
            "Hora: " + m.getHora()
            + " Consumo: "
            + m.getConsumo()
        );
    }
}

    public void agregarMedicion(int hora, double consumo) {
        lista.agregar(new Medicion(hora, consumo));
    }

    public double calcularConsumoTotal() {
        return integrador.trapecio(lista.obtenerTodas());
    }

    public ListaMediciones getLista() {
        return lista;
    }
}
