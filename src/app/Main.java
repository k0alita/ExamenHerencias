package app;
import exceptions.FiestaException;
import exceptions.InvitadoException;
import interfaces.Regalador;
import model.Colega;
import model.Familiar;
import model.Gorron;
import model.Invitado;
import utils.Evento;
import utils.Regalos;

public class Main {
    private static final int ROPA_MAX = 4;
    public static int contadorRopa = 0;

    // TODO 1: Crea un Array de Invitados de tamaño 10.
    public static final int MAX_INVITADOS = 10;
    public static Invitado[] invitados = new Invitado[MAX_INVITADOS];
    public static int contadorInvitados = 0;


    public static void main(String[] args) throws InvitadoException, FiestaException {
        System.out.println("--- ¡COMIENZA EL CUMPLE DE LOLO! ---");

        // TODO 2: Rellena las primeras posiciones:
        // - 3 Familiares (con nombres y stats aleatorios)
        // - 3 Colegas (con nombres y stats aleatorios)
        // - 1 Gorrón
        // PISTA: Usa un contador para saber en qué posición del array insertas
        Familiar f1 = new Familiar("Mama", MiEntradaSalida.generaAleatorioEntre(30, 60), MiEntradaSalida.generaAleatorioEntre(0, 50), false);
        Familiar f2 = new Familiar("Papa", MiEntradaSalida.generaAleatorioEntre(30,60), MiEntradaSalida.generaAleatorioEntre(0, 50), false);
        Familiar f3 = new Familiar("Tio", MiEntradaSalida.generaAleatorioEntre(30, 60), MiEntradaSalida.generaAleatorioEntre(0, 50), false);
        Colega c1 = new Colega("Pepe", MiEntradaSalida.generaAleatorioEntre(50, 70), MiEntradaSalida.generaAleatorioEntre(0, 50), false);
        Colega c2 = new Colega("Carlos", MiEntradaSalida.generaAleatorioEntre(50, 70), MiEntradaSalida.generaAleatorioEntre(0, 50), false);
        Colega c3 = new Colega("Javi", MiEntradaSalida.generaAleatorioEntre(50, 70), MiEntradaSalida.generaAleatorioEntre(0, 50), false);
        Gorron g1= new Gorron("Paco", 90, MiEntradaSalida.generaAleatorioEntre(0, 50), false);

        addInvitado(f1);
        addInvitado(f2);
        addInvitado(f3);
        addInvitado(c1);
        addInvitado(c2);
        addInvitado(c3);
        addInvitado(g1);

        int ronda = 1;
        boolean fiestaSigue = true;
        boolean yaSeAbrieronRegalos = false;

        // Bucle de la fiesta (máximo 10 rondas)
        while (fiestaSigue && ronda <= 10) {
            System.out.println("\n--- RONDA " + ronda + " ---");
            Evento eventoActual = obtenerEventoAleatorio();
            System.out.println("Evento: " + eventoActual);

            // Evitamos que se abran regalos dos veces
            while (eventoActual == Evento.APERTURA_REGALOS && yaSeAbrieronRegalos) {
                eventoActual = obtenerEventoAleatorio();
            }

            System.out.println("Evento: " + eventoActual);



            // TODO 3: Recorre el array de invitados
            for (Invitado invitado : invitados) {
                if (invitado != null) {
                    invitado.reaccionar(eventoActual);
                    if (eventoActual == Evento.APERTURA_REGALOS && invitado instanceof Regalador) {
                        Regalos regalo = ((Regalador) invitado).darRegalo();
                        System.out.println(invitado.getNombre() + " te regala " + regalo);
                        comprobarRopa(regalo);
                        yaSeAbrieronRegalos = true;
                    }
                }
            }

            // 1. Cuidado con las posiciones null del array.
            // 2. Verifica si el invitado sigue en la fiesta.
            // 3. Haz que reaccione al evento (gestiona las excepciones).
            // 4. Si es APERTURA_REGALOS y el invitado es regalador:
            //    - Pide el regalo (imprímelo por pantalla).


            // TODO 4: Chequeo de fin de fiesta
            if (contadorRopa >= ROPA_MAX) {
                fiestaSigue = false;
                System.err.println("Esta fiesta es un rollo, todo el mundo regala ropa. cada uno pa su casa");

            }

            if (invitados.length == 0) {
                fiestaSigue = false;
                System.err.println("Se ha ido todo el mundo. Vaya mojon de fiesta, Lolo");
            }

            comprobarAburrimiento();
            comprobarHambre();

            ronda++;
        }
        System.out.println("--- FIN DE LA FIESTA ---");
    }

    private static void comprobarAburrimiento() {
        for (int i = 0; i < invitados.length; i++) {
            if (invitados[i] != null) {
                if (!(invitados[i] instanceof Gorron)) {
                    if (invitados[i].getAburrimiento() >= 100) {
                        System.out.println(invitados[i].getNombre() + " se va de la fiesta aburrido");
                        invitados[i] = null;
                    }
                }

            }
        }
    }


    private static void comprobarHambre() {
        for (int i = 0; i < invitados.length; i++) {
            if (invitados[i] != null) {
                if (invitados[i] instanceof Gorron) {
                    if (invitados[i].getHambre() <= 0) {
                        System.out.println(invitados[i].getNombre() + " se va de la fiesta porque se ha hartado de comer");
                        invitados[i] = null;
                    }
                } else if (invitados[i].getHambre() >= 100) {
                    System.out.println(invitados[i].getNombre() + " se va de la fiesta porque esta hambriento");
                    invitados[i] = null;
                }

            }
        }
    }

    private static Evento obtenerEventoAleatorio() {
        int random = (int) (Math.random() * 7);
        return Evento.values()[random];
    }

    public static void addInvitado(Invitado invitado) {
        if (contadorInvitados < MAX_INVITADOS) {
            invitados[contadorInvitados] = invitado;
            contadorInvitados++;
        }
    }

    public static void comprobarRopa(Regalos regalo) throws FiestaException {
        if (regalo == Regalos.ROPA) {
            contadorRopa++;
        }
    }

 /*
    public static void mostrarInvitados() {
        for (int i = 0; i < invitados.length; i++) {
            if (invitados[i] != null) {
                System.out.println(invitados[i].toString());
            }
        }
    }

  */

}