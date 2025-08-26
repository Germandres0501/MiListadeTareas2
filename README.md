# 📱 Mi Lista de Tareas — Proyecto Android

Aplicación Android desarrollada en Kotlin que permite al usuario agregar tareas dinámicamente y visualizarlas en pantalla. No se requiere almacenamiento persistente. Este proyecto responde a los requerimientos del componente formativo **GFPI-F-135 V01**, aplicando buenas prácticas de desarrollo de software móvil.

---

## ✅ Puntos desarrollados según el componente formativo

### 🔹 Estudiar detenidamente los conceptos y características definidas en el componente formativo
Se aplicaron conceptos como arquitectura por capas, modularidad, control de versiones, diseño de interfaz gráfica, y codificación limpia.

### 🔹 Se deben conocer los requerimientos del sistema
- Android Studio instalado
- SDK Android API 34
- Kotlin como lenguaje principal
- Emulador o dispositivo físico con Android 7.0 o superior

### 🔹 Conocer el funcionamiento de Android Studio y su SDK
Se utilizó Android Studio para:
- Crear el proyecto
- Diseñar la interfaz con XML
- Codificar la lógica en Kotlin
- Ejecutar y depurar la app en emulador

### 🔹 Se debe conocer el diagrama de clases
La clase principal es `MainActivity`, que gestiona la interacción del usuario y la generación dinámica de tareas como objetos visuales (`TextView`).

### 🔹 Se debe conocer el diagrama de paquetes
El código está organizado en el paquete:


### 🔹 Se debe conocer el diagrama de componentes
- **EditText**: entrada de texto para escribir tareas
- **Button**: botón para agregar tareas
- **LinearLayout**: contenedor dinámico donde se muestran las tareas

### 🔹 Identificar las capas en donde se ubican los componentes
- **Capa de presentación**: `activity_main.xml`, componentes visuales
- **Capa de lógica**: `MainActivity.kt`, interacción y generación de vistas
- **Capa de recursos**: layouts XML, estilos, strings

### 🔹 Conocer la metodología de desarrollo de software
Se aplicó una metodología incremental y modular, desarrollando primero la interfaz, luego la lógica, y finalmente integrando los componentes.

### 🔹 Conocer el mapa de navegación de la aplicación
1. El usuario abre la aplicación
2. Escribe una tarea en el campo de texto
3. Presiona el botón “Agregar tarea”
4. La tarea aparece en pantalla justo debajo del botón, en forma de lista

### 🔹 Codificar cada módulo en el lenguaje seleccionado
Todo el código fue desarrollado en **Kotlin**, utilizando componentes nativos de Android.

### 🔹 Manejar un repositorio de control de versiones (GIT, SVN, Otros)
El proyecto fue versionado con **Git** y puede ser alojado en **GitHub** para control de cambios y colaboración.

### 🔹 Determinar si el caso las librerías necesarias para la capa de presentación
Se utilizaron:
- `androidx.appcompat`
- `androidx.constraintlayout`
- `com.google.android.material`

### 🔹 Determinar si es el caso los frameworks a utilizar
No se utilizaron frameworks externos. Todo se desarrolló con herramientas nativas de Android.

### 🔹 Se recomienda dividir el módulo a desarrollar en componentes que pueden ser reutilizados
La lógica de agregar tareas está encapsulada en `MainActivity` y puede adaptarse fácilmente a otras interfaces o proyectos.

### 🔹 Aplicar la codificación siguiendo las buenas prácticas de escritura de código
- Nombres descriptivos
- Separación de lógica y presentación
- Código legible y modular
- Uso de `apply` para simplificar creación de vistas

### 🔹 Se recomienda dividir el código fuente de cada componente que corresponde a un módulo en paquetes con nombres de fácil entendimiento
Todo el código está dentro de un paquete único y claro:


---

## 🛠️ Tecnologías utilizadas

- Android Studio
- Kotlin
- Android SDK API 34
- Git + GitHub
- AndroidX
- Material Components

---

## 📦 Estructura del proyecto
