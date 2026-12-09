public class Bicicleta {

    private String marca;
    private Rueda delantera;
    private Rueda trasera;

    public Bicicleta(String marca, double diametroRueda) {
        this.marca = marca;
        this.delantera = new Rueda(diametroRueda);
        this.trasera = new Rueda(diametroRueda);
    }

    public void mostrarInformacion() {
        System.out.println("Bicicleta: " + this.marca);
        System.out.println("Rueda delantera: " + delantera.getDiametro());
        System.out.println("Rueda trasera: " + trasera.getDiametro());
    }
}
