package Dev.lyricszymu.streambridge.pipeline;

public enum StreamPlatform {
   YOUTUBE("YouTube", "YT", -50384),
   TIKTOK("TikTok", "TT", -14289682),
   SAWERIA("Saweria", "SW", -680437),
   SOCIABUZZ("SociaBuzz", "SB", -8996822),
   SYSTEM("System", "SYS", -13058568);

   public final String displayName;
   public final String shortTag;
   public final int accentColor;

   private StreamPlatform(String var3, String var4, int var5) {
      this.displayName = var3;
      this.shortTag = var4;
      this.accentColor = var5;
   }

   // $FF: synthetic method
   private static StreamPlatform[] $values() {
      return new StreamPlatform[]{YOUTUBE, TIKTOK, SAWERIA, SOCIABUZZ, SYSTEM};
   }
}
