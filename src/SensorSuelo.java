import java.util.ArrayList;
import java.util.List;

public class SensorSuelo extends Dispositivo implements iMedible, iRegistrable {
    private double humedad;
    private double ph;
    private final List<String> bitacora = new ArrayList<>();

    public SensorSuelo(int id, String nombre, String fabricante, double consumoW, double humedad, double ph) {
        super(id, nombre, fabricante, consumoW);
        this.humedad = humedad;
        this.ph = ph;
    }

    @Override
    public String medir() {
        return "Humedad: " + humedad + "% | pH: " + ph;
    }

    @Override
    public void registrarEvento(String evento) {
        bitacora.add(evento);
    }

    @Override
    public List<String> obtenerBitacora() {
        return bitacora;
    }
}