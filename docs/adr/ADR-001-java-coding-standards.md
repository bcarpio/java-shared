# ADR-001: Java Coding Standards

## Status: Accepted

## Context

java-shared publishes `com.bcarpio.shared.MathUtils`, and other repos call it across the repo boundary. Code reviews and generated code need one short set of Java rules that a diff can visibly follow or break. These rules cover the shared library and any HTTP entry points (Spring controllers) added to it or to its consumers.

## Decision

### Entry points (controllers, `main`)

1. **Validate request bodies.** Every `@RequestBody` parameter is annotated `@Valid`, and the body class carries Bean Validation constraints (`@NotNull`, `@Min`, `@Size`).

   ```java
   @PostMapping("/sum")
   public SumResponse sum(@Valid @RequestBody SumRequest request) { ... }
   ```

2. **Constructor injection, not field injection.** Dependencies are `private final` fields set in the constructor. Do not put `@Autowired` on a field.

   ```java
   private final MathService mathService;

   public SumController(MathService mathService) {
       this.mathService = mathService;
   }
   ```

### Modules (library classes such as `MathUtils`)

3. **Log with SLF4J, never `System.out` or `System.err`.** Use `private static final Logger log = LoggerFactory.getLogger(MathUtils.class);`. `System.out.println` and `printStackTrace()` are not allowed in committed code.

4. **Do not swallow `Exception`.** A `catch (Exception e)` or `catch (Throwable t)` block must either rethrow (wrapped in a specific exception) or log the error with the exception as the last argument. An empty catch block is never allowed.

5. **Public methods have Javadoc.** Every `public` method and class has a Javadoc comment that says what it returns and which exceptions it throws.

   ```java
   /** Returns the sum of a and b. */
   public static int add(int a, int b) { ... }
   ```

6. **Do not change a public signature in place.** `MathUtils.add` and `MathUtils.multiply` are called from other repos. To change parameters or return type, add an overload and mark the old method `@Deprecated` first.

## Consequences

### Positive

- Reviewers can check each rule by reading the diff.
- Consumers of `MathUtils` do not break silently when the library changes.

### Tradeoffs

- Javadoc on every public method adds lines to small helpers.
- Overload-then-deprecate takes two releases instead of one.

## Related ADRs

- None in this repo.

## References

- Bean Validation (Jakarta Validation) specification
- SLF4J user manual

Version History:
- v1.0 (2026-12-31): Initial decision
