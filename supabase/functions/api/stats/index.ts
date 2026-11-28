import { serve } from "https://deno.land/std@0.168.0/http/server.ts";

serve(async (req) => {
  if (req.method === "GET") {
    return new Response(JSON.stringify({
      totalDevices: 0,
      totalCommands: 0,
      successRate: 0,
      uptime: 0
    }), { status: 200, headers: { "Content-Type": "application/json" } });
  }
  return new Response("OK", { status: 200 });
});
