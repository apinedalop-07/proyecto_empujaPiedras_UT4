package edu.masanz.da.ut4.utilidades;

import edu.masanz.da.ut4.conf.Const;
import edu.masanz.da.ut4.modelo.Nivel;

import java.sql.Struct;

public class Util {

    public static Nivel generarNivel(int n) {
        int inicio = 0;
        int fin = Const.NIVELES.indexOf("---\n");  // Separador

        for (int i = 0; i < n; i++) {
            inicio = fin + 4;
            fin = Const.NIVELES.indexOf("---\n", inicio);
        }

        // Operador ternario
        fin = fin == -1 ? Const.NIVELES.length() : fin; //No lo he entendido

        int separador = Const.NIVELES.indexOf("\n", inicio);

        String titulo = Const.NIVELES.substring(inicio, separador);

        String tablero = Const.NIVELES.substring(separador + 1, fin);

        return new Nivel(titulo, tablero, n);
    }

    public static int getTotalNiveles() {
        int numNiveles = 1;
        int posicion = 0;

        boolean masNiveles = true;

        while ((posicion = Const.NIVELES.indexOf("---\n", posicion)) != -1){
            numNiveles++;
            posicion += 4;
        }
        return numNiveles;
    }
}