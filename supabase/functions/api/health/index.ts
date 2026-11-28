import { serve } from "https://deno.land/std@0.168.0/http/server.ts";

serve(async (req) => {
  return new Response(JSON.stringify({
    status: "healthy",
    timestamp: new Date().toISOString(),
    version: "3.0.0",
    uptime: Deno.metrics().ops
  }), { status: 200, headers: { "Content-Type": "application/json" } });
});
