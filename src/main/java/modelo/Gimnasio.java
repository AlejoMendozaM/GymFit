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

    private Socio buscarPorDocumento(String documento) {
        for (Socio s : socio) {
            if (s.getDocumento().equalsIgnoreCase(documento)) {
                return s;
            }
        }
        return null;
    }

    private int contarClasesInscritas(String documento) {
        int contador = 0;
        for (Clase c : clase) {
            for (Socio s : c.getInscritos()) {
                if (s.getDocumento().equalsIgnoreCase(documento)) {
                    contador++;
                }
            }
        }
        return contador;
    }

    private Socio buscarSocioEnLista(ArrayList<Socio> lista, String documento) {
        for (Socio s : lista) {
            if (s.getDocumento().equalsIgnoreCase(documento)) {
                return s;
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
            } else {
                for (Socio s : claseActual.getInscritos()) {
                    verClases += s.getNombre() + ", ";
                }
            }
            // segundo resultado con lista de espera
            verClases += "\n";
            verClases += "---LISTA DE ESPERA---";
            if (claseActual.getListaDeEspera().isEmpty()) {
                verClases += "No hay nadie en la lista de espera;";
            } else {
                for (Socio d : claseActual.getListaDeEspera()) {
                    verClases += d.getNombre() + ", ";
                }
            }
            verClases += "\n";
        }

        return verClases;
    }

    // RF2. Inscribir socio - boton "Inscribir"
    public String inscribir(String documento, String nombre, String plan, String codigoClase) {

        Clase claseActual = buscarPorCodigo(codigoClase);
        if (claseActual == null) {
            return "ERROR: La clase no existe";
        }

        if (documento.isEmpty()) {
            return "ERROR: El documento no debe de estar vacio";
        }
        if (nombre.isEmpty()) {
            return "ERROR: El nombre no debe estar vacio";
        }

        Socio socioActual = buscarPorDocumento(documento);
        if (socioActual != null) { // si encuentra el socio
            if (!socioActual.getNombre().equalsIgnoreCase(nombre)) {
                return "ERROR: El nombre no coincide con el documento registrado";
            }
        } else { // si no lo encuentra, creelo y añadalo
            socioActual = new Socio(documento, nombre, plan);
            socio.add(socioActual);
        }

        for (Socio s : claseActual.getInscritos()) {
            if (s.getDocumento().equalsIgnoreCase(documento)) {
                return "ERROR: El socio ya esta en los inscritos";
            }
        }

        for (Socio a : claseActual.getListaDeEspera()) {
            if (a.getDocumento().equalsIgnoreCase(documento)) {
                return "ERROR: El socio ya esta en la lista de espera";
            }
        }

        if (socioActual.getPlan().equalsIgnoreCase("BASICO")) {
            int clasesInscritas = contarClasesInscritas(documento);
            if (clasesInscritas >= 2) {
                return "ERROR: Un socio con plan BASICO solo puede estar en maximo 2 clases";
            }
        }

        if (claseActual.getInscritos().size() < claseActual.getCupo()) {
            claseActual.getInscritos().add(socioActual);
            return "Socio " + socioActual.getNombre() + " inscrito exitosamente en " + claseActual.getNombre();
        } else {
            claseActual.getListaDeEspera().add(socioActual);
            int posicion = claseActual.getListaDeEspera().size();
            return "Clase llena. Socio " + socioActual.getNombre() + " agregado a lista de espera en posicion " + posicion;
        }
    }

    // RF3. Cancelar inscripcion - boton "Cancelar inscripcion"
    public String cancelar(String documento, String codigoClase) {
        Socio socioActual = buscarPorDocumento(documento);
        Clase claseActual = buscarPorCodigo(codigoClase);

        if (claseActual == null) {
            return "ERROR: la clase no existe";
        }
        if (socioActual == null) {
            return "ERROR: el socio no existe";
        }

        Socio enInscritos = buscarSocioEnLista(claseActual.getInscritos(), documento);
        Socio enEspera = buscarSocioEnLista(claseActual.getListaDeEspera(), documento);

        if (enInscritos == null && enEspera == null) {
            return "ERROR: el socio no esta inscrito ni en espera en esta clase";
        }

        //si el socio esta en espera:
        if (enEspera != null) {
            claseActual.getListaDeEspera().remove(enEspera); //sale de la lista de espera
            return "Socio " + socioActual.getNombre() + " eliminado de la lista de espera";
        }
        
        claseActual.getInscritos().remove(enInscritos);
        String saltados = "";
        Socio promovido = null;

        for (int i = 0; i < claseActual.getListaDeEspera().size(); i++) {
            Socio candidato = claseActual.getListaDeEspera().get(i);

            if (candidato.getPlan().equalsIgnoreCase("BASICO")
                    && contarClasesInscritas(candidato.getDocumento()) >= 2) {
                saltados += candidato.getNombre() + ", ";
            } else {
                promovido = candidato;
                claseActual.getListaDeEspera().remove(i);
                claseActual.getInscritos().add(promovido);
                break;
            }
        }

        String respuesta = "Inscripcion de " + socioActual.getNombre() + " cancelada.";
        if (!saltados.isEmpty()) {
            respuesta += " Se salto en espera a: " + saltados;
        }
        if (promovido != null) {
            respuesta += " Paso a inscrito: " + promovido.getNombre();
        } else {
            respuesta += " Nadie de la lista de espera pudo ocupar el cupo.";
        }

        return respuesta;
    }
}
