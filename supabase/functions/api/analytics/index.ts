import { serve } from "https://deno.land/std@0.168.0/http/server.ts";

serve(async (req) => {
  if (req.method === "POST") {
    const events = await req.json();
    // Store analytics events
    return new Response(JSON.stringify({
      processed: Array.isArray(events) ? events.length : 1,
      status: "queued"
    }), { status: 200, headers: { "Content-Type": "application/json" } });
  }
  return new Response("OK", { status: 200 });
});
