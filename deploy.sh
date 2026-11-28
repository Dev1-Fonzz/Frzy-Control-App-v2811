#!/bin/bash
set -e

echo "Frzy Control Deployment Script"
echo "=============================="

# Build Android
echo "Building Android app..."
cd android
./gradlew assembleRelease
BUILD_STATUS=$?

if [ $BUILD_STATUS -ne 0 ]; then
    echo "Android build failed!"
    exit 1
fi

echo "Android build successful!"

# Deploy Supabase
echo "Deploying Supabase backend..."
cd ../supabase

supabase link --project-ref $SUPABASE_PROJECT_REF
supabase db push --remote --password "$SUPABASE_DB_PASSWORD"
supabase secrets set RESET_SIGNING_KEY_B64="$RESET_SIGNING_KEY_B64" --remote --yes
supabase functions deploy api --remote --no-verify-jwt

echo "Deployment complete!"
