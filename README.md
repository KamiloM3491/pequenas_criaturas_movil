# Pequeñas Criaturas - Aplicación móvil Android

## Descripción general

**Pequeñas Criaturas** es una aplicación móvil desarrollada como parte del proyecto académico Pequeñas Criaturas, orientado a la comercialización de productos tejidos a mano, especialmente amigurumis y otras creaciones artesanales.

Esta aplicación corresponde a una primera implementación móvil que permite visualizar una interfaz de inicio de sesión y acceder a una pantalla de bienvenida mediante la validación local de credenciales de prueba.

El desarrollo se realizó en Android Studio utilizando Kotlin. La aplicación incorpora validaciones para los campos del formulario, comprobación del formato del correo electrónico y verificación de las credenciales ingresadas.

El inicio de sesión implementado es una simulación local. Actualmente, la aplicación no consume servicios API ni establece conexión con una base de datos.

## Tecnologías utilizadas

- **Kotlin:** lenguaje de programación utilizado para desarrollar la lógica de la aplicación.
- **Android Studio:** entorno de desarrollo integrado para la construcción y ejecución de la aplicación móvil.
- **Android SDK:** herramientas y componentes necesarios para desarrollar y ejecutar aplicaciones Android.
- **XML:** lenguaje utilizado para definir las interfaces y los elementos visuales de la aplicación.
- **Git:** sistema de control de versiones.
- **GitHub:** plataforma de alojamiento del repositorio del proyecto.

## Estructura del proyecto

El proyecto está organizado mediante la estructura estándar de una aplicación Android desarrollada en Android Studio.

```text
PequenasCriaturasMovil/
│
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/
│   │       │   └── com/example/pequenascriaturasmovil/
│   │       │       └── MainActivity.kt
│   │       │
│   │       ├── res/
│   │       │   └── layout/
│   │       │       ├── activity_main.xml
│   │       │       ├── content_main.xml
│   │       │       ├── fragment_first.xml
│   │       │       └── fragment_second.xml
│   │       │
│   │       └── AndroidManifest.xml
│   │
│   └── build.gradle.kts
│
├── gradle/
├── build.gradle.kts
├── settings.gradle.kts
├── gradlew
├── gradlew.bat
└── README.md
```

### Organización de los componentes

- **app/src/main/java/:** contiene las clases Kotlin encargadas de implementar la lógica de la aplicación.
- **MainActivity.kt:** contiene el comportamiento principal de la aplicación, las validaciones del formulario, la comprobación de credenciales y la navegación entre las pantallas de inicio de sesión y bienvenida.
- **app/src/main/res/layout/:** contiene los archivos XML utilizados para definir las interfaces de usuario.
- **activity_main.xml:** contiene la estructura visual de las pantallas de inicio de sesión y bienvenida.
- **AndroidManifest.xml:** contiene la configuración principal de la aplicación Android.
- **build.gradle.kts:** contiene la configuración de compilación del módulo y del proyecto.
- **gradle/:** contiene los archivos y recursos relacionados con Gradle, utilizado para la construcción del proyecto.

## Requisitos previos

Para abrir y ejecutar el proyecto se requiere:

- Android Studio.
- Android SDK compatible con la configuración del proyecto.
- JDK compatible con la versión de Gradle utilizada.
- Emulador Android configurado o dispositivo físico con depuración USB habilitada.

## Instalación y configuración

### 1. Clonar el repositorio

Clonar el repositorio desde una terminal:

```bash
git clone https://github.com/KamiloM3491/pequenas_criaturas_movil.git
```

### 2. Abrir el proyecto

Iniciar Android Studio y seleccionar la opción **Open**.

Buscar la carpeta `PequenasCriaturasMovil` descargada y abrirla.

### 3. Sincronizar el proyecto

Esperar a que Android Studio realice la sincronización de Gradle y descargue los componentes necesarios para compilar la aplicación.

### 4. Configurar el emulador

Desde Android Studio, abrir el administrador de dispositivos virtuales y seleccionar un emulador Android disponible.

También es posible utilizar un dispositivo físico compatible.

## Ejecución de la aplicación

Una vez abierto y sincronizado el proyecto:

1. Seleccionar el dispositivo virtual o físico.
2. Ejecutar la aplicación mediante el botón **Run** de Android Studio.
3. Esperar a que se instale y se inicie la aplicación.

## Funcionalidades implementadas

### Inicio de sesión

- Formulario para ingresar correo electrónico y contraseña.
- Validación de campos obligatorios.
- Comprobación del formato del correo electrónico.
- Verificación de las credenciales de prueba.
- Visualización de mensajes cuando los datos ingresados son incorrectos.
- Acceso a la pantalla de bienvenida cuando las credenciales son válidas.

### Pantalla de bienvenida

- Visualización de un mensaje de bienvenida.
- Presentación del correo electrónico utilizado para ingresar.
- Botón para cerrar sesión y regresar al formulario de inicio.

### Validaciones

- Identificación de campos vacíos.
- Validación del formato del correo electrónico.
- Comprobación de las credenciales ingresadas.
- Visualización de mensajes informativos y de error.

## Credenciales de prueba

La aplicación utiliza credenciales definidas localmente en el código para simular el proceso de autenticación.

| Campo | Valor |
|---|---|
| Correo electrónico | usuario@pequenascriaturas.com |
| Contraseña | 123456 |

Estas credenciales son únicamente para realizar las pruebas de funcionamiento. No corresponden a usuarios registrados en una base de datos.

## Requerimiento atendido

La aplicación implementa un módulo móvil de inicio de sesión con validación de datos y acceso a una pantalla de bienvenida.

La funcionalidad permite comprobar el comportamiento del formulario, validar la información ingresada y mostrar respuestas según el resultado de la verificación de las credenciales.

La autenticación se realiza mediante una simulación local. En esta versión no se implementó el consumo de un endpoint ni la comunicación con servicios externos o bases de datos.

## Pruebas realizadas

Se realizaron pruebas de funcionamiento en el emulador Android configurado desde Android Studio.

| Prueba | Resultado esperado |
|---|---|
| Ingresar con los campos vacíos | Mostrar mensaje de validación. |
| Ingresar un correo con formato incorrecto | Mostrar mensaje de validación. |
| Ingresar credenciales incorrectas | Mostrar mensaje de error. |
| Ingresar credenciales correctas | Acceder a la pantalla de bienvenida. |
| Seleccionar cerrar sesión | Regresar al formulario de inicio de sesión. |

Las pruebas permitieron comprobar el funcionamiento de las validaciones, el ingreso a la pantalla de bienvenida y el cierre de sesión.

## Generación del APK

El archivo APK se genera desde Android Studio mediante las siguientes opciones:

1. Abrir el menú **Build**.
2. Seleccionar **Build Bundle(s) / APK(s)**.
3. Seleccionar **Build APK(s)**.
4. Esperar a que finalice el proceso de compilación.

El archivo generado se encuentra normalmente en:

```text
app/build/outputs/apk/debug/app-debug.apk
```

Este archivo permite instalar y probar la aplicación en un dispositivo Android compatible.

## Estado actual del proyecto

La aplicación móvil cuenta con una implementación funcional del módulo de inicio de sesión y la pantalla de bienvenida.

Se completaron las validaciones del formulario, la comprobación local de credenciales y el proceso de cierre de sesión.

El proyecto constituye una primera versión de la aplicación móvil. La autenticación se encuentra simulada localmente y no está integrada con la aplicación web ni con una API o base de datos.

## Control de versiones

El proyecto utiliza Git para el control de versiones y GitHub como plataforma de alojamiento del código fuente.

Repositorio:

https://github.com/KamiloM3491/pequenas_criaturas_movil.git

## Licencia

Actualmente, el proyecto no cuenta con una licencia de distribución definida.