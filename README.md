# Pulso Campus

Pulso Campus es una aplicación nativa para Android que reúne noticias, revistas mensuales y resúmenes semanales en video de la Universidad Técnica Estatal de Quevedo (UTEQ). La aplicación consulta las publicaciones en Supabase y abre sus enlaces oficiales en el navegador o en YouTube.

<img width="1224" height="629" alt="image" src="https://github.com/user-attachments/assets/599f82a2-5d49-41a6-88e3-615e31485b97" />

<img width="1187" height="685" alt="image" src="https://github.com/user-attachments/assets/0882ac83-370b-46ff-a09d-686e7bc8e4c9" />

<img width="1167" height="654" alt="image" src="https://github.com/user-attachments/assets/c032b64a-4e6f-4b60-8263-b7d91035ec1a" />

Enlace informe: file:///C:/Users/Sala304_PC24/Downloads/Informe_Pulso_Campus_Actividad.pdf 
## Funciones

| Sección | Contenido | Orden |
| --- | --- | --- |
| Noticias | Categoría, titular, portada, fecha y enlace al artículo. | Fecha de publicación descendente. |
| Revistas | Portada a la izquierda y título, mes, año y enlace al PDF a la derecha. | Año y mes descendentes. |
| Videos | Título, miniatura, fecha y enlace de reproducción. | Fecha de publicación descendente. |

Cada sección consulta hasta **10 publicaciones**. Las listas usan `ListView` con adaptadores personalizados, Glide carga las imágenes y `Intent.ACTION_VIEW` abre los enlaces.

## Tecnologías y requisitos

- Android Studio y Gradle Wrapper.
- Kotlin y vistas XML.
- SDK de Supabase para Kotlin con Postgrest y Glide.
- **Android SDK Platform 37** para compilar.
- **Android 14 (API 34) o superior** para ejecutar la aplicación.
- Un proyecto de Supabase con acceso de lectura a `noticias`, `revistas` y `videos_youtube`.

## Configuración

1. Clona el repositorio y abre la carpeta que contiene `settings.gradle.kts` en Android Studio.

   ```bash
   git clone https://github.com/Jplazap/PulsoCampus.git
   ```

2. En el panel de tu proyecto de Supabase, abre **SQL Editor → New query**. Ejecuta el contenido completo de `PulsoCampus_Importar_30.sql`, incluido en la distribución de la versión corregida. El script prepara las tablas y carga diez publicaciones oficiales de cada tipo. Puedes ejecutarlo de nuevo para completar una base que ya tenga la carga anterior.
3. En `local.properties`, en la raíz del proyecto, agrega la URL y la clave publicable de tu proyecto de Supabase debajo de la configuración del SDK.

   ```properties
   SUPABASE_URL=https://TU_PROYECTO.supabase.co
   SUPABASE_ANON_KEY=sb_publishable_TU_CLAVE
   ```

4. Sincroniza Gradle y pulsa **Run** con un dispositivo compatible. El archivo `local.properties` se mantiene en tu equipo. Usa la clave publicable en la app y conserva las claves privadas en el servidor.

## Compilación y validación

Desde la raíz del proyecto, ejecuta en PowerShell:

```powershell
.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest
```

En el dispositivo, comprueba que aparezcan las diez publicaciones de cada tipo cuando estén disponibles. Abre una noticia, una revista y un video para verificar sus enlaces. En Videos, prueba también tocar la miniatura.

<!-- Para mostrar evidencia en GitHub, agrega las capturas de la versión final
     al repositorio y coloca aquí los enlaces Markdown a Noticias, Revistas y Videos. -->

## Fuentes de contenido

- [Noticias de la UTEQ](https://www.uteq.edu.ec/es/comunicacion)
- [Revistas mensuales y resúmenes semanales de la UTEQ](https://www.uteq.edu.ec/es/comunicacion/informativos)
- [Canal oficial de la UTEQ en YouTube](https://www.youtube.com/@UTEQCHANNEL)

## Autor

**Jorge Enrique Plaza Pisanan**  
Telemática, Universidad Técnica Estatal de Quevedo  
Sistemas Móviles y Ubicuos

Trabajo académico de adaptación y validación a partir de un proyecto Android compartido.
