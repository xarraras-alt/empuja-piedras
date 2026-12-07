package edu.masanz.da.ut4.utilidades;

import edu.masanz.da.ut4.conf.Const;
import edu.masanz.da.ut4.modelo.Nivel;

public class Util {

    private static final String SEPARADOR = "\n---\n";

    public static Nivel generarNivel(int n) {
        // obtiene el título y el tablero del escenario solicitado y crea un Nivel con el número recibido.
        // La numeración interna empieza en cero.
        try {
            int idxDesde = inicioNivel(n);
            int idxHasta = finNivel(n);
            String txtNivel = Const.NIVELES.substring(idxDesde, idxHasta);
            int idxFinTitulo = txtNivel.indexOf("\n");
            String titulo = txtNivel.substring(0, idxFinTitulo);
            String nivel = txtNivel.substring(idxFinTitulo + 1);
            return new Nivel(titulo, nivel, n);
        } catch (Exception e) {
            throw new RuntimeException("Error al generar el nivel " + n + ":\n" + e.getMessage());
        }
    }

    private static int inicioNivel(int n) {
        if (n == 0) { return 0; }
        int cnt = 1;
        int idxInicio = Const.NIVELES.indexOf("---") + 4;
        while (idxInicio != -1 && cnt != n) {
            idxInicio = Const.NIVELES.indexOf("---", idxInicio) + 4;
            cnt++;
        }
        return idxInicio;
    }

    private static int finNivel(int n) {
        if (n == 0) { return Const.NIVELES.indexOf("---"); }
        if (n == getTotalNiveles() - 1) { return Const.NIVELES.length(); }
        return inicioNivel(n + 1) - 4;
    }

    public static int getTotalNiveles() {
        if (Const.NIVELES == null || Const.NIVELES.isEmpty()) {
            return 0;
        }
        int n = 1;
        int idxSeparador = Const.NIVELES.indexOf("---");
        while (idxSeparador != -1) {
            idxSeparador = Const.NIVELES.indexOf("---", idxSeparador + 3);
            n++;
        }
        return n;
    }
}
