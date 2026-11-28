# Build & Deployment Guide

## Prerequisites
- Node.js 18+
- Android Studio with SDK 21-34
- Java 17+
- Git

## Android Build

### Local
```bash
cd android
./gradlew build
./gradlew assembleDebug         # Debug APK
./gradlew assembleRelease       # Release APK (requires signing key)
```

### CI/CD (GitHub Actions)
Push to main branch - Android build runs automatically.
APK available in Actions tab > Artifacts.

## Supabase Setup

### Local
```bash
npm install -g supabase
supabase link --project-ref <your-project-ref>
supabase db push
supabase functions deploy api
```

### Environment Variables
Create `.env.local` or use GitHub Secrets:
```
SUPABASE_ACCESS_TOKEN=your_token
SUPABASE_PROJECT_REF=jluscvoprbfpkcegtzbc
SUPABASE_DB_PASSWORD=your_password
RESET_SIGNING_KEY_B64=base64_key
```

### CI/CD (GitHub Actions)
Trigger manually: GitHub > Actions > Supabase deploy > Run workflow

## Production Checklist
- [ ] Android minSdk = 21, targetSdk = 34
- [ ] All permissions requested properly
- [ ] Accessibility + Device Admin approved
- [ ] Release signing key configured
- [ ] Supabase RLS policies enabled
- [ ] API endpoints secured
- [ ] Error logging enabled
- [ ] Crash reporting configured
