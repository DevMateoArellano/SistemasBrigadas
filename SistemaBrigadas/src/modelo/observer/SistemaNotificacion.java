package modelo.observer;

import java.util.ArrayList;
import java.util.List;

public class SistemaNotificacion implements ISujeto {
    private List<IObservador> observadores;
    private static SistemaNotificacion instancia;
    
    private SistemaNotificacion() {
        observadores = new ArrayList<>();
    }
    
    public static SistemaNotificacion getInstancia() {
        if (instancia == null) {
            instancia = new SistemaNotificacion();
        }
        return instancia;
    }
    
    @Override
    public void agregarObservador(IObservador observador) {
        if (!observadores.contains(observador)) {
            observadores.add(observador);
        }
    }
    
    @Override
    public void eliminarObservador(IObservador observador) {
        observadores.remove(observador);
    }
    
    @Override
    public void notificarObservadores(String mensaje) {
        for (IObservador observador : observadores) {
            observador.actualizar(mensaje);
        }
    }
    
    public void notificarNuevaVisita(String comunidad, String fecha) {
        notificarObservadores("Nueva visita programada para " + comunidad + " el " + fecha);
    }
    
    public void notificarNuevoRegistro(String persona, String enfermedad) {
        notificarObservadores("Nuevo registro médico para " + persona + " - " + enfermedad);
    }
}
