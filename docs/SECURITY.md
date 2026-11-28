# Security Model

## Threat Model

### Assumptions
- Server is trusted
- Network is untrusted (TLS everywhere)
- Users have strong passwords

### Threats Mitigated
- Man-in-the-middle (TLS 1.3)
- Unauthorized command execution (signature verification)
- Session hijacking (JWT expiry + per-device tokens)
- Privilege escalation (RLS policies)

## Implementation

### Device Pairing
1. Phone A generates ECDSA P-256 keypair
2. QR code contains public key + device ID
3. Phone B scans QR, stores public key
4. All commands signed with private key (Phone A)
5. Phone B verifies signature (public key)

### Command Signing
```
Signature = ECDSA_Sign(
  PrivateKey,
  SHA256(action + payload + idempotencyKey + timestamp)
)
Encoded = DER_Encode(Signature)
```

### Database Security
```sql
-- RLS: User can only see own devices
CREATE POLICY "users_own_devices" ON devices
  USING (user_id = auth.uid());

-- RLS: Can only see commands for own devices
CREATE POLICY "commands_own_device" ON commands
  USING (from_device_id = current_device_id());
```

### API Security
- All requests must be authenticated (Bearer token)
- Rate limiting per user (100 req/min)
- Input validation on all endpoints
- Output sanitization

## Sensitive Data

### Never Log
- Passwords
- Private keys
- Auth tokens
- API keys
- Personally identifiable info (unless necessary)

### Sanitize in Transport
- Never send via plain HTTP
- Never store in localStorage
- Use secure device storage
