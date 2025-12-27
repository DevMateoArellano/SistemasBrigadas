# INSTRUCCIONES PARA USAR EL SISTEMA DE BRIGADAS MÉDICAS

## 🚀 **INICIO DEL SISTEMA**

### Primera Ejecución
1. **Ejecutar el sistema**: `java -cp "build/classes" SistemaBrigadas`
2. **El sistema automáticamente**:
   - Se conectará a MongoDB
   - Creará las colecciones necesarias
   - Creará un usuario administrador por defecto
   - Creará comunidades de ejemplo

### Usuario Administrador por Defecto
- **Usuario**: `admin`
- **Contraseña**: `Admin123!`
- **Perfil**: `Administrador`

## 🔐 **ACCESO AL SISTEMA**

### Login
1. Ingresa con el usuario administrador: `admin` / `Admin123!`
2. El sistema te redirigirá al menú principal

### Registro de Nuevos Usuarios
1. En la pantalla de login, haz click en **"Registrarse"**
2. **IMPORTANTE**: Los usuarios NO pueden elegir su rol durante el registro
3. Solo los administradores pueden cambiar roles después del registro

## 👥 **PERFILES DE USUARIO**

### Administrador
- ✅ **Acceso completo** a todos los módulos
- ✅ **Gestionar usuarios** (cambiar roles, activar/desactivar)
- ✅ **Crear/editar/eliminar** cualquier entidad
- ✅ **Generar reportes** completos

### Doctor
- ✅ **Registros médicos** (crear, editar, consultar)
- ✅ **Reportes médicos** específicos
- ❌ **NO** puede gestionar usuarios
- ❌ **NO** puede gestionar comunidades/personas/familias

### Brigadista
- ✅ **Comunidades** (crear, editar, consultar)
- ✅ **Personas** (registrar, actualizar)
- ✅ **Familias** (gestionar)
- ✅ **Visitas** (programar, registrar)
- ❌ **NO** puede gestionar usuarios
- ❌ **NO** puede gestionar profesionales

## 📋 **MÓDULOS PRINCIPALES**

### 1. Gestión de Usuarios (Solo Administrador)
- Ver todos los usuarios del sistema
- Cambiar roles de usuario
- Activar/desactivar cuentas
- **Ubicación**: Menú → Usuarios → Gestionar Usuarios

### 2. Gestión de Comunidades
- Crear nuevas comunidades
- Editar información existente
- Consultar comunidades por ubicación/tipo
- **Ubicación**: Menú → Comunidades → Gestionar Comunidades

### 3. Gestión de Personas
- Registrar personas en el sistema
- Actualizar información personal
- Buscar por cédula o nombre
- **Ubicación**: Menú → Personas → Gestionar Personas

### 4. Gestión de Familias
- Crear registros familiares
- Asociar personas a familias
- Gestionar información socioeconómica
- **Ubicación**: Menú → Familias → Gestionar Familias

### 5. Gestión de Profesionales
- Registrar médicos, enfermeros, etc.
- Asignar especialidades
- Gestionar disponibilidad
- **Ubicación**: Menú → Profesionales → Gestionar Profesionales

### 6. Gestión de Visitas
- Programar visitas a comunidades
- Registrar resultados de visitas
- Asignar profesionales
- **Ubicación**: Menú → Visitas → Gestionar Visitas

### 7. Registros Médicos
- Crear historias clínicas
- Registrar diagnósticos
- Consultar historial médico
- **Ubicación**: Menú → Registros Médicos → Gestionar Registros

### 8. Reportes
- Generar reportes de visitas
- Reportes de comunidades
- Reportes médicos
- Reporte general del sistema
- **Ubicación**: Menú → Reportes → Generar Reportes

## 🔧 **FUNCIONALIDADES ESPECIALES**

### Validación en Tiempo Real
- Los formularios validan datos mientras escribes
- Mensajes de error aparecen inmediatamente
- Botones se habilitan/deshabilitan según validación

### Notificaciones
- **Toast messages** para operaciones exitosas
- **Alertas de error** para problemas
- **Confirmaciones** para acciones importantes

### Seguridad
- Contraseñas encriptadas con SHA-256
- Input sanitizado para prevenir inyecciones
- Logs de auditoría para todas las operaciones
- Sesiones seguras

## 📊 **GENERACIÓN DE REPORTES**

### Tipos de Reporte
1. **Reporte de Visitas**: Resumen de visitas por período
2. **Reporte de Comunidades**: Estadísticas de comunidades
3. **Reporte de Registros Médicos**: Historial médico
4. **Reporte General**: Vista completa del sistema

### Ubicación de Reportes
- Los reportes se guardan en la carpeta `reportes/`
- Formato: `Tipo_Reporte_timestamp.txt`
- Ejemplo: `Reporte_de_Visitas_1703123456789.txt`

## 🚨 **SOLUCIÓN DE PROBLEMAS**

### Error de Conexión a MongoDB
1. Verifica que MongoDB esté ejecutándose en `localhost:27017`
2. Asegúrate de que el JAR de MongoDB esté en las librerías del proyecto
3. Reinicia NetBeans si es necesario

### Usuario Bloqueado
1. Contacta al administrador del sistema
2. Solo los administradores pueden activar/desactivar cuentas

### Error de Validación
1. Revisa que todos los campos obligatorios estén completos
2. Verifica el formato de correo electrónico
3. Asegúrate de que la contraseña cumpla los requisitos de seguridad

## 📝 **NOTAS IMPORTANTES**

- **NO** compartas las credenciales del administrador
- **Siempre** cierra sesión al terminar de usar el sistema
- Los **logs de auditoría** registran todas las acciones importantes
- El sistema **valida automáticamente** todos los datos ingresados
- **Respeta los permisos** de tu perfil de usuario

## 🆘 **SOPORTE**

Si encuentras problemas:
1. Revisa la consola del sistema para mensajes de error
2. Verifica los logs en `logs/auditoria_sistema.log`
3. Contacta al administrador del sistema
4. Revisa que MongoDB esté funcionando correctamente
