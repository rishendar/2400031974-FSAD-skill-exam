# SupplierOrder Spring Boot Application

## Package Structure
com.klef.fsad.exam
├── model/         → SupplierOrder.java
├── repository/    → SupplierOrderRepository.java
├── service/       → SupplierOrderService.java, SupplierOrderServiceImpl.java
└── controller/    → SupplierOrderController.java

## Prerequisites
- Java 17+
- Maven
- MySQL running on localhost:3306
- VS Code with "Extension Pack for Java" installed

## Setup Steps in VS Code
1. Open this folder in VS Code: File → Open Folder → select `exam`
2. Update `src/main/resources/application.properties`:
   - Set your MySQL username & password
3. Open terminal in VS Code (Ctrl + `)
4. Run: mvn spring-boot:run

## Database
- Name: fsadexam (auto-created on first run)
- Table: supplier_orders (auto-created by JPA)

## Postman API Testing

### 1. POST - Add SupplierOrder
- URL: POST http://localhost:8080/api/supplierorders/add
- Headers: Content-Type: application/json
- Body (raw JSON):
{
  "supplierOrderId": 101,
  "name": "Order A",
  "date": "2024-03-11",
  "status": "Pending",
  "quantity": 50,
  "totalAmount": 5000.0,
  "supplierName": "ABC Suppliers"
}

### 2. GET - Get All SupplierOrders
- URL: GET http://localhost:8080/api/supplierorders/all

### 3. GET - Get SupplierOrder by ID
- URL: GET http://localhost:8080/api/supplierorders/101

## Notes
- supplierOrderId MUST be provided manually (not auto-generated)
- If supplierOrderId is null, API returns 400 Bad Request
