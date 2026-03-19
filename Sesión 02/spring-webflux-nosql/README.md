# Spring WebFlux + MongoDB Atlas - CRUD API Reactivo

Una API REST completamente reactiva desarrollada con **Spring WebFlux** y **MongoDB Atlas** para la gestión de productos.

## 📋 Requisitos del Proyecto

✅ **Framework**: Spring Boot 3.2.3  
✅ **Java**: 17+  
✅ **Base de Datos**: MongoDB Atlas (NoSQL)  
✅ **Paradigma**: Reactivo (Event-Driven)  
✅ **API Documentation**: Swagger/OpenAPI 3.0  

## 🔧 Dependencias Utilizadas

```xml
<!-- Spring Boot WebFlux (Core del proyecto)-->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-webflux</artifactId>
</dependency>

<!-- MongoDB Reactivo -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-mongodb-reactive</artifactId>
</dependency>

<!-- Reactor Testing -->
<dependency>
    <groupId>io.projectreactor</groupId>
    <artifactId>reactor-test</artifactId>
    <scope>test</scope>
</dependency>

<!-- Lombok (Reduce boilerplate) -->
<dependency>
    <groupId>org.projectlombok</groupId>
    <artifactId>lombok</artifactId>
    <optional>true</optional>
</dependency>

<!-- OpenAPI Swagger UI -->
<dependency>
    <groupId>org.springdoc</groupId>
    <artifactId>springdoc-openapi-starter-webflux-ui</artifactId>
    <version>2.8.15</version>
</dependency>
```

## 📊 Modelo de Datos - Product

El documento **Product** contiene mínimo **8 campos**:

| Campo | Tipo | Descripción | Validación |
|-------|------|-------------|-----------|
| `id` | String | ID único (MongoDB) | Generado automáticamente |
| `name` | String | Nombre del producto | 3-100 caracteres |
| `description` | String | Descripción detallada | 10-500 caracteres |
| `price` | BigDecimal | Precio del producto | Mínimo 0.01 |
| `stock` | Integer | Cantidad disponible | Mínimo 0 |
| `category` | String | Categoría del producto | Requerido |
| `sku` | String | SKU único | Alfanumérico con guiones |
| `imageUrl` | String | URL de la imagen | URL válida |
| `status` | Enum | Estado (ACTIVE/INACTIVE) | ACTIVE por defecto |
| `createdAt` | LocalDateTime | Fecha de creación | Automática |
| `updatedAt` | LocalDateTime | Fecha de actualización | Automática |

## 🚀 Instalación y Configuración

### 1. Clonar el repositorio

```bash
git clone https://github.com/EriksonYalli/spring-webflux-nosql.git
cd spring-webflux-nosql
git checkout develop
```

### 2. Configurar MongoDB Atlas

1. Accede a [MongoDB Atlas](https://www.mongodb.com/cloud/atlas)
2. Crea un cluster en la región deseada
3. Crea una base de datos llamada: **`00_erikson_yallico`**
4. Crea una collection llamada: **`product`**
5. Crea un usuario con permisos de lectura/escritura
6. Obtén la URI de conexión

### 3. Configurar la aplicación

Edita `src/main/resources/application.yml`:

```yaml
spring:
  data:
    mongodb:
      uri: mongodb+srv://usuario:contraseña@cluster.mongodb.net/00_erikson_yallico
```

Reemplaza:
- `usuario`: Tu usuario de MongoDB
- `contraseña`: Tu contraseña
- `cluster`: Tu nombre de cluster

### 4. Compilar y ejecutar

```bash
# Con Maven
mvn clean install
mvn spring-boot:run

# La aplicación estará disponible en http://localhost:8080
```

## 📚 Endpoints de la API

### Health Check
```http
GET /api/products/health
```

### CRUD Básico

#### Obtener todos los productos
```http
GET /api/products
```

#### Obtener producto por ID
```http
GET /api/products/{id}
```

#### Crear nuevo producto
```http
POST /api/products
Content-Type: application/json

{
  "name": "Laptop Dell XPS 13",
  "description": "Laptop ultraportátil de alta performance con procesador Intel i7",
  "price": 1299.99,
  "stock": 50,
  "category": "Electrónica",
  "sku": "DELL-XPS-13-2024",
  "imageUrl": "https://example.com/dell-xps.jpg",
  "status": "ACTIVE"
}
```

#### Actualizar producto
```http
PUT /api/products/{id}
Content-Type: application/json

{
  "name": "Laptop Dell XPS 13 Updated",
  "description": "Descripción actualizada",
  "price": 1399.99,
  "stock": 45,
  "category": "Electrónica",
  "sku": "DELL-XPS-13-2024",
  "imageUrl": "https://example.com/dell-xps.jpg",
  "status": "ACTIVE"
}
```

#### Eliminar producto
```http
DELETE /api/products/{id}
```

### Búsquedas y Filtros

#### Buscar por categoría
```http
GET /api/products/category/{categoryName}
```

#### Buscar por nombre
```http
GET /api/products/search?query=laptop
```

#### Filtrar por estado
```http
GET /api/products/status/ACTIVE
GET /api/products/status/INACTIVE
```

#### Obtener recuentos
```http
GET /api/products/count/total
GET /api/products/count/category/{categoryName}
```

#### Actualizar solo el stock
```http
PATCH /api/products/{id}/stock?newStock=30
```

## 📖 Documentación Swagger (OpenAPI)

Una vez que la aplicación esté en ejecución, accede a:

```
http://localhost:8080/swagger-ui.html
```

Podrás:
- Ver todas las operaciones disponibles
- Probar los endpoints directamente desde el navegador
- Ver esquemas y ejemplos de peticiones/respuestas

## 🧪 Testing

### Ejecutar pruebas unitarias

```bash
mvn test
```

### Usar Postman

1. Importa la colección Postman incluida en el proyecto
2. O crea requests manualmente siguiendo los endpoints documentados arriba
3. Los endpoints de búsqueda permiten filtrar de múltiples formas

### Ejemplos de Testing

#### Crear un producto
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{
    "name": "iPhone 15 Pro",
    "description": "Latest iPhone with advanced features and 5G support",
    "price": 999.99,
    "stock": 100,
    "category": "Smartphones",
    "sku": "IPHONE-15-PRO",
    "imageUrl": "https://example.com/iphone15.jpg",
    "status": "ACTIVE"
  }'
```

#### Buscar productos
```bash
curl http://localhost:8080/api/products/search?query=iPhone
```

#### Obtener total de productos
```bash
curl http://localhost:8080/api/products/count/total
```

## 🏗️ Estructura del Proyecto

```
spring-webflux-nosql/
├── src/
│   ├── main/
│   │   ├── java/com/erikson/product/
│   │   │   ├── ProductApplication.java (Main)
│   │   │   ├── model/
│   │   │   │   ├── Product.java (Entity)
│   │   │   │   └── ProductStatus.java (Enum)
│   │   │   ├── repository/
│   │   │   │   └── ProductRepository.java (Reactive)
│   │   │   ├── service/
│   │   │   │   ├── ProductService.java (Interface)
│   │   │   │   └── ProductServiceImpl.java
│   │   │   ├── controller/
│   │   │   │   └── ProductController.java (REST)
│   │   │   └── config/
│   │   │       └── MongoConfig.java
│   │   └── resources/
│   │       └── application.yml
│   └── test/
│       └── java/com/erikson/product/
│           └── service/ProductServiceImplTest.java
├── pom.xml
└── README.md
```

## 🔑 Características Principales

✅ **API Completamente Reactiva**
- Usa Project Reactor (Mono/Flux)
- Non-blocking I/O
- Manejo eficiente de concurrencia

✅ **MongoDB Atlas Integration**
- Operaciones CRUD completas
- Búsquedas avanzadas
- Índices y consultas customizadas

✅ **Documentación Automática**
- Swagger/OpenAPI 3.0
- Descripciones y ejemplos en endpoints
- UI interactivo para testing

✅ **Validación Robusta**
- Jakarta Validation
- Mensajes de error personalizados
- Validación en modelos

✅ **Logging y Monitoreo**
- Logs con SLF4J
- Trazas de operaciones
- Health checks

✅ **Tests Unitarios**
- Reactor Test
- Mockito
- StepVerifier para testing reactivo

## 📦 Versioning y Git

El proyecto está versionado en GitHub:

- **Repositorio**: https://github.com/EriksonYalli/spring-webflux-nosql
- **Rama principal**: `develop`
- **Estructura GitFlow**: main → develop

### Comandos GitHub

```bash
# Clonar y cambiar a rama develop
git clone https://github.com/EriksonYalli/spring-webflux-nosql.git
cd spring-webflux-nosql
git checkout develop

# Crear nuevas ramas para features
git checkout -b feature/nueva-funcionalidad

# Hacer commit y push
git add .
git commit -m "Descripción del cambio"
git push origin feature/nueva-funcionalidad
```

## 🛠️ Troubleshooting

### Error: "Unable to connect to MongoDB"
- Verifica que tu IP está en el whitelist de MongoDB Atlas
- Comprueba la URI de conexión
- Verifica usuario y contraseña

### Error de validación en creación de producto
- Asegúrate que todos los campos cumplen con las validaciones
- Usa los ejemplos proporcionados arriba

### Swagger no carga
- Verifica que la aplicación está en ejecución
- Accede a `http://localhost:8080/swagger-ui.html` (con `/` al final)
- Revisa los logs de la aplicación

## 📝 Licencia

Apache License 2.0

## 👤 Autor

**Erikson Yallico**  
GitHub: [@EriksonYalli](https://github.com/EriksonYalli)

---

¡Listo para deployar! 🚀
