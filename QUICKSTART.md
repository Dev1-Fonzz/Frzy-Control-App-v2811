# Quick Start (5 minutes)

## 1. Fork/Clone Repo
```bash
git clone <repo-url>
cd frzy-prod
```

## 2. Setup Android (Local Test)
```bash
cd android
./gradlew build              # Build
./gradlew assembleDebug      # Create APK
# APK at: app/build/outputs/apk/debug/app-debug.apk
```

## 3. Setup Supabase (Backend)
```bash
npm install -g supabase
supabase link --project-ref <your-ref>
supabase db push --remote
supabase functions deploy api --remote
```

## 4. GitHub Setup (CI/CD)
```bash
# Add these secrets to GitHub repo:
# SUPABASE_ACCESS_TOKEN
# SUPABASE_DB_PASSWORD
# RESET_SIGNING_KEY_B64

# Add these variables:
# SUPABASE_PROJECT_REF
```

## 5. Push & Deploy
```bash
git add .
git commit -m "Initial production setup"
git push

# Android builds automatically
# Supabase deploys manually (GitHub Actions tab)
```

## 6. Test APK
- Download app-debug.apk from Actions > Artifacts
- Install on test device
- Approve Device Admin + Accessibility Service prompts
- Test features!

## Docs
- Build: See BUILD.md
- Features: See FEATURES.md
- Architecture: See docs/ARCHITECTURE.md
- Security: See docs/SECURITY.md
