package app;

public class MiEntradaSalida {
    public static int generaAleatorioEntre(int min, int max) {
        int random = 0, ventana;

        ventana = max - min + 1;

        return (int) (Math.random() * ventana) + min;
    }
}
