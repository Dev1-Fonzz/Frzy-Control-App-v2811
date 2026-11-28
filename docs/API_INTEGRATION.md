# API Integration Guide

## Base URL
```
https://your-project.supabase.co/functions/v1
```

## Authentication
All requests require Bearer token:
```
Authorization: Bearer <anon-key-or-jwt>
```

## Rate Limiting
- 100 requests per minute per device
- Returns 429 Too Many Requests when exceeded
- Retry-After header indicates reset time

## Versioning
- Current API version: v1
- Upgrade path provided in response headers
- Breaking changes in new major versions
