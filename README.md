# Regresión Lineal por Mínimos Cuadrados (Java)

Práctica de la Unidad 5 de Métodos Numéricos, Instituto Tecnológico Superior de Xalapa.
Docente: Vásquez Herrera Víctor Hugo.
Alumna:Andrés Garrido Denisse Itzel.

El programa calcula una regresión lineal simple por el método de mínimos cuadrados y obtiene:

- Pendiente (β1) y ordenada al origen (β0)
- Coeficiente de correlación de Pearson (r)
- Coeficiente de determinación (r²)
- Predicciones con el modelo ajustado

## Cómo clonar

```bash
git clone https://github.com/TU_USUARIO/regresion-lineal-minimos-cuadrados.git
cd regresion-lineal-minimos-cuadrados
```

## Cómo compilar

Desde la carpeta principal del proyecto:

```bash
javac -d out src/Ajuste_de_Funciones/*.java
```

Esto crea la carpeta `out` con los archivos `.class`.

## Cómo ejecutar

```bash
java -cp out Ajuste_de_Funciones.Main
```

## Estructura del proyecto

```
regresion-lineal-minimos-cuadrados/
├── src/
│   └── Ajuste_de_Funciones/
│       ├── RegresionLineal.java   (cálculo de la regresión, r y r²)
│       └── Main.java              (datos de prueba y ejecución)
├── .gitignore
└── README.md
```

## Salida esperada

```
===== PRUEBA 1: datos para verificar a mano =====
--- RESULTADOS DE MINIMOS CUADRADOS Y CORRELACION ---
Sumatorias: n=5, X= 15.0, Y= 20.0, X2= 55.0, Y2= 86.0, XY= 66.0
Pendiente (beta1): 0.6000
Ordenada al origen (beta0): 2.2000
Modelo obtenido: Y = 2.2000 + 0.6000X
Coeficiente de Pearson (r): 0.7746
Coeficiente de Determinacion (r2): 0.6000
Prediccion para X = 6: Y = 5.8000
```

## Fórmulas utilizadas

- β1 = (n·ΣXY − ΣX·ΣY) / (n·ΣX² − (ΣX)²)
- β0 = (ΣY − β1·ΣX) / n
- r = (n·ΣXY − ΣX·ΣY) / √[(n·ΣX² − (ΣX)²)·(n·ΣY² − (ΣY)²)]
- r² = r · r
