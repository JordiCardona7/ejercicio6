public class Main {
    public static void main(String[] args) {
        Catalogo catalogo = new Catalogo();
        catalogo.init();

        CatalogoController controller = new CatalogoController(catalogo);
        Vista vista = new Vista(controller);

        vista.mostrarMenu();
    }
}