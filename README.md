# Esfera de Kirby (Forge 1.20.1)

- Bloque **Esfera de piedra** (solo en modo creativo: pestaña "Esfera de Kirby" o `/give @s esferakirby:esfera_de_piedra`). Se coloca como cualquier bloque, es irrompible y no tiene receta.
- Clic derecho sobre la esfera: suena `esfera_kirby.ogg` (tu .wav convertido) para todos los cercanos.
- Logro secreto (oculto hasta desbloquearlo): **Sonidos del pasado** / *Haz sonar la esfera de Kirby*.
- El icono del logro y del ítem es la foto recortada.

## Compilar el .jar
Necesitas JDK 17.

    ./gradlew build        (Windows: gradlew.bat build)

El jar queda en `build/libs/esferakirby-1.0.0.jar` -> cópialo a la carpeta `mods` de Minecraft 1.20.1 con Forge 47.x.

Sin instalar nada: sube esta carpeta a un repo de GitHub, pestaña Actions > "Compilar mod" > Run workflow, y descarga el jar del artefacto.

## Cambiar cosas
- Sonido: reemplaza `src/main/resources/assets/esferakirby/sounds/esfera_kirby.ogg` (ogg vorbis MONO).
- Imagen: `src/main/resources/assets/esferakirby/textures/item/esfera_de_piedra.png`.
