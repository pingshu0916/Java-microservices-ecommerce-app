# eCommerce Payment Microservices System

An event-driven eCommerce backend built with `Microservices` architecture and `API Gateway` pattern, where each service is responsible for a specific business function.

`Elastic's eCommerce Orders Data` is integrated via `Kibana` and used for `product`, `category`, `search`, and `order` functionalities.

`iyzipay-java` API client developed by `iyzico` is integrated at the `payment` service for real payment processing.

`Reference`: https://github.com/iyzico/iyzipay-java

`Architectural Diagram`

![img](./docs/img/40.app-architecture.png)

`Elasticsearch` → `product` index example

![img](./docs/img/41.kibana-product-index.png)

---

### Technologies

Software architectures and principles:
- `Microservices`
- `API Gateway`
- `Distributed Systems`
- `Domain Driven Design`
- `Rich Domain Model`
- `Event Driven Architecture`
- `CQRS (product, search)`
- `Monitoring & Observability`
- `Exception Handling`

Technologies:
- `Java 21`
- `Spring Boot 3.3.1`
- `Spring Security`
- `iyzipay-java API Client`
- `Maven`
- `GitHub Actions`
- `Elasticsearch`
- `Kibana`
- `Elastic Agent` and `Fleet Server`
- `Elastic APM` and `OpenTelemetry`
- `Docker`
- `PostgreSQL`
- `MongoDB`
- `Redis`
- `Kafka`

---

### Event Driven Architecture

The following Kafka events are used for asynchronous inter-service communication:

- `ProductPublished` — triggers Elasticsearch product indexing
- `ProductUnpublished` — removes product from Elasticsearch index
- `OrderCreated` — triggers Elasticsearch order indexing
- `OrderReceived` — triggers order confirmation email notification
- `PaymentReceived` — triggers payment confirmation email notification

---

### Services

| Service | Responsibility |
|---|---|
| `auth` | User registration, login, logout, JWT management |
| `gateway` | API Gateway, routing, token blacklist |
| `customer` | Customer profile and address management |
| `product` | Product and category management |
| `basket` | Shopping cart (Redis-backed) |
| `order` | Order creation and payment orchestration |
| `payment` | Credit card management, Iyzipay integration |
| `search` | Elasticsearch indexing and product search |
| `notification` | Email notifications via Kafka events |
| `discovery` | Eureka service registry |
| `config-server` | Centralized configuration management |

---

### Documentation

- [1. Set Up iyzipay Java Client for Payment service](https://github.com/pingshu0916/ecommerce-app-microservices/blob/master/docs/1.1.IYZIPAY_API_KEY.md)
  - [1.1. Get API Key for iyzipay Java Client](https://github.com/pingshu0916/ecommerce-app-microservices/blob/master/docs/1.1.IYZIPAY_API_KEY.md)
  - [1.2. Use iyzico Sandbox Environment for Order Details](https://github.com/pingshu0916/ecommerce-app-microservices/blob/master/docs/1.2.IYZICO_SANDBOX.md)
  - [1.3. Payment Details](https://github.com/pingshu0916/ecommerce-app-microservices/blob/master/docs/1.3.PAYMENT_DETAILS.md)
- [2. Set Up Environment Variables](https://github.com/pingshu0916/ecommerce-app-microservices/blob/master/docs/2.ENVIRONMENT_VARIABLES.md)
- [3. Run Docker Containers](https://github.com/pingshu0916/ecommerce-app-microservices/blob/master/docs/3.DOCKER_COMPOSE_SERVICES.md)
- [4. Run Elasticsearch and Kibana](https://github.com/pingshu0916/ecommerce-app-microservices/blob/master/docs/4.1.ELASTICSEARCH_KIBANA_SETUP.md)
  - [4.1. Set up Elasticsearch and Kibana](https://github.com/pingshu0916/ecommerce-app-microservices/blob/master/docs/4.1.ELASTICSEARCH_KIBANA_SETUP.md)
  - [4.2. Get Elastic's Sample eCommerce Data](https://github.com/pingshu0916/ecommerce-app-microservices/blob/master/docs/4.2.ECOMMERCE_DATA_ELASTIC.md)
  - [4.3. Get Product Data for Elasticsearch](https://github.com/pingshu0916/ecommerce-app-microservices/blob/master/docs/4.3.PRODUCT_DATA_ELASTICSEARCH.md)
  - [4.4. Get Category Data for Elasticsearch](https://github.com/pingshu0916/ecommerce-app-microservices/blob/master/docs/4.4.CATEGORY_DATA_ELASTICSEARCH.md)
  - [4.5. Get Product Data for PostgreSQL](https://github.com/pingshu0916/ecommerce-app-microservices/blob/master/docs/4.5.PRODUCT_DATA_POSTGRESQL.md)
  - [4.6. Get Customer Data](https://github.com/pingshu0916/ecommerce-app-microservices/blob/master/docs/4.6.CUSTOMER_DATA.md)
  - [4.7. Create Order Index at Elasticsearch](https://github.com/pingshu0916/ecommerce-app-microservices/blob/master/docs/4.7.ORDER_INDEX_ELASTICSEARCH.md)
  - [4.8. Go to Kibana Index Management](https://github.com/pingshu0916/ecommerce-app-microservices/blob/master/docs/4.8.INDEX_MANAGEMENT_KIBANA.md)
- [5. Use Kibana Observability](https://github.com/pingshu0916/ecommerce-app-microservices/blob/master/docs/5.1.FLEET_SERVER_ELASTIC_AGENT.md)
  - [5.1. Set Up Fleet Server and Elastic Agent](https://github.com/pingshu0916/ecommerce-app-microservices/blob/master/docs/5.1.FLEET_SERVER_ELASTIC_AGENT.md)
  - [5.2. Add Kibana's Docker Integration](https://github.com/pingshu0916/ecommerce-app-microservices/blob/master/docs/5.2.KIBANA_INTEGRATIONS_DOCKER.md)
  - [5.3. Add Kibana's Redis Integration](https://github.com/pingshu0916/ecommerce-app-microservices/blob/master/docs/5.3.KIBANA_INTEGRATIONS_REDIS.md)
  - [5.4. Use Elastic APM (Application Performance Monitoring)](https://github.com/pingshu0916/ecommerce-app-microservices/blob/master/docs/5.4.ELASTIC_APM.md)
  - [5.5. Use OpenTelemetry](https://github.com/pingshu0916/ecommerce-app-microservices/blob/master/docs/5.5.OPEN_TELEMETRY.md)
- [6. Use Search Functions](https://github.com/pingshu0916/ecommerce-app-microservices/blob/master/docs/6.SEARCH_FUNCTIONS.md)
- [7. Run Backend Services](https://github.com/pingshu0916/ecommerce-app-microservices/blob/master/docs/7.BACKEND_SERVICES.md)
  - [auth](https://github.com/pingshu0916/ecommerce-app-microservices/tree/master/services/auth)
  - [basket](https://github.com/pingshu0916/ecommerce-app-microservices/tree/master/services/basket)
  - [config-server](https://github.com/pingshu0916/ecommerce-app-microservices/tree/master/services/config-server)
  - [customer](https://github.com/pingshu0916/ecommerce-app-microservices/tree/master/services/customer)
  - [discovery](https://github.com/pingshu0916/ecommerce-app-microservices/tree/master/services/discovery)
  - [gateway](https://github.com/pingshu0916/ecommerce-app-microservices/tree/master/services/gateway)
  - [notification](https://github.com/pingshu0916/ecommerce-app-microservices/tree/master/services/notification)
  - [order](https://github.com/pingshu0916/ecommerce-app-microservices/tree/master/services/order)
  - [payment](https://github.com/pingshu0916/ecommerce-app-microservices/tree/master/services/payment)
  - [product](https://github.com/pingshu0916/ecommerce-app-microservices/tree/master/services/product)
  - [search](https://github.com/pingshu0916/ecommerce-app-microservices/tree/master/services/search)

---

### Upcoming Features

Running the project in `Kubernetes` environment:
- `minikube`
- `kubectl`
- `helm`
- `kustomize`

This part is under development and will be released in a future version.

---

### License

Released under the [MIT License](https://github.com/pingshu0916/ecommerce-app-microservices/blob/master/LICENSE).

### Author

**Ping S.** — [GitHub](https://github.com/pingshu0916)