CREATE TABLE IF NOT EXISTS public.file_transfers (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    device_id TEXT NOT NULL,
    file_name TEXT NOT NULL,
    file_size BIGINT,
    checksum TEXT,
    status TEXT DEFAULT 'pending',
    created_at TIMESTAMP DEFAULT NOW(),
    completed_at TIMESTAMP
);

CREATE TABLE IF NOT EXISTS public.sync_state (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    device_id TEXT UNIQUE NOT NULL,
    last_sync_time TIMESTAMP,
    sync_status TEXT DEFAULT 'idle',
    pending_commands INT DEFAULT 0,
    last_error TEXT,
    updated_at TIMESTAMP DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS public.device_capabilities (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    device_id TEXT UNIQUE NOT NULL,
    supported_features JSONB,
    api_version TEXT,
    last_reported_at TIMESTAMP DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS public.rate_limits (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    device_id TEXT NOT NULL,
    endpoint TEXT NOT NULL,
    request_count INT DEFAULT 0,
    window_start TIMESTAMP DEFAULT NOW(),
    UNIQUE(device_id, endpoint)
);

CREATE INDEX idx_file_transfers_device ON file_transfers(device_id);
CREATE INDEX idx_sync_state_device ON sync_state(device_id);
CREATE INDEX idx_device_capabilities_device ON device_capabilities(device_id);
CREATE INDEX idx_rate_limits_device_endpoint ON rate_limits(device_id, endpoint);
