package model;

import exceptions.InvitadoException;
import interfaces.Invitados;
import utils.Evento;

public abstract class Invitado implements Invitados{
    private String nombre;
    private int hambre;
    private int aburrimiento;
    private boolean fueraDeJuego;

    public Invitado(String nombre, int hambre, int aburrimiento, boolean fueraDeJuego) throws InvitadoException {
        this.nombre = nombre;
        setHambre(hambre);
        setAburrimiento(aburrimiento);
        this.fueraDeJuego = fueraDeJuego;
    }

    public String getNombre() {
        return nombre;
    }

    public int getHambre() {
        return hambre;
    }

    public void setHambre(int hambre) throws InvitadoException{
//        if (hambre < 0 || hambre > 100 ) {
//            throw new InvitadoException("El hambre tiene que estar entre 0 y 100");
//        }
        this.hambre = hambre;
    }

    public int getAburrimiento() {
        return aburrimiento;
    }

    public void setAburrimiento(int aburrimiento) throws InvitadoException {
//        if (hambre < 0 || hambre > 100 ) {
//            throw new InvitadoException("El hambre tiene que estar entre 0 y 100");
//        }
        this.aburrimiento = aburrimiento;
    }

    public void reaccionar(Evento evento) throws InvitadoException {{
                if (evento == Evento.CORTE_TARTA) {
                    setHambre(getHambre() + 10);
                } else if (evento == Evento.MUSICA_ALTA) {
                    setAburrimiento(getAburrimiento() + 20);
                } else if (evento == Evento.MUSICA_BAJA) {
                    setAburrimiento(getAburrimiento() - 20);
                } else if (evento == Evento.CHARLITA_COLOQUIAL) {
                   setAburrimiento(getAburrimiento() - 20);
                } else if (evento == Evento.PIÑATA) {
                    setAburrimiento(getAburrimiento() - 20);
                    setHambre(getHambre() + 5);
                }
            }
        }

    @Override
    public String toString() {
        return "Invitado{" +
                "nombre='" + nombre + '\'' +
                ", hambre=" + hambre +
                ", aburrimiento=" + aburrimiento +
                ", fueraDeJuego=" + fueraDeJuego +
                '}';
    }
    }

