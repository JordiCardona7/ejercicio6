import java.util.List;

public class CatalogoController {
    private final Catalogo catalogo;

    public CatalogoController(Catalogo catalogo) {
        this.catalogo = catalogo;
    }

    public List<String> listarComoTexto() {
        List<Dispositivo> lista = catalogo.listar();
        java.util.List<String> resultado = new java.util.ArrayList<>();
        for (Dispositivo d : lista) {
            resultado.add(d.toString());
        }
        return resultado;
    }

    public String detalleDispositivo(Dispositivo d) {
        String texto = d.toString();
        if (d instanceof iMedible) {
            texto += "\n  Medición: " + ((iMedible) d).medir();
        }
        if (d instanceof iAccionable) {
            texto += "\n  Acciones disponibles: abrir/cerrar o rociar/capturar";
        }
        if (d instanceof iRegistrable) {
            texto += "\n  Eventos registrados: " + ((iRegistrable) d).obtenerBitacora();
        }
        return texto;
    }

    public String buscarPorId(int id) {
        Dispositivo d = catalogo.buscar(id);
        if (d != null) {
            return detalleDispositivo(d);
        } else {
            return "No se encontró dispositivo con id " + id;
        }
    }

    public String buscarPorNombre(String nombre) {
        Dispositivo d = catalogo.buscar(nombre);
        if (d != null) {
            return detalleDispositivo(d);
        } else {
            return "No se encontró dispositivo con nombre " + nombre;
        }
    }

    public List<String> ordenarPorConsumoComoTexto() {
        List<Dispositivo> lista = catalogo.ordenarPorConsumoAsc();
        List<String> resultado = new java.util.ArrayList<>();
        for (Dispositivo d : lista) {
            resultado.add(d.toString());
        }
        return resultado;
    }
}
