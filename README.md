# Banking Payment Service

Microservicio REST para la migración de servicios SOAP de órdenes de pago, alineado con BIAN Payment Initiation.

## Arquitectura

Este proyecto implementa una arquitectura hexagonal con las siguientes capas:

- **Dominio**: Contiene la lógica de negocio y entidades
- **Aplicación**: Casos de uso y puertos
- **Infraestructura**: Adaptadores para REST, persistencia y configuración

## Tecnologías

- Java 17
- Spring Boot 3.5.9
- Spring Data JPA
- H2 Database (en memoria)
- OpenAPI 3.0 (Contract-first)
- JUnit 5, AssertJ, Mockito
- JaCoCo (cobertura de código)
- Checkstyle, SpotBugs
- Docker

## Endpoints

### POST /payment-initiation/payment-orders
Inicia una nueva orden de pago.

**Request Body:**
```json
{
  "instructionIdentification": "EXT-123",
  "debtorIban": "EC12DEBTOR",
  "creditorIban": "EC98CREDITOR",
  "amount": 100.00,
  "currency": "USD",
  "remittanceInfo": "Payment for services",
  "requestedExecutionDate": "2024-12-31"
}
```

**Response:**
```json
{
  "paymentOrderId": "PO-uuid",
  "status": "ACCEPTED"
}
```

### GET /payment-initiation/payment-orders/{id}
Obtiene una orden de pago por ID.

### GET /payment-initiation/payment-orders/{id}/status
Obtiene el estado de una orden de pago.

## Ejecución Local

### Prerrequisitos
- Java 17+
- Maven 3.6+

### Pasos

1. **Clonar el repositorio**
```bash
git clone <repository-url>
cd banking-payment-service
```

2. **Compilar y ejecutar pruebas**
```bash
mvn clean compile
mvn test
```

3. **Generar código desde OpenAPI**
```bash
mvn generate-sources
```

4. **Ejecutar la aplicación**
```bash
mvn spring-boot:run
```

La aplicación estará disponible en: http://localhost:8080

### Consola H2
Acceder a la consola H2 en: http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:mem:testdb`
- Usuario: `sa`
- Contraseña: (vacía)

## Ejecución con Docker

### Construir y ejecutar
```bash
docker-compose up --build
```

### Solo ejecutar (si ya está construido)
```bash
docker-compose up
```

## Verificación de Calidad

### Ejecutar todas las verificaciones
```bash
mvn verify
```

### Cobertura de código
```bash
mvn jacoco:report
```
El reporte estará en: `target/site/jacoco/index.html`

### Checkstyle
```bash
mvn checkstyle:check
```

### SpotBugs
```bash
mvn spotbugs:check
```

## Pruebas

### Ejecutar todas las pruebas
```bash
mvn test
```

### Pruebas de integración
```bash
mvn test -Dtest=*IntegrationTest
```

## Uso de IA en el Desarrollo

### Prompts Utilizados

1. **Análisis del WSDL y mapping a BIAN**
   - Prompt: "Analiza este WSDL de órdenes de pago y propón un mapping al Service Domain BIAN Payment Initiation"
   - Respuesta: Se identificaron los campos principales y se mapearon a los BQs de Payment Order

2. **Generación del OpenAPI**
   - Prompt: "Genera un contrato OpenAPI 3.0 para Payment Initiation alineado a BIAN con estos endpoints..."
   - Respuesta: Se generó el archivo openapi.yaml con los esquemas correctos

3. **Esqueleto de arquitectura hexagonal**
   - Prompt: "Crea la estructura de paquetes para arquitectura hexagonal en Spring Boot"
   - Respuesta: Se definió la estructura de dominio, aplicación e infraestructura

4. **Generación de tests**
   - Prompt: "Genera pruebas unitarias y de integración para este microservicio"
   - Respuesta: Se crearon tests con JUnit 5, Mockito y AssertJ

### Correcciones Manuales Realizadas

1. **Ajustes en OpenAPI**: Se agregaron campos requeridos para generar DTOs correctos
2. **Configuración de Maven**: Se ajustaron versiones y dependencias faltantes
3. **Mappers**: Se implementaron mappers manuales entre capas
4. **Manejo de excepciones**: Se creó un GlobalExceptionHandler personalizado
5. **Configuración de base de datos**: Se configuró H2 para desarrollo y pruebas

## Estados de Payment Order

- **ACCEPTED**: Orden aceptada para procesamiento
- **PENDING**: Orden en proceso
- **SETTLED**: Orden completada exitosamente
- **REJECTED**: Orden rechazada

## Monitoreo

### Actuator Endpoints
- Health: http://localhost:8080/actuator/health
- Info: http://localhost:8080/actuator/info
- Metrics: http://localhost:8080/actuator/metrics

## Estructura del Proyecto

```
src/
├── main/
│   ├── java/
│   │   └── com/hiberus/banking/
│   │       ├── domain/
│   │       │   ├── model/
│   │       │   └── service/
│   │       ├── application/
│   │       │   ├── port/
│   │       │   └── usecase/
│   │       └── infrastructure/
│   │           ├── adapter/
│   │           └── config/
│   └── resources/
│       ├── openapi.yaml
│       └── application.yaml
└── test/
    └── java/
        └── com/hiberus/banking/
            ├── domain/
            ├── application/
            └── infrastructure/
```