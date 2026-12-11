package Dev.lyricszymu.streambridge.pipeline;

public final class StreamFollowEvent {
   public final String id;
   public final StreamPlatform platform;
   public final String username;
   public final String displayName;
   public final long timestampMs;

   public StreamFollowEvent(String var1, StreamPlatform var2, String var3, String var4, long var5) {
      this.id = var1 == null ? "" : var1.trim();
      this.platform = var2 != null ? var2 : StreamPlatform.TIKTOK;
      String var7 = var3 == null ? "" : var3.trim();
      String var8 = var4 == null ? "" : var4.trim();
      this.username = var7.isEmpty() ? (var8.isEmpty() ? "Penonton" : var8) : var7;
      this.displayName = var8.isEmpty() ? this.username : var8;
      this.timestampMs = var5 > 0L ? var5 : System.currentTimeMillis();
   }

   public String preferredName() {
      return !this.displayName.isEmpty() ? this.displayName : this.username;
   }
}
