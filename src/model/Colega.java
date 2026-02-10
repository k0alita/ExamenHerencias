package model;

import app.MiEntradaSalida;
import exceptions.InvitadoException;
import interfaces.Invitados;
import interfaces.Regalador;
import utils.Evento;
import utils.Regalos;

public class Colega extends Invitado implements Invitados, Regalador {

    public Colega(String nombre, int hambre, int aburrimiento, boolean fueraDeJuego) throws InvitadoException {
        super(nombre, hambre, aburrimiento, fueraDeJuego);
    }

    @Override
    public void reaccionar(Evento evento) throws InvitadoException {
        if (evento == Evento.MUSICA_ALTA) {
            setAburrimiento(getAburrimiento() - 30);
        } else if (evento == Evento.MUSICA_BAJA) {
            setAburrimiento(getAburrimiento() + 20);
        } else if (evento == Evento.BAILE) {
            setAburrimiento(getAburrimiento() - 30);
        }
    }

    @Override
    public Regalos darRegalo() {
        int numero = MiEntradaSalida.generaAleatorioEntre(1, 2);
        if (numero == 1) {
            return Regalos.JUGUETES;
        } else if (numero == 2) {
            return Regalos.ROPA;
        }
        return null;
    }
}
