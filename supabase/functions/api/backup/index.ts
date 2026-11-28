import { serve } from "https://deno.land/std@0.168.0/http/server.ts";

serve(async (req) => {
  if (req.method === "POST") {
    const { deviceId } = await req.json();
    return new Response(JSON.stringify({
      backupId: `backup-${Date.now()}`,
      status: "in_progress",
      estimatedTimeMs: 30000
    }), { status: 200, headers: { "Content-Type": "application/json" } });
  }
  return new Response("OK", { status: 200 });
});
