# Scoped Values Demo with Product Management API

A Spring Boot application that demonstrates the usage of Scoped Values (Java 21+ feature) in a practical REST API for product management.

---
## What are Scoped Values?

Scoped Values, introduced in Java 21, provide a safe and efficient way to share immutable data between different methods within the same thread. Unlike ThreadLocal, Scoped Values:
- Are immutable
- Have a well-defined scope/lifetime
- Cannot be modified after creation
- Are automatically cleaned up
- Are more performant than ThreadLocal

### Example in This Project
```java
public final class CorrelationContext {

    public static final String CORRELATION_ID_HEADER = "x-correlation-id";

    private CorrelationContext() {}

    public static final ScopedValue<String> CORRELATION_ID =
            ScopedValue.newInstance();
}
```

### Benefits Demonstrated

1. **Thread Safety**: Scoped Values are inherently thread-safe as they're immutable
2. **Clean Resource Management**: No need to worry about cleanup like with ThreadLocal
3. **Bounded Lifetime**: Values are only accessible within their defined scope
4. **Performance**: More efficient than ThreadLocal for short-lived contexts

---
## Technologies

- Java 25
- Spring Boot 4.0
- Gradle 9.2
- JUnit 5
- Spring MVC Testing

---
## Project Structure
```
src/ 
├── main/ 
│ ├── java/ 
│ │ └── br/com/will/classes/scopedvalues/ 
│ │ ├── context/ 
│ │ │ └── CorrelationContext.java 
│ │ ├── controller/ 
│ │ │ |── ProductController.java
│ │ │ └── ProductDto.java
│ │ ├── filter/ 
│ │ │ └── CorrelationIdFilter.java
│ │ └── ScopedValueDemoApplication.java 
│ └── resources/ 
└── test/ 
    └── java/ 
        └── br/com/will/classes/scopedvalues/ 
            └── controller/ 
                └── ProductControllerTest.java
```

---
## Scoped Values Use Cases in This Project

### 1. Request Context Tracking
```java
public class CorrelationIdFilter implements Filter {

    @Override
    public void doFilter(
            ServletRequest request,
            ServletResponse response,
            FilterChain filterChain
    ) throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        String correlationId = httpRequest.getHeader(CORRELATION_ID_HEADER);

        if (correlationId == null || correlationId.isBlank()) {
            correlationId = UUID.randomUUID().toString();
        }

        ScopedValue.where(CORRELATION_ID, correlationId)
                .run(() -> {
                    try {
                        filterChain.doFilter(request, response);
                    } catch (IOException | ServletException e) {
                        throw new RuntimeException(e);
                    }
                });
    }
}
```

---
## Key Benefits Over ThreadLocal

1. **Immutability**:
```java
   // With ThreadLocal - mutable and dangerous
   ThreadLocal<Context> context = new ThreadLocal<>();
   context.set(new Context()); // Can be changed anywhere
   
   // With ScopedValue - immutable and safe
   ScopedValue<Context> context = ScopedValue.newInstance();
   ScopedValue.where(context, new Context())
       .run(() -> { /* can only be read, not modified */ });
```

2. **Automatic Cleanup**:
```java
   // ThreadLocal requires explicit cleanup
   try {
       threadLocal.set(value);
       // use value
   } finally {
       threadLocal.remove(); // Must remember to clean up
   }
   
   // ScopedValue handles cleanup automatically
   ScopedValue.where(scopedValue, value)
       .run(() -> { /* value is automatically cleaned up */ });
```

---
## Building and Running

### Prerequisites

- JDK 25-preview or later (required for Scoped Values support)
- Gradle 9.2+

### Run the Application
```bash
./gradlew clean build bootRun
```
---
## Performance Considerations

Scoped Values are optimized for:
- Short-lived contexts
- Read-heavy operations
- Scenarios requiring immutability
- Cases where thread safety is crucial

---
## 🎯 Key Takeaways

* Scoped values provide a safer and more efficient alternative to ThreadLocal
* They simplify context propagation in concurrent applications
* Synchronous code can scale without reactive complexity
* The system is production‑ready and extensible

---
## ✅ Conclusion

✅ This project is designed as a **learning tool and production blueprint** for modern Java concurrency with Spring.