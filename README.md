```
# loginfirebase290826

Aplicación móvil en Android desarrollada en Kotlin que implementa un flujo completo de autenticación de usuarios utilizando Firebase Authentication.

## Descripción

Este proyecto sirve como una plantilla o módulo base para la gestión de usuarios en aplicaciones Android. Integra servicios de Firebase para permitir a los usuarios registrarse, iniciar sesión y recuperar acceso mediante correo electrónico y contraseña, garantizando una arquitectura moderna con Jetpack y Kotlin.

## Características Principales

- **Registro de usuarios:** Creación de cuenta con correo electrónico y contraseña mediante Firebase Auth.
- **Inicio de sesión (Login):** Validaciones de entrada y autenticación contra la nube.
- **Cierre de sesión:** Gestión segura del estado de la sesión.
- **Interfaz moderna:** Diseño adaptativo estructurado con Layouts en XML / Material Design.

## Tecnologías Utilizadas

- **Lenguaje:** Kotlin
- **Plataforma:** Android SDK
- **Backend como servicio (BaaS):** Firebase Authentication
- **Herramienta de construcción:** Gradle

## Requisitos Previos

- Android Studio Hedgehog o superior.
- JDK 17 o superior.
- Una cuenta activa en [Firebase Console](https://console.firebase.google.com/).

## Configuración del Proyecto

1. **Clonar el repositorio:**
   git clone [https://github.com/AlexanderSiguenza/loginfirebase290826.git](https://github.com/AlexanderSiguenza/loginfirebase290826.git)
   cd loginfirebase290826

2. **Configurar Firebase:**
   - Ve a [Firebase Console](https://console.firebase.google.com/) y crea un nuevo proyecto.
   - Habilita el método de autenticación por **Correo electrónico/Contraseña** en la sección *Authentication -> Sign-in method*.
   - Registra una nueva aplicación Android utilizando el nombre de paquete de tu proyecto (ejemplo: `com.example.loginfirebase290826`).
   - Descarga el archivo `google-services.json` proporcionado por Firebase.
   - Coloca el archivo `google-services.json` dentro de la carpeta `app/` de tu proyecto Android.

3. **Sincronizar y Ejecutar:**
   - Abre el proyecto en Android Studio.
   - Realiza una sincronización de Gradle (*Sync Project with Gradle Files*).
   - Ejecuta la aplicación en un emulador o dispositivo físico.

## Estructura del Proyecto

- `app/src/main/java/`: Contiene el código fuente en Kotlin (Activities, Helpers y gestión de Firebase).
- `app/src/main/res/`: Contiene los diseños XML, cadenas de texto y recursos gráficos.
- `build.gradle.kts` / `build.gradle`: Archivos de configuración de dependencias y plugins del proyecto.

## Licencia

Este repositorio está disponible para uso académico y de desarrollo personal.

```
