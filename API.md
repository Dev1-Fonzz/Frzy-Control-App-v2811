# Backend API Reference

## Base URL
```
https://your-project.supabase.co/functions/v1
```

## Endpoints

### POST /api/control
Execute remote command.

**Request:**
```json
{
  "id": "cmd-123",
  "action": "lock",
  "payload": null,
  "idempotencyKey": "key-123",
  "timestamp": 1700000000
}
```

**Response:**
```json
{
  "success": true,
  "commandId": "cmd-123"
}
```

### POST /api/location
Save device location.

**Request:**
```json
{
  "deviceId": "device-id",
  "latitude": 1.2345,
  "longitude": 103.8677,
  "accuracy": 15.5
}
```

**Response:**
```json
{
  "saved": true
}
```

### POST /api/automation
Execute automation rule.

**Request:**
```json
{
  "deviceId": "device-id",
  "ruleId": "rule-123"
}
```

**Response:**
```json
{
  "executed": true
}
```

## Authentication
All requests must include auth header:
```
Authorization: Bearer <anon-key-or-jwt>
```

## Error Handling
```json
{
  "error": "error_code",
  "message": "Human readable message"
}
```
