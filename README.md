# Practica_PSM - Juego del Ahorcado

Repositorio de la práctica de medición software de la asignatura Calidad, Medición y Estimación de Productos y Procesos Software (UHU).

Autora: Miryam Merchán León

## Descripción del proyecto
Consiste en desarrollar el juego del ahorcado en consola con Java en dos incrementos, aplicando un plan de medición basado en PSM y el registro de tiempos y defectos con Process Dashboard (PSP0.1):

- Versión 1.0: partida individual contra la máquina. El programa elige una palabra aleatoria de una lista predefinida, la muestra con guiones, permite introducir letras destapando las acertadas, dibuja el ahorcado poco a poco hasta un máximo de 6 fallos y avisa al ganar o perder.
- Versión 1.1 (actual): modo competición para dos jugadores al mejor de cinco partidas, alternando roles y ocultando la palara al adversario. Además impide que repetir una letra ya introducida consuma un nuevo intento e incluye pruebas unitarias con JUnit para verificar que todo lo de la v1.0 sigue funcionando. 

## Estructura del repositorio
- `src/Main.java`: bucle principal del juego y lectura de letras por consola.
- `src/JuegoAhorcado.java`: lógica de la partida (palabras, progreso, aciertos, errores y condiciones de victoria o derrota).
- `src/DibujoAhorcado.java`: dibujo progresivo del ahorcado en consola según el número de fallos (de 0 a 6).
- `doc/Tarea9_Plan_Medicion_PSM.pdf`: plan de medición PSM entregado en E1.
- `doc/E2_Informe_Intermedio_v1.0.pdf`: informe intermedio de la versión 1.0 e hipótesis de mejora para la v1.1.
- `doc/pdash-Miryam-2026-12-18.zip`: respaldo de Process Dashboard con las mediciones de v1.0 y v1.1.
- `test/JuegoAhorcadoTest.java`: pruebas unitarias con JUnit (regresión de v1.0 y nuevas funcionalidades de v1.1).

## Requisitos y cómo ejecutarlo

Se necesita tener instalado Java (JDK). Se puede ejecutar directamente abriendo `src/Main.java` desde un IDE como Visual Studio Code, o desde la terminal en la carpeta raíz del repositorio (funciona en Windows, macOS y Linux):

1. Compilar:

```bash
javac src/*.java
```

2. Ejecutar:

```bash
java -cp src Main
```

## Organización y medición

- Las tareas se gestionan con GitHub Project (Issues, Milestones y dos iteraciones), trabajando cada Issue en su propia rama y cerrándola mediante Pull Request hacia `main`.
- Los tiempos por fase, las estimaciones, las LOC y los defectos se registran en Process Dashboard siguiendo la plantilla PSP0.1.