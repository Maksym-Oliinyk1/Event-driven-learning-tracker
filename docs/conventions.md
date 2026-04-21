# Engineering Conventions

## Module Rules

- Keep the root Maven project as the module aggregator.
- Put deployable services under `services/<service-name>`.
- Keep shared code in `shared-kernel` and `shared-contracts`.
- Avoid moving business logic into shared modules unless it is truly reusable across services.

## Code Organization

- Prefer constructor injection.
- Keep controllers and listeners thin.
- Put orchestration in `application` classes.
- Put transport and persistence adapters in `infrastructure`.
- Keep `domain` free of framework annotations where practical.

## REST Conventions

- Use `/api/v1` as the public API prefix.
- Return JSON for success and error responses.
- Validate request bodies close to the edge.
- Map validation failures to `400` with a consistent error body.
- Never leak stack traces or internal exception class names to clients.

## Environment And Profiles

- Use `SPRING_PROFILES_ACTIVE` for profile selection.
- Use `SERVER_PORT` for service port overrides.
- Use `APP_*` for service-specific environment variables.
- Keep env var names upper snake case.
- Keep profile names short and explicit: `local`, `test`, `prod`.

## Testing Conventions

- Add tests for new behavior.
- Prefer unit tests for use cases and domain logic.
- Add integration tests for API and adapter boundaries when the change crosses a module boundary.
- Keep test names expressive and scenario focused.
- Do not remove existing tests to make a build pass.

## Repository Hygiene

- Keep changes small and scoped.
- Match existing naming and package patterns.
- Avoid introducing new dependencies unless the change truly needs them.
- Document shared conventions before relying on them in feature work.
