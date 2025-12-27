# 🗄️ INICIALIZACIÓN MANUAL DE BASE DE DATOS MONGODB

## **PROBLEMA IDENTIFICADO:**
- MongoDB está corriendo ✅
- Conexión exitosa ✅
- **PERO** no se crean las colecciones automáticamente ❌

## **SOLUCIÓN: INICIALIZACIÓN MANUAL**

### **PASO 1: CONECTAR A MONGODB**
```bash
# Abrir terminal y ejecutar
mongosh
# o
mongo
```

### **PASO 2: CREAR BASE DE DATOS**
```javascript
// En MongoDB shell
use brigadas
```

### **PASO 3: CREAR COLECCIONES**
```javascript
// Crear todas las colecciones necesarias
db.createCollection("usuarios")
db.createCollection("comunidades")
db.createCollection("personas")
db.createCollection("familias")
db.createCollection("profesionales")
db.createCollection("visitas")
db.createCollection("registrosMedicos")
```

### **PASO 4: CREAR USUARIO ADMINISTRADOR**
```javascript
// Insertar usuario administrador por defecto
db.usuarios.insertOne({
    "usuario": "admin",
    "contrasena": "admin123",
    "nombre": "Administrador del Sistema",
    "perfil": "Administrador",
    "correo": "admin@brigadas.com",
    "fechaCreacion": new Date(),
    "activo": true
})
```

### **PASO 5: VERIFICAR CREACIÓN**
```javascript
// Verificar que se crearon las colecciones
show collections

// Verificar que se creó el usuario administrador
db.usuarios.find()

// Ver estadísticas de cada colección
db.usuarios.count()
db.comunidades.count()
db.personas.count()
db.familias.count()
db.profesionales.count()
db.visitas.count()
db.registrosMedicos.count()
```

## **ALTERNATIVA: SCRIPT AUTOMÁTICO**

### **OPCIÓN 1: EJECUTAR DESDE JAVA**
```java
// Agregar al main del sistema
InicializadorBD.inicializarBaseDatos();
```

### **OPCIÓN 2: SCRIPT DE INICIALIZACIÓN**
```bash
# Crear archivo init-db.js
echo '
use brigadas
db.createCollection("usuarios")
db.createCollection("comunidades")
db.createCollection("personas")
db.createCollection("familias")
db.createCollection("profesionales")
db.createCollection("visitas")
db.createCollection("registrosMedicos")

db.usuarios.insertOne({
    "usuario": "admin",
    "contrasena": "admin123",
    "nombre": "Administrador del Sistema",
    "perfil": "Administrador",
    "correo": "admin@brigadas.com",
    "fechaCreacion": new Date(),
    "activo": true
})
' > init-db.js

# Ejecutar script
mongosh < init-db.js
```

## **VERIFICACIÓN EN COMPASS:**

### **1. Conectar a MongoDB:**
- **Host**: `localhost`
- **Port**: `27017`
- **Database**: `brigadas`

### **2. Verificar Colecciones:**
- Deberías ver 7 colecciones creadas
- La colección `usuarios` debe tener 1 documento

### **3. Verificar Usuario Admin:**
- Buscar en colección `usuarios`
- Debería existir usuario `admin` con perfil `Administrador`

## **CREDENCIALES POR DEFECTO:**

- **Usuario**: `admin`
- **Contraseña**: `admin123`
- **Perfil**: `Administrador`

## **SOLUCIÓN DE PROBLEMAS:**

### **Si no se crean las colecciones:**
1. Verificar permisos de MongoDB
2. Verificar que el usuario tenga permisos de escritura
3. Ejecutar comandos uno por uno

### **Si no se crea el usuario admin:**
1. Verificar que la colección `usuarios` existe
2. Verificar que no hay errores de sintaxis
3. Ejecutar el comando insertOne manualmente

## **PRÓXIMOS PASOS:**

1. **Ejecutar la inicialización manual**
2. **Verificar en Compass que se crearon las colecciones**
3. **Probar login con admin/admin123**
4. **Verificar que se abre el menú principal**

Una vez que la base de datos esté inicializada, el sistema funcionará completamente con:
- ✅ **Sistema de registro** implementado
- ✅ **Gestión de roles** implementada
- ✅ **Menú principal** con permisos
- ✅ **Usuario administrador** por defecto
