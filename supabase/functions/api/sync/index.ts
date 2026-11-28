import { serve } from "https://deno.land/std@0.168.0/http/server.ts";

serve(async (req) => {
  if (req.method === "POST") {
    const { deviceId, lastSyncTime } = await req.json();
    return new Response(JSON.stringify({
      commands: [],
      locations: [],
      appUsage: [],
      rules: [],
      nextSyncIn: 30000
    }), { status: 200, headers: { "Content-Type": "application/json" } });
  }
  return new Response("OK", { status: 200 });
});
