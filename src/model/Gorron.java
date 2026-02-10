package model;

import exceptions.InvitadoException;
import interfaces.Invitados;
import interfaces.Regalador;
import utils.Evento;

public class Gorron extends Invitado implements Invitados {

    public Gorron(String nombre, int hambre, int aburrimiento, boolean fueraDeJuego) throws InvitadoException {
        super(nombre, hambre, aburrimiento, fueraDeJuego);
    }



    @Override
    public void reaccionar(Evento evento) throws InvitadoException {
        if (evento == Evento.CORTE_TARTA) {
            setHambre(getHambre() - 30);
        } else if (evento == Evento.BAILE) {
            setAburrimiento(getAburrimiento() + 5);
        } else if (evento != Evento.CORTE_TARTA) {
            robarComida(evento);
        }
    }

    public void robarComida(Evento evento) throws InvitadoException{
        setHambre(getHambre() - 5);
        if (evento == Evento.MUSICA_ALTA || evento == Evento.APERTURA_REGALOS || evento == Evento.PIÑATA || evento == Evento.BAILE) {
            setHambre(getHambre() - 10);
        }
    }
}
