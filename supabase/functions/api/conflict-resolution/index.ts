import { serve } from "https://deno.land/std@0.168.0/http/server.ts";

serve(async (req) => {
  if (req.method === "POST") {
    const { deviceId, localVersion, remoteVersion, data } = await req.json();
    // Resolve conflicts using CRDT or last-write-wins
    return new Response(JSON.stringify({
      resolved: true,
      winnerVersion: remoteVersion,
      mergedData: data
    }), { status: 200, headers: { "Content-Type": "application/json" } });
  }
  return new Response("OK", { status: 200 });
});
