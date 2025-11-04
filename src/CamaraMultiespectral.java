import java.util.ArrayList;
import java.util.List;

public class CamaraMultiespectral extends Dispositivo implements iRegistrable {
    private final List<String> bitacora = new ArrayList<>();

    public CamaraMultiespectral(int id, String nombre, String fabricante, double consumoW) {
        super(id, nombre, fabricante, consumoW);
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