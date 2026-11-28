# Changelog

## v3.0.0 - Production Release
### New Features
- ✅ Remote password reset (Device PIN/pattern)
- ✅ Location tracking + geofencing
- ✅ App usage reporting
- ✅ Microphone control (record + stream)
- ✅ Screen mirroring (live video)
- ✅ Automation engine (rules + triggers)
- ✅ Terminal DSL (safe command layer)
- ✅ All Android versions supported (API 21+)

### Improvements
- Complete Kotlin + Compose refactor
- Production-ready security model
- Comprehensive documentation
- GitHub Actions CI/CD setup
- Supabase Edge Functions integration

### Breaking Changes
None - fresh v3.0 release

### Security
- ECDSA P-256 device pairing
- DER signature encoding
- RLS policies on all data
- TLS 1.3 everywhere
- Per-command idempotency keys

---

## Migration from v2.5.1
No migration needed - this is a complete rewrite.
Previous v2.5.1 is deprecated and unsupported.
