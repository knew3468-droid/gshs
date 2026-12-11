package Dev.lyricszymu.streambridge.integration;

public enum BridgeStatus {
   DISCONNECTED("Disconnected"),
   CONNECTING("Connecting..."),
   CONNECTED("Connected"),
   RECONNECTING("Reconnecting..."),
   ERROR("Error");

   public final String label;

   private BridgeStatus(String var3) {
      this.label = var3;
   }

   // $FF: synthetic method
   private static BridgeStatus[] $values() {
      return new BridgeStatus[]{DISCONNECTED, CONNECTING, CONNECTED, RECONNECTING, ERROR};
   }
}
