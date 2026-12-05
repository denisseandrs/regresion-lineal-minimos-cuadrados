package Ajuste_de_Funciones;

/**
 * Clase principal para probar la regresion lineal por minimos cuadrados.
 * Ejecuta dos conjuntos de datos de prueba.
 */
public class Main {

    public static void main(String[] args) {

        // ---------- PRUEBA 1: datos sencillos (se puede verificar a mano) ----------
        System.out.println("===== PRUEBA 1: datos para verificar a mano =====");
        double[] x1 = {1, 2, 3, 4, 5};
        double[] y1 = {2, 4, 5, 4, 5};

        double[] res1 = RegresionLineal.calcularMinimosCuadrados(x1, y1);
        double pred1 = RegresionLineal.predecir(res1[0], res1[1], 6);
        System.out.printf("Prediccion para X = 6: Y = %.4f%n", pred1);

        System.out.println();

        // ---------- PRUEBA 2: horas de estudio vs calificacion ----------
        System.out.println("===== PRUEBA 2: horas de estudio vs calificacion =====");
        double[] x2 = {1, 2, 3, 4, 5, 6, 7, 8};         // horas de estudio
        double[] y2 = {52, 58, 61, 67, 72, 75, 83, 88}; // calificacion

        double[] res2 = RegresionLineal.calcularMinimosCuadrados(x2, y2);
        double pred2 = RegresionLineal.predecir(res2[0], res2[1], 10);
        System.out.printf("Prediccion para X = 10 horas: Y = %.4f%n", pred2);
    }
}
