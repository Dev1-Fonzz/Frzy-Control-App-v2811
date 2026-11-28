import { serve } from "https://deno.land/std@0.168.0/http/server.ts";

serve(async (req) => {
  if (req.method === "POST") {
    const body = await req.json();
    return new Response(JSON.stringify({ success: true, commandId: body.id }), {
      status: 200,
      headers: { "Content-Type": "application/json" },
    });
  }
  return new Response("OK", { status: 200 });
});
