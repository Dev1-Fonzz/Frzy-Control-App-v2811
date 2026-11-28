# Features Documentation

## 1. Remote Lock/Unlock
- Requires Device Admin permission
- Locks device immediately
- Phone A can lock Phone B remotely

## 2. Screen On/Off
- Uses DevicePolicyManager
- Works on all Android versions with Device Admin

## 3. Remote Password Reset
- Sets new device PIN/pattern
- Requires Device Admin
- Idempotent operation (safe to retry)

## 4. Location Tracking
- GPS + network-based location
- Requires Location permission
- Accuracy ~5-20 meters (GPS), ~100m (network)

## 5. Geofencing
- Define geographic boundaries
- Trigger automations on enter/exit
- Background service handles detection

## 6. App Usage Reporting
- Tracks time spent per app
- Requires PACKAGE_USAGE_STATS permission (special)
- Daily aggregation

## 7. Microphone Control
- Record audio locally
- Stream to backend
- Requires RECORD_AUDIO permission
- Max 1 minute per request

## 8. Screen Mirroring
- Requires MediaProjection permission
- Live video stream at configurable quality
- Uses accessibility service for input injection

## 9. Automation Engine
- Rule-based triggers (time, location, app launch, etc)
- Action execution (lock, send notification, etc)
- Persistent rule storage

## 10. Terminal DSL
- Safe command interpretation layer
- Commands: lock, unlock, get-location, record-mic, etc
- No shell access - sandboxed execution

## Permissions Summary

### Runtime (dialog)
- CAMERA
- RECORD_AUDIO
- ACCESS_FINE_LOCATION
- READ_EXTERNAL_STORAGE
- WRITE_EXTERNAL_STORAGE

### Special
- PACKAGE_USAGE_STATS (Settings > Apps > Special app access)
- Device Admin (System settings dialog)
- Accessibility Service (System settings dialog)
- MediaProjection (User consent dialog)
