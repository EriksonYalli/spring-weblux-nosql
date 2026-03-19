# ARQUITECTURA DEL PROYECTO - Spring WebFlux + MongoDB

## 🏗️ Patrones Arquitectónicos

Este proyecto utiliza una arquitectura en capas con principios reactivos:

```
┌─────────────────────────────────────────────────┐
│           CLIENT (Postman, Browser)             │
└────────────────────┬────────────────────────────┘
                     │
                     ▼
┌─────────────────────────────────────────────────┐
│     REST CONTROLLER (ProductController)         │
│  - Expone endpoints HTTP                        │
│  - Retorna Flux<T> / Mono<T> (Reactivos)       │
└────────────────────┬────────────────────────────┘
                     │
                     ▼
┌─────────────────────────────────────────────────┐
│   SERVICE LAYER (ProductServiceImpl)             │
│  - Lógica de negocio                           │
│  - Orquestación de operaciones                 │
│  - Transformaciones reactivas                  │
└────────────────────┬────────────────────────────┘
                     │
                     ▼
┌─────────────────────────────────────────────────┐
│ REPOSITORY LAYER (ProductRepository)            │
│  - Reactivo MongoDB Repository                 │
│  - Queries reactivas (Flux/Mono)               │
└────────────────────┬────────────────────────────┘
                     │
                     ▼
┌─────────────────────────────────────────────────┐
│     MONGODB ATLAS (Database)                    │
│  - Database: 00_erikson_yallico                │
│  - Collection: product                         │
└─────────────────────────────────────────────────┘
```

## 📊 Flujo Reactivo de Datos

### Ejemplo: Crear un producto

```
1. Cliente envía POST /api/products con JSON
        ↓
2. ProductController.createProduct() recibe el request
        ↓
3. Spring Boot convierte el JSON a objeto Product
        ↓
4. Se valida (Jakarta Validation)
        ↓
5. ProductService.createProduct() inicia un Mono
        ↓
6. Establece timestamps y genera ID
        ↓
7. productRepository.save(product) retorna Mono<Product>
        ↓
8. MongoDB persiste asincróamente el documento
        ↓
9. Se emite el Mono<Product> al cliente
        ↓
10. Respuesta HTTP 201 Created con el producto creado
```

## 🔄 Conceptos Clave del Paradigma Reactivo

### Mono vs Flux
- **Mono<T>**: Emite 0 o 1 elemento (una respuesta)
  - Ejemplo: `getProductById()` retorna `Mono<Product>`
  
- **Flux<T>**: Emite 0 o más elementos (búsquedas)
  - Ejemplo: `getAllProducts()` retorna `Flux<Product>`

### Non-Blocking I/O
- Las operaciones de BD NO bloquean el thread
- El thread puede servir otras peticiones mientras espera la BD
- Mayor escalabilidad con menos threads

### Backpressure
- La capa de consumidor controla la velocidad de datos
- Si el cliente es lento, el servidor adapta la velocidad
- Previene desbordamientos de memoria

## 📦 Componentes Principales

### 1. **ProductController**
```java
// Expone endpoints REST
// Utiliza Flux y Mono para respuestas reactivas
// Maneja errores con onErrorResume
```

**Endpoints principales:**
- `GET /api/products` → `Flux<Product>`
- `POST /api/products` → `Mono<Product>`
- `PUT /api/products/{id}` → `Mono<Product>`
- `DELETE /api/products/{id}` → `Mono<Void>`
- `GET /api/products/search?query=X` → `Flux<Product>`

### 2. **ProductService (Interface)**
Define operaciones de negocio:
- CRUD básico
- Búsquedas avanzadas
- Conteos
- Actualizaciones parciales

### 3. **ProductServiceImpl**
Implementación con lógica asincrónica:
- Transforma resultados del repositorio
- Maneja timestamps automáticos
- Proporciona logging detallado
- Trata errores reactivamente

### 4. **ProductRepository (ReactiveMongoRepository)**
Acceso a datos con MongoDB:
```java
// Spring Data automáticamente implementa métodos reactivos
Mono<Product> findBySku(String sku);
Flux<Product> findByCategory(String category);
Flux<Product> searchByName(String searchText);
// ...etc
```

### 5. **Product (Entity/Document)**
Modelo de datos con validaciones:
- 11 campos (cumple requisito de 8+)
- Validaciones Jakarta Validation
- Documentación Swagger
- Timestamps automáticos

## 🔒 Validaciones

El modelo `Product` implementa validaciones robustas:

```java
@NotBlank               // No puede ser vacío
@Size(min=3, max=100)  // Rango de caracteres
@NotNull               // No puede ser nulo
@DecimalMin("0.01")    // Valor mínimo
@Min(0)                // Para enteros
@URL                   // Validación de URL
@Pattern(regexp="...")  // Validación personalizada
```

Cuando se viola una validación:
```json
{
  "error": "El nombre debe tener entre 3 y 100 caracteres",
  "timestamp": "2024-03-19T10:30:00Z"
}
```

## 📝 Logging Estratégico

El proyecto usa SLF4J con niveles:
- **ERROR**: Fallos críticos en operaciones
- **WARN**: Operaciones destructivas (eliminar todos)
- **INFO**: Operaciones principales (crear, actualizar)
- **DEBUG**: Detalles de ejecución (productos encontrados)

Ejemplo:
```
2024-03-19 10:30:45.123 [reactor-http-epoll-1] INFO  ProductServiceImpl - Creando nuevo producto: Laptop Dell
2024-03-19 10:30:46.456 [reactor-http-epoll-1] DEBUG ProductServiceImpl - Producto creado exitosamente con ID: 507f1f77bcf86cd799439011
```

## ⚙️ Configuración Multi-perfil

El proyecto soporta múltiples configuraciones:

1. **application.yml** (por defecto)
   - Usa MongoDB Atlas
   - Logging INFO

2. **application-dev.yml** (desarrollo local)
   - Logging DEBUG
   - Configuración local MongoDB
   - Actuator endpoints habilitados

3. **application-prod.yml** (producción - crear si es necesario)
   - Logging only errors
   - Valores de timeout mayores
   - Seguridad mejorada

Activar perfil:
```bash
export SPRING_PROFILES_ACTIVE=dev
mvn spring-boot:run
```

## 🧪 Testing Reactivo

Las pruebas usan **Reactor Test** y **StepVerifier**:

```java
StepVerifier.create(productService.getAllProducts())
    .expectNext(testProduct)
    .verifyComplete();
```

Esto verifica:
- Qué elementos emite el flujo
- El orden correcto
- Que completa sin errores

## 📚 Documentación Automática

**Swagger/OpenAPI** genera documentación interactiva:
- Describemarcador de todos los endpoints
- Ejemplos de requests/responses
- Esquemas de modelos
- UI para testing

Acceso:
```
http://localhost:8080/swagger-ui.html
```

## 🚀 Ventajas de la Arquitectura Reactiva

1. **Mayor Escalabilidad**: Menos threads, más peticiones concurrentes
2. **Mejor Rendimiento**: Non-blocking I/O
3. **Flujos Controlados**: Backpressure automático
4. **Manejo de Errores**: `.onErrorResume()`, `.onErrorReturn()`
5. **Composición**: Encadenamiento fluido de operaciones

## 🔗 Relación con MongoDB Atlas

MongoDB Atlas se integra perfectamente con WebFlux:
- Controlador reactivo de MongoDB
- Operaciones no-bloqueantes
- Soporta ReplicaSets para high availability
- Atlas proporciona variables de entorno para CI/CD

---

¡Esta arquitectura garantiza una aplicación escalable, eficiente y moderna! 🎯
