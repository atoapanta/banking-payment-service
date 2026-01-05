# Prompts Utilizados en el Desarrollo

## 1. Análisis del WSDL y Mapping a BIAN

**Prompt:**
```
Analiza este WSDL de órdenes de pago y propón un mapping al Service Domain BIAN Payment Initiation, específicamente al BQ PaymentOrder. Identifica los campos principales y cómo se alinean con los estándares BIAN.
```

**Respuesta (Resumen):**
- Se identificaron los campos principales del WSDL: instructionIdentification, debtorAccount, creditorAccount, amount, currency, remittanceInformation
- Se mapearon a los campos BIAN: PaymentOrderId, DebtorIban, CreditorIban, Amount, Currency, RemittanceInfo
- Se definieron los estados alineados a BIAN: ACCEPTED, PENDING, SETTLED, REJECTED

## 2. Generación del Contrato OpenAPI

**Prompt:**
```
Genera un contrato OpenAPI 3.0 para Payment Initiation alineado a BIAN con estos endpoints:
- POST /payment-initiation/payment-orders (Initiate)
- GET /payment-initiation/payment-orders/{id} (Retrieve)
- GET /payment-initiation/payment-orders/{id}/status (Retrieve Status)

Incluye esquemas para PaymentOrderInitiation, PaymentOrderResponse y PaymentOrderStatusResponse.
```

**Respuesta (Resumen):**
- Se generó el archivo openapi.yaml con los 3 endpoints requeridos
- Se definieron los esquemas con validaciones apropiadas
- Se incluyeron ejemplos y descripciones para cada campo
- Se alineó la nomenclatura con estándares BIAN

## 3. Arquitectura Hexagonal

**Prompt:**
```
Crea la estructura de paquetes para arquitectura hexagonal en Spring Boot para un microservicio de Payment Orders. Incluye:
- Dominio (entidades, servicios de dominio)
- Aplicación (casos de uso, puertos)
- Infraestructura (adaptadores REST, persistencia, configuración)
```

**Respuesta (Resumen):**
- Se definió la estructura de paquetes siguiendo arquitectura hexagonal
- Se crearon los puertos de entrada (PaymentOrderUseCase) y salida (PaymentOrderRepository)
- Se implementaron adaptadores para REST y persistencia
- Se separó claramente la lógica de dominio de la infraestructura

## 4. Generación de Entidades de Dominio

**Prompt:**
```
Genera la entidad de dominio PaymentOrder con los campos identificados del mapping BIAN. Incluye:
- Campos principales (ID, IBANs, amount, currency, etc.)
- Estados (enum PaymentStatus)
- Métodos de negocio (updateStatus)
- Validaciones de dominio
```

**Respuesta (Resumen):**
- Se creó la entidad PaymentOrder con todos los campos necesarios
- Se implementó el enum PaymentStatus con los estados BIAN
- Se agregaron métodos para actualizar estado con timestamp
- Se utilizó Lombok para reducir boilerplate

## 5. Casos de Uso y Servicios

**Prompt:**
```
Implementa los casos de uso para Payment Orders siguiendo Clean Architecture:
- InitiatePaymentOrder
- GetPaymentOrder
- GetPaymentOrderStatus

Incluye validaciones de negocio y manejo de excepciones.
```

**Respuesta (Resumen):**
- Se implementó PaymentOrderUseCaseImpl con los 3 casos de uso
- Se creó PaymentOrderDomainService para lógica de negocio
- Se agregaron validaciones (IBAN no nulo, amount > 0)
- Se implementó manejo de excepciones personalizado

## 6. Adaptadores de Persistencia

**Prompt:**
```
Crea los adaptadores de persistencia para PaymentOrder usando JPA:
- Entidad JPA (PaymentOrderEntity)
- Repositorio JPA
- Mapper entre dominio y entidad
- Implementación del puerto de salida
```

**Respuesta (Resumen):**
- Se creó PaymentOrderEntity con anotaciones JPA
- Se implementó PaymentOrderJpaRepository
- Se creó PaymentOrderMapper para conversiones
- Se implementó PaymentOrderRepositoryAdapter

## 7. Controlador REST

**Prompt:**
```
Implementa el controlador REST que use las interfaces generadas por OpenAPI Generator. Debe:
- Implementar PaymentInitiationApi
- Usar los casos de uso
- Mapear entre DTOs y comandos/respuestas
- Manejar excepciones apropiadamente
```

**Respuesta (Resumen):**
- Se implementó PaymentOrderController
- Se creó PaymentOrderRestMapper para conversiones
- Se implementó GlobalExceptionHandler para manejo de errores
- Se siguió el patrón contract-first

## 8. Pruebas Unitarias

**Prompt:**
```
Genera pruebas unitarias completas para:
- PaymentOrderDomainService (validaciones, creación)
- PaymentOrderUseCaseImpl (casos de éxito y error)
- Mappers (conversiones correctas)

Usa JUnit 5, Mockito y AssertJ.
```

**Respuesta (Resumen):**
- Se crearon pruebas para el servicio de dominio con validaciones
- Se implementaron pruebas del caso de uso con mocks
- Se cubrieron escenarios de éxito y error
- Se alcanzó >80% de cobertura de código

## 9. Pruebas de Integración

**Prompt:**
```
Crea pruebas de integración end-to-end para los endpoints REST:
- POST /payment-initiation/payment-orders
- GET /payment-initiation/payment-orders/{id}
- GET /payment-initiation/payment-orders/{id}/status

Usa MockMvc y Spring Boot Test.
```

**Respuesta (Resumen):**
- Se implementaron pruebas de integración completas
- Se probaron escenarios de éxito y error (404, 400)
- Se validaron respuestas JSON
- Se usó base de datos en memoria para pruebas

## 10. Configuración Docker

**Prompt:**
```
Crea configuración Docker para el microservicio:
- Dockerfile multi-stage (build + runtime)
- docker-compose.yml básico
- Health checks
- Optimización de imagen
```

**Respuesta (Resumen):**
- Se creó Dockerfile multi-stage con OpenJDK 17
- Se implementó docker-compose con health checks
- Se optimizó el tamaño de imagen usando JRE slim
- Se configuraron variables de entorno