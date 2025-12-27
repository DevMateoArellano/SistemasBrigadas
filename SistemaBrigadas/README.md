# Sistema de Brigadas Médicas Comunitarias

Aplicación de escritorio Java Swing para gestionar usuarios, comunidades, personas, familias, profesionales, visitas y registros médicos.

## Requisitos
- Java JDK 8 o superior
- MongoDB Community Server (localhost:27017)
- NetBeans 8.2+ (opcional) o terminal

## Estructura (resumen)
```
src/
├─ modelo/        # Entidades, DAOs, conexión a MongoDB
├─ vista/         # Formularios Swing (Frm*)
├─ controlador/   # Controladores por módulo
└─ utilidades/    # Utilidades (UITheme, seguridad, etc.)
```

## Ejecutar (rápido)
1) Asegúrate de que MongoDB esté corriendo en `localhost:27017`.
2) Compila y ejecuta:

Desde NetBeans: Limpiar y compilar, luego Ejecutar.

Desde terminal Windows (PowerShell):
```
javac -cp "lib/*;src" -d bin src/*.java
javac -cp "lib/*;src" -d bin src/vista/*.java
java -cp "lib/*;bin" SistemaBrigadas
```

Al primer arranque, el sistema crea automáticamente el usuario administrador:
- Usuario: `admin`
- Contraseña: `Admin123!`

## UI y estilos
Se aplica un tema consistente mediante `utilidades/UIThemeManager.java` para `JButton`, `JTable` (encabezados y filas alternadas), `JLabel` y campos de entrada.

## Módulos principales
- Personas, Comunidades, Familias, Profesionales, Visitas, Registros Médicos, Usuarios y Roles.

## Base de datos (MongoDB)
Guía completa en `docs/MONGODB.md`:
- Conexión y parámetros (host, puerto, base `brigadas`)
- Paso a paso para instalar, iniciar, crear base y colecciones
- Inicialización automática de usuario admin

## Configuración
Para cambiar host/puerto/nombre de BD, editar:
```
src/modelo/Conexion.java
```

## Soporte
Si algo no arranca:
- Verifica que MongoDB esté activo (`mongosh`).
- Revisa la consola: el sistema imprime logs de conexión e inicialización.
