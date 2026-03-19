# Configuración de MongoDB Atlas

Este documento proporciona los pasos detallados para configurar MongoDB Atlas y conectar tu aplicación Spring WebFlux.

## Paso 1: Crear una cuenta en MongoDB Atlas

1. Accede a [MongoDB Atlas](https://www.mongodb.com/cloud/atlas)
2. Haz clic en "Sign Up" si no tienes cuenta
3. Completa tu registro o inicia sesión con Google/GitHub

## Paso 2: Crear un Cluster

1. En el Dashboard, haz clic en "Create" o "Build a Database"
2. Selecciona el plan **FREE** (M0) para desarrollo
3. Elige tu proveedor de cloud (AWS, Google Cloud, Azure)
4. Selecciona la región más cercana a ti
5. Haz clic en "Create Cluster" y espera a que se cree (5-10 minutos)

## Paso 3: Crear una Base de Datos

1. Una vez creado el cluster, haz clic en él
2. Ve a la pestaña "Databases"
3. Haz clic en "Browse Collections"
4. Haz clic en "Create Database"
5. **Nombre de BD**: `00_erikson_yallico`
6. **Nombre de Collection**: `product`
7. Haz clic en "Create"

## Paso 4: Crear un Usuario de Base de Datos

1. En el panel izquierdo, ve a "Database Access"
2. Haz clic en "Add New User"
3. Elige "Password" como método de autenticación
4. Ingresa un nombre de usuario (ej: `app_user`)
5. Ingresa una contraseña fuerte
6. En privilegios, selecciona "Read and write to any database"
7. Haz clic en "Create User"

## Paso 5: Configurar IP Whitelist

1. En el panel izquierdo, ve a "Network Access"
2. Haz clic en "Add IP Address"
3. Opción recomendada para desarrollo: "Allow Access from Anywhere" (0.0.0.0/0)
   - **NOTA**: En producción, especifica IPs específicas
4. Confirma

## Paso 6: Obtener la URI de Conexión

1. En "Databases", haz clic en tu cluster
2. Haz clic en "Connect"
3. Selecciona "Drivers"
4. Elige "Java" y la versión más reciente
5. Copia la URI de conexión (parecida a la siguiente):

```
mongodb+srv://usuario:contraseña@cluster.mongodb.net/?retryWrites=true&w=majority
```

## Paso 7: Configurar la Aplicación Spring

1. Abre `src/main/resources/application.yml`
2. Modifica la URI de conexión:

```yaml
spring:
  data:
    mongodb:
      uri: mongodb+srv://app_user:TuContraseña@cluster.mongodb.net/00_erikson_yallico
```

Reemplaza:
- `app_user`: Tu usuario de MongoDB
- `TuContraseña`: Tu contraseña
- `cluster`: Tu nombre de cluster (ej: cluster0)

## Paso 8: Verificar la Conexión

1. Ejecuta la aplicación:
```bash
mvn clean install
mvn spring-boot:run
```

2. Si no hay errores, la conexión es exitosa
3. Verifica los logs:
```
...opened connection [connectionId{localValue:1, serverValue:1}]
...Completed initialization of MongoDB driver
```

## Credenciales de Ejemplo

**Para Testing** (no uses en producción):

```
Usuario: app_user
Contraseña: AppPassword123!
Cluster: cluster0.mongodb.net
Base de Datos: 00_erikson_yallico
Collection: product
```

## Troubleshooting

### Error: "authentication failed"
- Verifica que el usuario existe en "Database Access"
- Verifica que la contraseña es correcta
- Asegúrate de que el usuario tiene permisos en la base de datos

### Error: "connect ECONNREFUSED"
- Verifica que tu IP está en el whitelist ("Network Access")
- Intenta con "Allow from Anywhere" para debugging

### Error: "no matching servers found"
- Verifica que el nombre del cluster es correcto
- Verifica que el cluster está activo (no pausado)

### Colección no aparece automáticamente
- Crea la colección manualmente desde el Dashboard de MongoDB Atlas
- O ejecuta operaciones que creen documentos (POST requests)

## Seguridad en Producción

Para un entorno de producción:

1. **Limita el acceso por IP**: En "Network Access", especifica solo las IPs de tu servidor
2. **Usa variables de entorno**:
   ```yaml
   spring:
     data:
       mongodb:
         uri: ${MONGODB_URI}
   ```

3. **Contraseña fuerte**: Usa al menos 16 caracteres con mayúsculas, minúsculas, números y símbolos
4. **Rotación de credenciales**: Cambia las contraseñas regularmente
5. **Backup automático**: Habilita los backups automáticos en la consola de Atlas

## Recursos Útiles

- [Documentación de MongoDB Atlas](https://docs.atlas.mongodb.com/)
- [Driver de MongoDB para Java](https://mongodb.github.io/mongo-java-driver/)
- [Spring Data MongoDB Reactive](https://spring.io/projects/spring-data-mongodb)

---

¡Listo! Tu base de datos MongoDB Atlas está configurada y lista para usar. 🚀
