# MongoDB - Configuración y Guía de Datos

Esta guía explica cómo preparar MongoDB para el Sistema de Brigadas, incluyendo instalación, arranque, creación de base y colecciones, y cómo se conecta la aplicación.

## 1) Requisitos e instalación
- Instala MongoDB Community Server desde `https://www.mongodb.com/try/download/community`.
- Asegúrate de tener `mongod` (servidor) y `mongosh` (shell) disponibles en PATH.

## 2) Arrancar MongoDB
- Windows (Servicio): inicia el servicio "MongoDB" desde Servicios.
- Terminal (manual):
```
mongod --dbpath C:\\data\\db
```
Por defecto escucha en `localhost:27017`.

## 3) Parámetros de conexión usados por la app
Archivo: `src/modelo/Conexion.java`:
```java
mongo = new MongoClient("localhost", 27017);
baseDatos = mongo.getDB("brigadas");
```
- Host: `localhost`
- Puerto: `27017`
- Base de datos: `brigadas`

Para cambiar estos valores, edita `Conexion.java` y recompila.

## 4) Crear base de datos y colecciones (paso a paso)
La app crea documentos automáticamente al usar los módulos, pero puedes crear la estructura manualmente con `mongosh`.

1. Abre `mongosh` y selecciona la base:
```
mongosh
use brigadas
```

2. Crea colecciones principales (si deseas crearlas manualmente):
```
db.createCollection("usuarios")
db.createCollection("comunidades")
db.createCollection("personas")
db.createCollection("familias")
db.createCollection("profesionales")
db.createCollection("visitas")
db.createCollection("registrosMedicos")
db.createCollection("roles")
```

3. Índices recomendados (opcionales pero útiles):
```
// usuarios: usuario único
db.usuarios.createIndex({ usuario: 1 }, { unique: true })

// comunidades: id único
db.comunidades.createIndex({ id: 1 }, { unique: true })

// personas: cédula
db.personas.createIndex({ cedula: 1 }, { unique: true })

// familias: código
db.familias.createIndex({ codigo: 1 }, { unique: true })

// profesionales: cédula
db.profesionales.createIndex({ cedula: 1 }, { unique: true })

// visitas: código
db.visitas.createIndex({ codigo: 1 }, { unique: true })

// registros médicos: código
db.registrosMedicos.createIndex({ codigo: 1 }, { unique: true })

// roles: id o código
db.roles.createIndex({ id: 1 }, { unique: true })
```

## 5) Campos utilizados por colección (referencia)
Los DAOs de la app escriben/leen estos campos:

- `usuarios` (ver `src/modelo/UsuarioDAO.java`)
  - usuario, contrasena, nombre, perfil, correo, salt, activo, fechaCreacion

- `comunidades` (ver `src/modelo/ComunidadDAO.java`)
  - id, nombre, direccion, tipoComunidad, poblacionAproximada, telefono, estado

- `personas` (ver `src/modelo/PersonaDAO.java`)
  - cedula, nombres, apellidos, telefono, direccion, comunidad, genero, estado, observaciones (según implementación)

- `familias` (ver `src/modelo/FamiliaDAO.java`)
  - codigo, apellido, direccion, telefono, comunidad, tipoVivienda, estado, observaciones

- `profesionales` (ver `src/modelo/ProfesionalDAO.java`)
  - cedula, nombres, apellidos, telefono, email, tipo, especialidad, estado, observaciones

- `visitas` (ver `src/modelo/VisitaDAO.java`)
  - codigo, fecha, tipoVisita, estado, observaciones (campos adicionales según vista)

- `registrosMedicos` (ver `src/modelo/RegistroMedicoDAO.java`)
  - codigo, fecha, paciente, diagnostico, tratamiento, estado, observaciones

- `roles` (ver `src/modelo/RolDAO.java`)
  - id, codigo, nombre, descripcion, permisos, estado

Nota: Algunos modelos pueden omitir campos si no están presentes en el formulario actual. La aplicación maneja estos casos.

## 6) Inicialización automática
Al primer arranque, el sistema crea un usuario administrador:
- Usuario: `admin`
- Contraseña: `Admin123!`
- Perfil: `Administrador`

Si deseas crear usuarios manualmente:
```
use brigadas
db.usuarios.insertOne({
  usuario: "admin",
  contrasena: "<hash>",
  nombre: "Administrador",
  perfil: "Administrador",
  correo: "admin@example.com",
  salt: "<salt>",
  activo: true,
  fechaCreacion: new Date()
})
```
(La app ya gestiona hashing y salt automáticamente en tiempo de ejecución.)

## 7) Troubleshooting
- Si la app muestra tiempo de espera de conexión, verifica que `mongod` esté activo en `localhost:27017`.
- Si hay duplicados, revisa índices únicos indicados arriba.
- Para limpiar datos de prueba:
```
use brigadas
db.usuarios.deleteMany({})
// Repite para otras colecciones según necesidad
```

## 8) Cambios de entorno
Para apuntar a otro host/puerto/base, actualiza `src/modelo/Conexion.java` y recompila. También puedes crear un adapter usando `src/modelo/adapter/MongoDBAdapter.java` si necesitas múltiples bases/colecciones dinámicas.
