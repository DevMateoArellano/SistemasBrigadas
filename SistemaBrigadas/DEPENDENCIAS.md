# CONFIGURACIÓN DE DEPENDENCIAS
## Sistema de Brigadas Médicas Comunitarias

## **DEPENDENCIAS REQUERIDAS**

### **1. MongoDB Java Driver**
- **Archivo**: `mongo-java-driver-3.12.14.jar`
- **Descarga**: https://mvnrepository.com/artifact/org.mongodb/mongo-java-driver
- **Versión**: 3.12.14 o compatible
- **Propósito**: Conexión y operaciones con MongoDB

### **2. iText PDF**
- **Archivo**: `itextpdf-5.5.13.4.jar`
- **Descarga**: https://mvnrepository.com/artifact/com.itextpdf/itextpdf
- **Versión**: 5.5.13.4 o compatible
- **Propósito**: Generación de reportes PDF

## **PASOS PARA AGREGAR DEPENDENCIAS EN NETBEANS**

### **Paso 1: Descargar Bibliotecas**
1. Descargar `mongo-java-driver-3.12.14.jar`
2. Descargar `itextpdf-5.5.13.4.jar`
3. Guardar en carpeta `lib/` del proyecto

### **Paso 2: Agregar al Proyecto**
1. **Click derecho en el proyecto** → **Properties**
2. **Libraries** → **Add JAR/Folder**
3. **Seleccionar** los archivos .jar descargados
4. **Click en Open**

### **Paso 3: Verificar**
1. **Clean and Build** el proyecto
2. Los errores de linter deberían desaparecer

## **ESTRUCTURA RECOMENDADA DEL PROYECTO**

```
SistemaBrigadas/
├── lib/
│   ├── mongo-java-driver-3.12.14.jar
│   └── itextpdf-5.5.13.4.jar
├── src/
├── build.xml
└── README.md
```

## **ALTERNATIVA: USAR MAVEN**

Si prefieres usar Maven, crear `pom.xml`:

```xml
<dependencies>
    <!-- MongoDB Driver -->
    <dependency>
        <groupId>org.mongodb</groupId>
        <artifactId>mongo-java-driver</artifactId>
        <version>3.12.14</version>
    </dependency>
    
    <!-- iText PDF -->
    <dependency>
        <groupId>com.itextpdf</groupId>
        <artifactId>itextpdf</artifactId>
        <version>5.5.13.4</version>
    </dependency>
</dependencies>
```

## **VERIFICACIÓN DE INSTALACIÓN**

### **Test MongoDB:**
```java
import com.mongodb.MongoClient;
import com.mongodb.DB;
import com.mongodb.DBCollection;

// Si no hay errores, MongoDB está bien configurado
```

### **Test iText:**
```java
import com.itextpdf.text.Document;
import com.itextpdf.text.pdf.PdfWriter;

// Si no hay errores, iText está bien configurado
```

## **SOLUCIÓN DE PROBLEMAS COMUNES**

### **Error: "Cannot resolve symbol"**
- Verificar que las bibliotecas estén en el classpath
- Clean and Build el proyecto

### **Error: "Class not found"**
- Verificar que las versiones sean compatibles
- Revisar que no haya conflictos de versiones

### **Error: "NoClassDefFoundError"**
- Verificar que las bibliotecas estén en la carpeta lib/
- Revisar la configuración del proyecto

## **CONTACTO**

Para problemas con dependencias, verificar:
1. Versiones de Java (JDK 8+)
2. Versiones de NetBeans (8.2+)
3. Compatibilidad de bibliotecas
