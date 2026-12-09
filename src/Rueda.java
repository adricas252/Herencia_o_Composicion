public class Rueda {

    private double diametro;

    public Rueda(double diametro) {
        if (diametro <= 0) {
            throw new IllegalArgumentException("El diametro debe ser mayor a 0");
        }
        this.diametro = diametro;
    }

    public double getDiametro() {
        return diametro;
    }
}
