# Layer audit

A — Pass. ProductController does not reference or call a repository; it delegates product operations to ProductService.
B — Pass. ProductService does not use HTTP classes such as ResponseEntity or HttpStatus.
C — Partial. ProductController delegates to ProductService, but CustomerController constructs Address and Customer objects directly instead of calling a service; HelloController and InfoController also return static responses directly.
D — Pass. ProductService throws ProductNotFoundException for a missing product, and GlobalExceptionHandler converts it into an HTTP 404 response.
E — Pass. ProductService depends on the ProductRepository interface through its field and constructor, not on InMemoryProductRepository.
F — Pass. Spring-managed collaborators are supplied through constructors; there are no field-level @Autowired injections or manual constructions of ProductService or InMemoryProductRepository in the main application source.
G — Pass. Controller, service and exception-handler fields hold collaborators rather than request-specific data; the repository's mutable store and ID counter are its intended application data.

# Architecture rationale

## 1. Name the architecture
The application uses a three-layer architecture. `ProductController` in `controller` handles HTTP requests and delegates product operations;
`ProductService` in `service` coordinates product lookup, saving and deletion; and `ProductRepository` in `repository` defines storage operations
implemented by `InMemoryProductRepository`. `GlobalExceptionHandler` translates `ProductNotFoundException` into an HTTP 404 response.
This separates transport from operations.

## 2. Justify it with a quality
The repository interface reduces coupling between product operations and storage. `ProductService` receives `ProductRepository` through its constructor,
so it does not need to know that `InMemoryProductRepository` uses a `HashMap`. This separation also keeps responsibilities cohesive: HTTP handling,
service operations and data storage belong to separate classes. The implementation can change without rewriting service logic.

## 3. Show the evidence
Figure 1 (`docs/diagrams/post-products-sequence.png`) traces `POST /products` through the controller, service and repository,
while Figure 2 (`docs/diagrams/products-api-class-diagram.png`) shows the model hierarchy, `Discountable` interface and layer dependencies.
`ProductServiceTest` uses a Mockito mock of `ProductRepository` to test service behaviour independently of the real repository.
The matching PlantUML files keep both diagrams editable.

## 4. State the trade-off
`InMemoryProductRepository` keeps the project simple, but its `HashMap` data is lost when the application stops and is not shared between
application instances. A persistent database would improve durability and support multiple instances, but would add configuration,
schema and integration work; the service could still depend on `ProductRepository`. This is a deliberate scope trade-off.
