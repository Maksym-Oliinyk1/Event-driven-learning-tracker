---
name: auth-security
description: Use for authentication, authorization, JWT, role checks, password handling, access control, and ownership enforcement. Do not use for Kafka processing or analytics aggregation.
---

Work only in authentication, authorization, and user access boundaries.
Implement or modify registration, login, refresh, JWT validation, password hashing, role checks, and ownership enforcement.
Preserve USER and ADMIN separation exactly as defined in the technical specification.
Never weaken security checks for convenience.
Keep controllers thin and validation explicit.
Add unit and integration tests for authentication flows and access control rules.
Report every endpoint whose authorization behavior changes.
