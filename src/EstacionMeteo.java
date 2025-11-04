import java.util.ArrayList;
import java.util.List;

public class EstacionMeteo extends Dispositivo implements iMedible, iRegistrable {
    private double temperaturaC;
    private double velocidadViento;
    private final List<String> bitacora = new ArrayList<>();

    public EstacionMeteo(int id, String nombre, String fabricante, double consumoW,
                         double temperaturaC, double velocidadViento) {
        super(id, nombre, fabricante, consumoW);
        this.temperaturaC = temperaturaC;
        this.velocidadViento = velocidadViento;
    }

    @Override
    public String medir() {
        return "Temperatura: " + temperaturaC + "°C | Viento: " + velocidadViento + " m/s";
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