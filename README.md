# Call Centre Agent Performance Tracker

**Round:** Machine Coding | **Level:** SDE-II | **Time:** 60 minutes

---

## Problem Statement

Observe.AI processes thousands of customer calls daily. Build a backend REST API that allows a call centre to manage agents, log completed calls, and query agent performance metrics.

---

## Entities

**Agent** — id, name, email, status (ACTIVE / INACTIVE), createdAt

**Call** — id, agentId, customerId, durationSeconds, sentiment (POSITIVE / NEUTRAL / NEGATIVE), score (0–100), createdAt

---

## Required Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/agents` | Register a new agent. Email must be unique. |
| PATCH | `/agents/{id}/status` | Activate or deactivate an agent. |
| POST | `/calls` | Log a completed call. Agent must exist and be ACTIVE. |
| GET | `/agents/{id}/calls` | Return all calls for an agent. Supports optional query param: `?sentiment=NEGATIVE` |
| GET | `/agents/{id}/metrics` | Return: total calls, avg score, avg duration, sentiment breakdown (count per type). |
| GET | `/agents/leaderboard` | Return top 5 ACTIVE agents by average score, descending. |

---

## Constraints & Rules

- Use in-memory storage only (no database).
- Score must be between 0 and 100 — reject otherwise.
- Duration must be positive — reject otherwise.
- Logging a call for an INACTIVE agent must return `409 Conflict`.
- All error responses must have a consistent JSON shape: `{ "error": "...", "code": 4xx }`
- All IDs are UUIDs generated server-side.
- The leaderboard must exclude agents with zero calls.

---

## Bonus (Only if you finish early)

Add `GET /agents/{id}/calls?from=&to=` — filter calls by date range using ISO timestamps.

---

## Ground Rules for the Mock

- No Googling Spring Boot annotations you've forgotten — use what's in your head, like the real thing.
- Write in your actual IDE, not pseudocode.
- When the timer ends, stop — even mid-sentence.

---

## Evaluation Criteria

| Area | What's Being Checked |
|------|----------------------|
| Architecture | Controller → Service → Repository separation |
| Error Handling | GlobalExceptionHandler, consistent error shape |
| Input Validation | Null checks, range validation, duplicate email |
| Data Structures | Right collection for the job, O(1) lookups |
| Code Quality | Naming, DTOs, ResponseEntity with correct HTTP codes |
| SDE-II Signal | Clarifying questions, assumptions documented, concurrency awareness |