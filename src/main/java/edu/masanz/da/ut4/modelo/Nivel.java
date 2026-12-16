package edu.masanz.da.ut4.modelo;

import edu.masanz.da.ut4.conf.Const;
import edu.masanz.da.ut4.utilidades.Util;
import edu.masanz.da.ut4.vista.consola.GUI;

public class Nivel {

    private String titulo;
    private int numNivel;
    private String nivelInicial;
    private String nivelActual;
    private Personaje personaje;

    public Nivel(String titulo, String nivel, int numNivel) {
        this.titulo = titulo;
        nivelInicial = nivel;
        nivelActual = nivelInicial;
        this.numNivel = numNivel;
        personaje = buscarPersonaje();

        if (personaje == null){
            throw new RuntimeException("No hay posición definida para el jugador en este nivel");
        }
    }

    public static void main(String[] args) {
        String textolvl = "......\n"
                + "......\n"
                + ".JP.D.\n"
                + "......\n"
                + "......\n";
        Nivel nivel = new Nivel("prueba", textolvl, 1);
        Personaje p = nivel.buscarPersonaje();
        System.out.println(p);
    }

    public Personaje buscarPersonaje() {

        for (int fila = 0; fila < getFilas(); fila++) {

            for (int col = 0; col < getColumnas(); col++) {

                if(Const.JUGADOR.equals(obtenerCasilla(fila, col))){
                    return new Personaje(fila, col);
                }

            }
        }
        return null;
    }

    public String obtenerCasilla(int fila, int columna) {

        if (!contiene(fila, columna)){
            return null;
        }

        int posicion = fila * (getColumnas() + 1) + columna;

        return  nivelActual.substring(posicion, posicion + 1);
    }

    public void modificarCasilla(int fila, int columna, String casilla) {
        if (contiene(fila, columna)){
            int posicion = fila * (getColumnas() + 1) + columna;
            nivelActual = nivelActual.substring(0, posicion) + casilla + nivelActual.substring(posicion + 1);
        }
    }

    public boolean contiene(int fila, int columna) {
        return fila >= 0 && fila < getFilas() && columna >= 0 && columna <getColumnas();
    }

    public int getFilas() {
       int numFilas = 0;

        for (int i = 0; i < nivelActual.length(); i++) {
            if (nivelActual.charAt(i) == '\n'){
                numFilas++;
            }
        }
        return numFilas;
    }

    public int getColumnas() {
        int numCols = 0;

        for (int i = 0; i < nivelActual.length(); i++) {
            if (nivelActual.charAt(i) == '\n'){
                break;
            }
            numCols++;
        }
        return numCols;
    }

    public boolean estaTerminada() {

        for (int fila = 0; fila < getFilas(); fila++) {

            for (int col = 0; col < getColumnas(); col++) {

                if (Const.PIEDRA.equals(obtenerCasilla(fila, col))){
                    return false;
                }
            }
        }
        return true;
    }

    public boolean mover(String accion) {

        if (estaTerminada()){
            return false;
        }

        if (accion == null){
            return false;
        }

        int fila = personaje.getFila();
        int col = personaje.getColumna();

        switch (accion){
            case "W" -> fila--;
            case "A" -> col--;
            case "S" -> fila++;
            case "D" -> col++;
            default -> {
                return false;
            }
        }

        if (!contiene(fila, col)){
            return false;
        }
        String casillaDestino = obtenerCasilla(fila, col);

        // CASO A: LA CASILLA ESTÁ LIBRE

        if (Const.LIBRE.equals(casillaDestino)){
            modificarCasilla(personaje.getFila(), personaje.getColumna(), Const.LIBRE);
            modificarCasilla(fila, col, Const.JUGADOR);
            personaje.setFila(fila);
            personaje.setColumna(col);
            return true;
        }

        // CASO B: LA CASILLA CONTIENE UNA PIEDRA

        if (Const.PIEDRA.equals(casillaDestino)){
            int filaPiedra = fila;
            int colPiedra = col;

            switch (accion){
                case "W" -> fila--;
                case "A" -> col--;
                case "S" -> fila++;
                case "D" -> col++;
            }

            casillaDestino = obtenerCasilla(fila, col);
            if (Const.LIBRE.equals(casillaDestino) || Const.DESTINO.equals(casillaDestino)){
                modificarCasilla(personaje.getFila(), personaje.getColumna(), Const.LIBRE);
                modificarCasilla(filaPiedra, colPiedra, Const.JUGADOR);

                if (Const.LIBRE.equals(casillaDestino)){
                    modificarCasilla(fila, col, Const.PIEDRA);
                } else {
                    modificarCasilla(fila, col, Const.COLOCADA);
                }
            }

            // ACTUALIZAMOS LA POSICIÓN DEL PERSONAJE
            personaje.setFila(filaPiedra);
            personaje.setColumna(colPiedra);

        }

        return true;

    }

    public void mostrarMapa() {
        GUI.nuevaLinea();

        for (int fila = 0; fila < getFilas(); fila++) {
            for (int col = 0; col < getColumnas(); col++) {

                String casilla = obtenerCasilla(fila, col);
                GUI.mostrarCasilla(casilla);

            }

            GUI.nuevaLinea();
        }
    }

    public void gestionarAccion(String accion) {
        switch (accion){
            case "W":
            case "A":
            case "S":
            case "D":
                boolean resultado = mover(accion);
                if (resultado){
                    GUI.mostrarMensaje("Te has movido a la fila"
                    + personaje.getFila() + " y a la columna " +
                    personaje.getColumna() + ".");
                }
                break;

            case "0": break;
            default: GUI.mostrarMensaje("Acción desconocida." +
                    "Pulsa 3 para consultar al menú.");
        }
    }

    public String getTitulo() {
        return titulo;
    }

    public void reiniciar() {
        nivelActual = nivelInicial;
        personaje = buscarPersonaje();
    }

    public void siguienteNivel() {
        Nivel nivel = Util.generarNivel(numNivel + 1);
        if (numNivel <= 0){
            numNivel = 1;
        } else if (numNivel >= Util.getTotalNiveles()) {
            return;
        }

        nivelInicial = nivel.getNivelInicial();
        titulo = nivel.getTitulo();
        numNivel = nivel.getNumNivel();
        nivelActual = nivelInicial;
        personaje = buscarPersonaje();
    }

    public int getNumNivel() {
        return numNivel;
    }

    public String getNivelInicial() {
        return nivelInicial;
    }
}