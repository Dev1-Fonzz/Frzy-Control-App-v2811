import { serve } from "https://deno.land/std@0.168.0/http/server.ts";

serve(async (req) => {
  if (req.method === "POST") {
    const { deviceId, deviceInfo } = await req.json();
    return new Response(JSON.stringify({
      registered: true,
      deviceId,
      timestamp: new Date().toISOString()
    }), { status: 200, headers: { "Content-Type": "application/json" } });
  }
  return new Response("OK", { status: 200 });
});
