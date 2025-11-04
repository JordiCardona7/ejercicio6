public abstract class Dispositivo implements Comparable<Dispositivo> {
    protected int id;
    protected String nombre;
    protected String fabricante;
    protected double consumoW;

    public Dispositivo(int id,String nombre, String fabricante, double consumoW) {
        this.id = id;
        this.consumoW = consumoW;
        this.fabricante = fabricante;
        this.nombre = nombre;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getFabricante() {
        return fabricante;
    }

    public double getConsumoW() {
        return consumoW;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setConsumoW(double consumoW) {
        this.consumoW = consumoW;
    }

    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public int compareTo(Dispositivo otro) {
        if (this.consumoW < otro.consumoW) return -1;
        else if (this.consumoW > otro.consumoW) return 1;
        else return 0;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) return false;
        if (!(obj instanceof Dispositivo)) return false;
        Dispositivo otro = (Dispositivo) obj;
        return this.id == otro.id; // igualdad básica por id
    }

    @Override
    public String toString() {
        return "#" + id + " " + nombre + " (" + fabricante + ") - " + consumoW + "W";
    }



}
