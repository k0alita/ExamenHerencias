package interfaces;

import exceptions.InvitadoException;
import utils.Evento;

public interface Invitados {
    public void reaccionar(Evento evento) throws InvitadoException;
}
