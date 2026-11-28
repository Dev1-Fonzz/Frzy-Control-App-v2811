# System Architecture

## Overview
Frzy Control is a distributed remote device control system with two Android devices:
- **Phone A**: Control device (admin)
- **Phone B**: Controlled device

Both phones can run the app, but Phone A directs Phone B.

## Core Components

### 1. Android App (Kotlin + Jetpack Compose)
- UI layer (Compose)
- Domain layer (business logic)
- Data layer (repositories, local/remote)
- Control modules (device control, location, automation, etc)

### 2. Backend (Supabase + PostgreSQL)
- Real-time command sync
- User & device management
- Location storage
- Telemetry aggregation
- Edge Functions for processing

### 3. Communication
- HTTPS for command API
- WebSocket for real-time updates (via Supabase Realtime)
- Encrypted pairing (ECDSA P-256)

## Data Flow

```
Phone A (UI Input)
    ↓
  CommandRepository
    ↓
  Supabase Edge Function
    ↓
  PostgreSQL Command Queue
    ↓
  Phone B (Polling/Realtime)
    ↓
  CommandExecutor
    ↓
  DevicePolicyManager / Accessibility Service
    ↓
  Device Action (Lock/Unlock/etc)
```

## Security Model

### Authentication
- Email verification via Supabase Auth
- Session tokens (JWT)
- Per-device idempotency keys

### Authorization
- Role-based access (Phone A vs Phone B)
- RLS policies on all tables
- Command signature verification (ECDSA)

### Encryption
- TLS 1.3 for transport
- ECDSA P-256 for device pairing
- DER encoding for all signatures

## Scalability

- Stateless Edge Functions (serverless)
- PostgreSQL handles concurrent users
- Realtime updates via Supabase (WebSocket)
- Horizontal scaling via multiple API instances
