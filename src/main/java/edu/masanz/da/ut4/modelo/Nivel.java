package edu.masanz.da.ut4.modelo;

import edu.masanz.da.ut4.conf.Const;
import edu.masanz.da.ut4.utilidades.Util;
import edu.masanz.da.ut4.vista.consola.GUI;

public class Nivel {

    private String titulo;
    private String nivel;
    private int numNivel;
    private String nivelInicial;
    private int filas;
    private int columnas;

    public Nivel(String titulo, String nivel, int numNivel) {
        this.titulo = titulo;
        this.nivel = nivel;
        this.numNivel = numNivel;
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

       int posicion = nivel.indexOf(Const.JUGADOR);

       if (posicion == -1){
           return null;
       }

       int fila = posicion / (columnas + 1);
       int columna = posicion % (columnas + 1);

       return new Personaje(fila, columna);

    }

    public String obtenerCasilla(int fila, int columna) {

        if (!contiene(fila, columna)){
            return null;
        }

        int posicion = fila * (columnas + 1) + columna;

        return  nivel.substring(posicion, posicion + 1);
    }

    public void modificarCasilla(int fila, int columna, String casilla) {
    }

    public boolean contiene(int fila, int columna) {
        return false;
    }

    public int getFilas() {
       return filas;
    }

    public int getColumnas() {
        return columnas;
    }

    public boolean estaTerminada() {
        return false;
    }

    public boolean mover(String accion) {
        return false;
    }

    public void mostrarMapa() {
    }

    public void gestionarAccion(String accion) {
    }

    public String getTitulo() {
        return titulo;
    }

    public void reiniciar() {
    }

    public void siguienteNivel() {
    }

    public int getNumNivel() {
        return numNivel;
    }

    public String getNivelInicial() {
        return nivelInicial;
    }
}