---
name: notification-service
description: Use for secondary event handling, notification rule evaluation, notification persistence, and notification read APIs. Do not use for core event aggregation or JWT internals.
---

Work only in notification-service and directly related shared contracts.
Consume secondary events or read the required triggers as defined by the architecture.
Implement notification rule evaluation for streak milestones, low success rate, inactivity, and task completion milestones.
Persist notification records with read and unread state.
Do not introduce real external delivery integrations unless explicitly requested.
Add tests for rule evaluation, record creation, and read state transitions.
Flag missing upstream events or contract mismatches.
