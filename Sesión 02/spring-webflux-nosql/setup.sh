#!/bin/bash

# Script de configuración inicial para Spring WebFlux NoSQL

echo "================================================"
echo "Spring WebFlux + MongoDB Atlas Setup"
echo "================================================"
echo ""

# Colores para output
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
RED='\033[0;31m'
NC='\033[0m' # No Color

# Verificar Java
echo -e "${YELLOW}Verificando Java...${NC}"
if command -v java &> /dev/null; then
    JAVA_VERSION=$(java -version 2>&1 | awk -F '"' '/version/ {print $2}')
    echo -e "${GREEN}✓ Java $JAVA_VERSION encontrado${NC}"
else
    echo -e "${RED}✗ Java no está instalado${NC}"
    echo "Por favor, instala Java 17 o superior"
    exit 1
fi

# Verificar Maven
echo ""
echo -e "${YELLOW}Verificando Maven...${NC}"
if command -v mvn &> /dev/null; then
    MVN_VERSION=$(mvn -v | grep "Apache Maven" | awk '{print $3}')
    echo -e "${GREEN}✓ Maven $MVN_VERSION encontrado${NC}"
else
    echo -e "${RED}✗ Maven no está instalado${NC}"
    echo "Por favor, instala Maven o usa ./mvnw"
    exit 1
fi

# Verificar Git
echo ""
echo -e "${YELLOW}Verificando Git...${NC}"
if command -v git &> /dev/null; then
    GIT_VERSION=$(git --version | awk '{print $3}')
    echo -e "${GREEN}✓ Git $GIT_VERSION encontrado${NC}"
else
    echo -e "${RED}✗ Git no está instalado${NC}"
    echo "Por favor, instala Git"
    exit 1
fi

# Limpiar y compilar
echo ""
echo -e "${YELLOW}Compilando proyecto...${NC}"
mvn clean install -DskipTests

if [ $? -eq 0 ]; then
    echo -e "${GREEN}✓ Compilación exitosa${NC}"
else
    echo -e "${RED}✗ Error en la compilación${NC}"
    exit 1
fi

# Información final
echo ""
echo "================================================"
echo -e "${GREEN}✓ Configuración completada${NC}"
echo "================================================"
echo ""
echo "Próximos pasos:"
echo "1. Configura MongoDB Atlas (ver MONGODB_SETUP.md)"
echo "2. Actualiza src/main/resources/application.yml"
echo "3. Ejecuta: mvn spring-boot:run"
echo "4. Accede a: http://localhost:8080/swagger-ui.html"
echo ""
echo "¡Listo para desarrollar! 🚀"
