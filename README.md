# JSON Data Orchestrator
A modular Java data-processing pipeline engineered to handle concurrent data orchestration across a local file-routing service and a remote network-ingestion service.

## System Capabilities
The application orchestrates two decoupled service layers:

* **DroneRouterService**
reads a JSON file (`order-data-input.json`), executes a geographic clustering algorithm to distribute workloads to drone fleets, and writes the optimized routes to disk (`routes-output.json`).

* **ArticleService**
fetches and parses paginated JSON data from a remote REST API into a lightweight String array.

---

## Technical Stack & Dependencies
* **Language:** Java 17+
* **Build Tool:** Maven
* **JSON Library:** Jackson Databind
* **Network Client:** Java HttpClient
* **Testing:** JUnit 5
---

## Repository Directory Map

```text
json-data-orchestrator/
├── src/
│   ├── main/java/jsonorchestrator/
│   │   ├── Main.java
│   │   ├── model/
│   │   │   └── RoutingModels.java         # Models for DroneRouterService
│   │   └── service/
│   │       ├── ArticleService.java
│   │       └── DroneRouterService.java
│   └── test/java/jsonorchestrator/
│       └── service/
│           ├── ArticleServiceTest.java
│           └── DroneRouterServiceTest.java 
├── .gitignore
└── order-data-input.json                  # Input file for DroneRouterService
└── pom.xml
└── README.md