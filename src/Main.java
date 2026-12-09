public class Main {
    public static void main(String[] args) {

        Bicicleta bicicleta = new Bicicleta("Trek", 29);

        bicicleta.mostrarInformacion();

        Biblioteca biblioteca = new Biblioteca("Biblioteca Castilla y León");

        for (int i = 1; i <= 5; i++) {
            System.out.println("Añadido: " + biblioteca.agregarLibro(new Libro("Libro " + i)));
        }

        System.out.println("6º libro añadido: " + biblioteca.agregarLibro(new Libro("Libro " + 6)));

        biblioteca.mostrarLibros();
    }
}
