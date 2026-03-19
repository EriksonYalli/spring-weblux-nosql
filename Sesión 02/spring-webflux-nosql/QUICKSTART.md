# Configuración Rápida - Quick Start

## 🚀 Inicio Rápido en 5 minutos

### Requisitos previos
- Java 17 o superior
- Maven 3.6+
- Git
- MongoDB Atlas configurado (ver [MONGODB_SETUP.md](MONGODB_SETUP.md))

### 1. Clonar y configurar

```bash
# Clonar repositorio
git clone https://github.com/EriksonYalli/spring-webflux-nosql.git
cd spring-webflux-nosql
git checkout develop

# Actualizar application.yml con tu URI de MongoDB
nano src/main/resources/application.yml
# Modificar: mongodb+srv://usuario:contraseña@cluster.mongodb.net/00_erikson_yallico
```

### 2. Compilar y ejecutar

```bash
# Limpiar compilaciones anteriores
mvn clean

# Descargar dependencias e instalar
mvn install

# Ejecutar la aplicación
mvn spring-boot:run
```

### 3. Acceder a la API

- **API Base**: `http://localhost:8080/api/products`
- **Swagger UI**: `http://localhost:8080/swagger-ui.html`
- **Health Check**: `http://localhost:8080/api/products/health`

### 4. Probar un endpoint

```bash
# Obtener todos los productos
curl http://localhost:8080/api/products

# Crear un producto
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Test Product",
    "description": "This is a test product for the API",
    "price": 99.99,
    "stock": 100,
    "category": "Testing",
    "sku": "TEST-001",
    "imageUrl": "https://example.com/test.jpg",
    "status": "ACTIVE"
  }'
```

## 🧪 Usar Postman

1. Abre Postman
2. Importa `POSTMAN_COLLECTION.json` desde el repositorio
3. Cambia la variable `base_url` a `http://localhost:8080`
4. Ejecuta cualquier request de la colección

## 📚 Documentación

- [README.md](README.md) - Documentación completa
- [MONGODB_SETUP.md](MONGODB_SETUP.md) - Guía de configuración de MongoDB Atlas
- [POSTMAN_COLLECTION.json](POSTMAN_COLLECTION.json) - Colección para Postman

## 🔧 Solución de Problemas

### Puerto 8080 ya en uso
```bash
# Cambiar puerto en application.yml
server:
  port: 8081
```

### Maven no encontrado
```bash
# Usar Maven wrapper si está disponible
./mvnw clean install
```

### Errores de conexión a MongoDB
- Verifica que MongoDB Atlas está configurado
- Comprueba tu IP en el whitelist de MongoDB
- Verifica credenciales en application.yml

## 📦 Estructura de carpetas claveDe cualquier inquietud, contacta al autor o consulta la documentación oficial.

```
spring-webflux-nosql/
├── src/main/java/com/erikson/product/ → Código fuente
├── src/main/resources/application.yml → Configuración
├── pom.xml → Dependencias Maven
├── README.md → Documentación completa
└── POSTMAN_COLLECTION.json → Requests de testing
```

## 🎯 Próximos pasos

1. Crea varios productos con el endpoint POST
2. Prueba las búsquedas (búsqueda por nombre, categoría, etc.)
3. Actualiza y elimina productos
4. Revisa los logs en la consola para entender el flujo reactivo

¡Listo! Tienes tu API completamente operacional. 🎉
