# Troubleshooting Guide

## Common Issues

### App Crashes on Startup
- Clear app cache: Settings > Apps > Frzy > Storage > Clear Cache
- Check permissions are approved
- Review logcat: adb logcat | grep -i frzy

### Commands Not Executing
- Check network connection
- Verify device is online
- Check Device Admin permission is enabled
- Review command history in app

### Location Not Tracking
- Enable location permission
- Check GPS is on
- Verify geofence rules are configured
- Check battery optimization isn't blocking location

### High Battery Usage
- Reduce location update frequency
- Disable unused features
- Check battery optimizations in app

### Sync Failures
- Check internet connection
- Verify Supabase credentials
- Clear offline queue
- Check server status at status.frzy.dev
