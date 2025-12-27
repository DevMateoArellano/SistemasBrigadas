# AGREGAR DEPENDENCIAS MONGODB AL PROYECTO NETBEANS

## Problema Actual
El proyecto tiene errores de compilación porque faltan las dependencias de MongoDB:
- `com.mongodb.BasicDBObject`
- `com.mongodb.DBCollection`
- `com.mongodb.DBObject`
- `com.mongodb.DBCursor`
- `com.mongodb.MongoClient`
- `com.mongodb.DB`

## Solución: Agregar MongoDB Java Driver

### Paso 1: Descargar MongoDB Java Driver
1. Ve a: https://mvnrepository.com/artifact/org.mongodb/mongo-java-driver
2. Descarga la versión **3.12.14** (compatible con Java 8+)
3. El archivo será: `mongo-java-driver-3.12.14.jar`

### Paso 2: Agregar JAR al Proyecto NetBeans
1. Abre NetBeans
2. Abre el proyecto `SistemaBrigadas`
3. Click derecho en el proyecto → **Properties**
4. Ve a **Libraries** → **Compile** tab
5. Click en **Add JAR/Folder**
6. Navega y selecciona el archivo `mongo-java-driver-3.12.14.jar`
7. Click en **Open**
8. Click en **OK**

### Paso 3: Verificar
1. En NetBeans, expande el proyecto
2. Ve a **Libraries** → **mongo-java-driver-3.12.14.jar**
3. Deberías ver el JAR listado

### Paso 4: Compilar
1. Click derecho en el proyecto → **Clean and Build**
2. O usa el comando: `ant -f D:\Proyectos\SistemaBrigadas -Dnb.internal.action.name=rebuild clean jar`

## Estructura de Archivos del Proyecto
```
SistemaBrigadas/
├── nbproject/
│   └── project.properties (aquí se guarda la configuración de librerías)
├── src/
│   ├── modelo/
│   │   ├── Conexion.java (usa MongoDB)
│   │   ├── UsuarioDAO.java (usa MongoDB)
│   │   ├── FamiliaDAO.java (usa MongoDB)
│   │   ├── PersonaDAO.java (usa MongoDB)
│   │   ├── ProfesionalDAO.java (usa MongoDB)
│   │   ├── ComunidadDAO.java (usa MongoDB)
│   │   ├── VisitaDAO.java (usa MongoDB)
│   │   └── RegistroMedicoDAO.java (usa MongoDB)
│   └── ...
└── ...
```

## Notas Importantes
- **NO** uses versiones más nuevas del driver (4.x) ya que tienen una API completamente diferente
- La versión 3.12.14 es la última versión estable de la serie 3.x
- Después de agregar el JAR, todos los errores de `com.mongodb` deberían resolverse
- El proyecto podrá compilar y ejecutar correctamente

## Verificación de Conexión
Una vez agregado el JAR, el sistema debería poder:
1. Conectarse a MongoDB en localhost:27017
2. Crear/leer/actualizar/eliminar documentos en las colecciones
3. Ejecutar consultas y operaciones de base de datos

## Si Persisten Errores
1. Verifica que el JAR esté en la lista de librerías del proyecto
2. Limpia y recompila el proyecto
3. Reinicia NetBeans si es necesario
4. Verifica que MongoDB esté ejecutándose en localhost:27017
