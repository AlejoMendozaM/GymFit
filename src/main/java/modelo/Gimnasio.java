package modelo;

import java.util.ArrayList;

/**
 * Clase contenedora del sistema: implemente aqui la logica. Use ArrayList para
 * guardar los objetos. Cree en el paquete modelo las demas clases que necesite.
 * NO cambie el nombre ni los parametros de estos metodos: el controlador los
 * usa tal cual.
 */
public class Gimnasio {

    private ArrayList<Clase> clase;
    private ArrayList<Socio> socio;

    public Gimnasio() {
        socio = new ArrayList<>();
        clase = new ArrayList<>();
    }

    private Clase buscarPorCodigo(String codigo) {
        for (Clase cod : clase) {
            if (cod.getCodigo().equalsIgnoreCase(codigo)) {
                return cod;
            }
        }
        return null;
    }

    // RF1. Clases grupales - boton "Registrar clase"
    public String registrarClase(String codigo, String nombre, int cupo) {

        if (codigo.isEmpty() || nombre.isEmpty()) {
            return "ERROR: El nombre/codigo son obligatorios";
        }

        if (buscarPorCodigo(codigo) != null) {
            return "ERROR: El codigo no debe de estar repetido";
        }

        if (cupo < 1 || cupo > 30) {
            return "ERROR: El cupo debe de estar entre 1 y 30";
        }

        Clase nuevaClase = new Clase(nombre, codigo, cupo);
        clase.add(nuevaClase);

        return "CLase: " + codigo + " registrada exitosamente!";
    }

    // RF1. Clases grupales - boton "Ver clases"
    public String verClases() {

        if (clase.isEmpty()) {
            return "ERROR: No hay clases registradas";
        }

        String verClases = "";
        for (Clase claseActual : clase) {
            //primer resultado con encabezado: codigo, nombre y (cuantos inscritos hay / cupo maximo)

            verClases += claseActual.getCodigo() + " - " + claseActual.getNombre()
                    + " (" + claseActual.getInscritos().size() + "/" + claseActual.getCupo() + ")\n";

            verClases += "---INSCRITOS---";
            if (claseActual.getInscritos().isEmpty()) {
              verClases += "No hay ningun inscrito";
            }else{
                for(Socio s: claseActual.getInscritos()){
                    verClases += s.getNombre()+ ", ";
                }
            }
            // segundo resultado con lista de espera
            verClases += "\n";
            verClases += "---LISTA DE ESPERA---";
            if(claseActual.getListaDeEspera().isEmpty()){
                verClases += "No hay nadie en la lista de espera;";
            }else{
                for(Socio d: claseActual.getListaDeEspera()){
                    verClases += d.getNombre()+ ", ";
                }
            }
            verClases += "\n";
        }

        return verClases;
    }

    // RF2. Inscribir socio - boton "Inscribir"
    public String inscribir(String documento, String nombre, String plan, String codigoClase) {
        return "inscribir: sin implementar";
    }

    // RF3. Cancelar inscripcion - boton "Cancelar inscripcion"
    public String cancelar(String documento, String codigoClase) {
        return "cancelar: sin implementar";
    }
}
