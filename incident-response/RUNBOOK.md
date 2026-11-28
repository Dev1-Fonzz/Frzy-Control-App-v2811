# Incident Response Runbook

## Service Down
1. Check health endpoint: GET /health
2. Review recent deployments
3. Check database connectivity
4. Notify users of outage
5. Rollback if necessary

## High Error Rate
1. Check error logs
2. Identify affected users
3. Correlate with recent changes
4. Implement temporary mitigation
5. Deploy fix

## Data Corruption
1. Stop all writes
2. Activate backup restore plan
3. Validate data integrity
4. Resume operations
5. Post-mortem analysis

## Security Incident
1. Isolate affected systems
2. Review access logs
3. Revoke compromised credentials
4. Notify users
5. Deploy security patch
